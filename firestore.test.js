const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated user cannot read or write any user data", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("srs_items").get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Hacker",
      currentLevel: "A1",
      xp: 0,
      streakDays: 0,
      hearts: 5,
      lastPracticeDay: "",
      completedLessonIds: [],
      unlockedLevels: ["A1"],
      placementTaken: false,
      darkModePref: "system",
      createdAt: new Date(Date.now() - 1000),
      updatedAt: new Date(Date.now() - 1000),
    })
  );
});

test("Authenticated owner can create and partially update UserProgress, rejecting ghost fields and immutable mutations", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const now = new Date(Date.now() - 5000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Alice",
      currentLevel: "A1",
      xp: 0,
      streakDays: 1,
      hearts: 5,
      lastPracticeDay: "2026-12-13",
      completedLessonIds: [],
      unlockedLevels: ["A1"],
      placementTaken: false,
      darkModePref: "system",
      createdAt: now,
      updatedAt: now,
    })
  );

  // Valid partial update
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      xp: 50,
      completedLessonIds: ["a1_u1_l1"],
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Shadow update with ghost field must fail
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      isAdmin: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Tampering createdAt must fail
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Future timestamp must fail
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      xp: 999,
      updatedAt: new Date(Date.now() + 60000),
    })
  );
});

test("Cross-user isolation: Bob cannot read or write Alice's profile, SRS items, custom lessons, or tutor messages", async () => {
  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    const db = ctx.firestore();
    const now = new Date(Date.now() - 5000);
    await db.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Alice",
      currentLevel: "A1",
      xp: 20,
      streakDays: 1,
      hearts: 5,
      lastPracticeDay: "2026-12-13",
      completedLessonIds: [],
      unlockedLevels: ["A1"],
      placementTaken: false,
      darkModePref: "system",
      createdAt: now,
      updatedAt: now,
    });
    await db.collection("users").doc(ALICE_UID).collection("srs_items").doc("srs_1").set({
      userId: ALICE_UID,
      lessonId: "a1_u1_l1",
      cefrLevel: "A1",
      prompt: "I ___ a student.",
      correctAnswer: "am",
      userWrongAnswer: "is",
      ruleSummary: "Com 'I', usamos sempre 'am'.",
      box: 1,
      nextReviewAtMillis: Date.now(),
      errorCount: 1,
      createdAt: now,
      updatedAt: now,
    });
  });

  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("srs_items").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("custom_lessons").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("tutor_messages").get());
});

test("Owner can manage SRS items, custom lessons, and tutor messages; invalid @DocumentId 'id' field rejected", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const now = new Date(Date.now() - 5000);

  // Valid SRS item create (without 'id' field)
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("srs_items").doc("srs_1").set({
      userId: ALICE_UID,
      lessonId: "a1_u1_l1",
      cefrLevel: "A1",
      prompt: "She ___ happy.",
      correctAnswer: "is",
      userWrongAnswer: "are",
      ruleSummary: "Para he/she/it usamos 'is'.",
      box: 1,
      nextReviewAtMillis: Date.now() + 86400000,
      errorCount: 1,
      createdAt: now,
      updatedAt: now,
    })
  );

  // List subcollection succeeds for owner (including empty custom_lessons)
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("srs_items").get());
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("custom_lessons").get());

  // Reject 'id' inside document payload
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("srs_items").doc("srs_2").set({
      id: "srs_2",
      userId: ALICE_UID,
      lessonId: "a1_u1_l1",
      cefrLevel: "A1",
      prompt: "Test",
      correctAnswer: "ok",
      userWrongAnswer: "no",
      ruleSummary: "Rule",
      box: 1,
      nextReviewAtMillis: Date.now(),
      errorCount: 1,
      createdAt: now,
      updatedAt: now,
    })
  );

  // Valid custom lesson create
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("custom_lessons").doc("ai_lesson_1").set({
      userId: ALICE_UID,
      cefrLevel: "B1",
      unitTitle: "AI Studio",
      title: "Present Perfect in Tech",
      subtitle: "Falando sobre experiências profissionais",
      grammarExplanation: "Use have/has + past participle.",
      portugueseComparison: "Diferente do pretérito perfeito simples em português.",
      culturalPronunciationTip: "Nativos contraem 'I have' para 'I've'.",
      vocabulary: [{ word: "deploy", ipa: "/dɪˈplɔɪ/", meaningPt: "implantar" }],
      examples: [{ en: "I've deployed the app.", pt: "Eu implantei o aplicativo." }],
      exercises: [{ type: "MULTIPLE_CHOICE", prompt: "She ___ worked here.", answer: "has" }],
      xpReward: 50,
      createdAt: now,
      updatedAt: now,
    })
  );

  // Valid tutor message create and translation update
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("tutor_messages").doc("msg_1").set({
      userId: ALICE_UID,
      cefrLevel: "A2",
      role: "assistant",
      text: "Hello! How was your weekend?",
      createdAt: now,
    })
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("tutor_messages").doc("msg_1").update({
      translationPt: "Olá! Como foi o seu fim de semana?",
    })
  );

  // Valid exam attempt create & cross-user denial
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("exam_attempts").doc("exam_a1_1").set({
      userId: ALICE_UID,
      cefrLevel: "A1",
      overallPercent: 88,
      grammarScore: 7,
      readingScore: 6,
      listeningScore: 5,
      writingScore: 4,
      passed: true,
      diagnosticSummaryPt: "Excelente desempenho no exame oficial A1.",
      remediationLessonIds: [],
      createdAt: now,
    })
  );
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("exam_attempts").get());

  // Valid stats & certification update on UserProgress
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Alice",
      currentLevel: "A1",
      xp: 100,
      streakDays: 2,
      hearts: 5,
      lastPracticeDay: "2026-12-13",
      completedLessonIds: ["a1_u1_l1"],
      unlockedLevels: ["A1", "A2"],
      placementTaken: false,
      darkModePref: "system",
      masteredWordsCount: 15,
      totalExercisesAnswered: 12,
      totalExercisesCorrect: 11,
      certifiedLevels: ["A1"],
      remediationLessonIds: [],
      createdAt: now,
      updatedAt: now,
    })
  );
});

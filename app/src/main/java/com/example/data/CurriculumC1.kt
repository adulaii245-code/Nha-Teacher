package com.example.data

import com.example.model.CefrLevel
import com.example.model.CurriculumUnit
import com.example.model.ExampleSentence
import com.example.model.Exercise
import com.example.model.ExerciseType
import com.example.model.Lesson
import com.example.model.MatchPair
import com.example.model.VocabItem

object CurriculumC1 {
    val units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "c1_u1",
            cefrLevel = CefrLevel.C1,
            order = 1,
            titlePt = "Inversões & Subjuntivo",
            descriptionPt = "Inversões enfáticas negativas (Never have I...) e Subjunctive Mood.",
            lessons = listOf(
                Lesson(
                    id = "c1_u1_l1",
                    cefrLevel = CefrLevel.C1,
                    unitId = "c1_u1",
                    unitTitle = "Inversões & Subjuntivo",
                    orderInUnit = 1,
                    title = "Inversões Enfáticas Negativas",
                    subtitle = "Never have I seen, Not only did..., Little did he know",
                    xpReward = 75,
                    grammarTitle = "Negative Inversion (Ênfase Retórica de Nível C1)",
                    grammarExplanationPt = "Quando iniciamos uma frase com um advérbio negativo ou restritivo para dar ênfase dramática ou formal, INVERTEMOS o auxiliar e o sujeito — exatamente como em uma pergunta!\n• Estrutura: Expressão Negativa + Auxiliar (do/did/have/had/can/should) + Sujeito + Verbo.\n• 'Never have I seen such dedication.' (Em vez de: I have never seen...)\n• 'Not only did she finish early, but she also helped the team.'\n• 'Seldom / Rarely do we witness such precision.'\n• 'Under no circumstances should you share your password.'",
                    grammarTable = listOf(
                        listOf("Abertura Enfática", "Auxiliar + Sujeito", "Continuação"),
                        listOf("Never", "have I witnessed", "such a brilliant speech."),
                        listOf("Not only", "did they solve it,", "but they also cut costs."),
                        listOf("Hardly / Scarcely", "had I arrived", "when the call began."),
                        listOf("No sooner", "had we left", "than it started pouring."),
                        listOf("Under no circumstances", "must you disclose", "this confidential code.")
                    ),
                    portugueseComparisonPt = "Em português, podemos dizer 'Nunca vi algo assim' sem mudar a ordem. Em inglês, se você colocar 'Never' ou 'Not only' na frente da frase, a inversão com auxiliar é OBRIGATÓRIA ('Never have I seen', nunca 'Never I have seen'). Atenção também aos pares fixos: 'No sooner ... THAN' e 'Hardly/Scarcely ... WHEN'!",
                    vocabulary = listOf(
                        VocabItem("Seldom", "/ˈseldəm/", "Raramente (formal)", "Seldom have I encountered such clarity.", "Raramente encontrei tamanha clareza."),
                        VocabItem("Scarcely", "/ˈskersli/", "Mal / Quase não", "Scarcely had the concert begun when the lights failed.", "Mal o show havia começado quando as luzes falharam."),
                        VocabItem("Disclose", "/dɪsˈkloʊz/", "Divulgar / Revelar", "Under no circumstances may you disclose this.", "Sob nenhuma circunstância você pode divulgar isto."),
                        VocabItem("Witness", "/ˈwɪtnəs/", "Presenciar / Testemunhar", "Rarely do we witness a shift of this scale.", "Raramente presenciamos uma mudança dessa escala."),
                        VocabItem("Unprecedented", "/ʌnˈpresɪdentɪd/", "Sem precedentes", "Never before have we faced an unprecedented surge.", "Nunca antes enfrentamos um aumento sem precedentes.")
                    ),
                    examples = listOf(
                        ExampleSentence("Never have I felt so inspired by a keynote.", "Nunca me senti tão inspirado por uma palestra.", "Never have I felt"),
                        ExampleSentence("Not only did he meet the target, but he also doubled it.", "Não só ele atingiu a meta, como a dobrou.", "Not only did he"),
                        ExampleSentence("Little did they know that the market was about to shift.", "Mal sabiam eles que o mercado estava prestes a mudar.", "Little did they know"),
                        ExampleSentence("No sooner had she logged off than an alert popped up.", "Mal ela havia desconectado quando surgiu um alerta.", "No sooner had she ... than"),
                        ExampleSentence("Under no circumstances should these credentials be hardcoded.", "Sob nenhuma circunstância essas credenciais devem ser fixadas no código.", "should these credentials")
                    ),
                    culturalPronunciationTipPt = "'Little did I know...' é uma das expressões narrativas mais populares entre nativos em podcasts, livros e conversas para criar suspense antes de revelar uma reviravolta!",
                    exercises = listOf(
                        Exercise(
                            id = "c1_u1_l1_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Complete a inversão negativa enfática:",
                            prompt = "Not only ___ the presentation on time, but she also answered every question.",
                            options = listOf("did she deliver", "she delivered", "delivered she", "she did deliver"),
                            correctAnswer = "did she deliver",
                            explanationPt = "'Not only' no início exige inversão com auxiliar no passado: 'did she deliver'.",
                            grammarRuleRef = "Not only + auxiliar + sujeito + verbo"
                        ),
                        Exercise(
                            id = "c1_u1_l1_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Escolha a conjunção exata que acompanha 'No sooner':",
                            prompt = "No sooner had the plane landed ___ it started raining heavily.",
                            options = listOf("than", "when", "that", "then"),
                            correctAnswer = "than",
                            explanationPt = "O par fixo é 'No sooner ... THAN' (enquanto 'Hardly/Scarcely' usam 'WHEN').",
                            grammarRuleRef = "No sooner ... than"
                        ),
                        Exercise(
                            id = "c1_u1_l1_e3",
                            type = ExerciseType.ERROR_CORRECTION,
                            instructionPt = "Corrija a inversão mal formada:",
                            prompt = "Frase errada: 'Under no circumstances you should ignore warning signs.'",
                            options = listOf(
                                "Under no circumstances should you ignore warning signs.",
                                "Under no circumstances do you should ignore warning signs.",
                                "Under no circumstances ignored you warning signs.",
                                "A frase está correta"
                            ),
                            correctAnswer = "Under no circumstances should you ignore warning signs.",
                            explanationPt = "'Under no circumstances' no início obriga a inversão de 'should' e 'you'.",
                            grammarRuleRef = "Inversão com modais"
                        ),
                        Exercise(
                            id = "c1_u1_l1_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça a narrativa com inversão:",
                            prompt = "O que o narrador enfatiza?",
                            audioText = "Little did we realize how complex the migration would turn out to be.",
                            options = listOf(
                                "Não fazíamos ideia de quão complexa a migração seria",
                                "Sabíamos desde o início que a migração seria simples",
                                "Decidimos não fazer a migração por ser complexa",
                                "A migração durou menos tempo do que prevíamos"
                            ),
                            correctAnswer = "Não fazíamos ideia de quão complexa a migração seria",
                            explanationPt = "'Little did we realize' expressa surpresa retrospectiva ('mal sabíamos nós').",
                            grammarRuleRef = "Little did + sujeito + know/realize"
                        ),
                        Exercise(
                            id = "c1_u1_l1_e5",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Associe cada par correlativo da inversão C1:",
                            prompt = "Pares estruturais",
                            matchPairs = listOf(
                                MatchPair("No sooner...", "...than"),
                                MatchPair("Hardly...", "...when"),
                                MatchPair("Not only...", "...but also"),
                                MatchPair("Little...", "...did they know")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Estes pares são cobrados em exames C1/C2 e dão grande elegância textual.",
                            grammarRuleRef = "Correlativos de inversão"
                        ),
                        Exercise(
                            id = "c1_u1_l1_e6",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'Raramente vimos uma resposta tão rápida.'",
                            prompt = "Raramente vimos uma resposta tão rápida.",
                            wordBankTokens = listOf("Rarely", "have", "we", "seen", "such", "a", "swift", "response.", "we"),
                            correctAnswer = "Rarely have we seen such a swift response.",
                            explanationPt = "'Rarely' na abertura dispara a inversão 'have we seen'.",
                            grammarRuleRef = "Rarely / Seldom + inversão"
                        ),
                        Exercise(
                            id = "c1_u1_l1_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Diga com ênfase retórica:",
                            prompt = "Never have I witnessed such remarkable teamwork.",
                            audioText = "Never have I witnessed such remarkable teamwork.",
                            correctAnswer = "Never have I witnessed such remarkable teamwork",
                            explanationPt = "Dê leve ênfase vocal na primeira palavra ('NEVER').",
                            grammarRuleRef = "Entonação da inversão enfática"
                        ),
                        Exercise(
                            id = "c1_u1_l1_e8",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'Só depois de sair é que ele percebeu o erro.'",
                            prompt = "Só depois de sair é que ele percebeu o erro.",
                            wordBankTokens = listOf("Only", "after", "leaving", "did", "he", "notice", "the", "mistake."),
                            correctAnswer = "Only after leaving did he notice the mistake.",
                            explanationPt = "Com 'Only after / Only when / Only by' no início, a inversão acontece na oração PRINCIPAL ('did he notice').",
                            grammarRuleRef = "Only after ... + inversão na principal"
                        )
                    )
                ),
                Lesson(
                    id = "c1_u1_l2",
                    cefrLevel = CefrLevel.C1,
                    unitId = "c1_u1",
                    unitTitle = "Inversões & Subjuntivo",
                    orderInUnit = 2,
                    title = "Subjunctive Mood & Cleft Sentences",
                    subtitle = "Subjuntivo formal ('suggest that he be') e frases clivadas ('What I need is...')",
                    xpReward = 75,
                    grammarTitle = "Subjuntivo Mandativo e Cleft Sentences (Ênfase)",
                    grammarExplanationPt = "1. MANDATIVE SUBJUNCTIVE: Após verbos/adjetivos de exigência, recomendação ou urgência (suggest, recommend, insist, demand, essential, vital + that), o inglês formal usa o verbo na FORMA BASE PURO (sem -s na 3ª pessoa, sem 'to', e 'be' puro em vez de is/are!). Negativa usa apenas 'not + verbo base' (sem 'don't'!).\n   Ex: 'The board insisted that the CFO resign.' / 'It is crucial that he be informed.' / 'They demanded that she not leave.'\n2. CLEFT SENTENCES (Frases Clivadas): Quebram a frase para focar um elemento específico:\n   • It-Cleft: 'It was Sarah who fixed the outage.' (Foi a Sarah quem...)\n   • Wh-Cleft: 'What we really need is clearer documentation.' (O que precisamos é...)",
                    grammarTable = listOf(
                        listOf("Estrutura", "Regra-chave", "Exemplo C1"),
                        listOf("Subjuntivo (3ª pess.)", "Sem -s / be puro", "I suggest that she attend the briefing."),
                        listOf("Subjuntivo Negativo", "not + verbo base (sem don't)", "It's vital that he not miss this call."),
                        listOf("Wh-Cleft", "What + frase + is/was...", "What matters most is consistency."),
                        listOf("It-Cleft", "It is/was + foco + who/that...", "It is their resilience that sets them apart.")
                    ),
                    portugueseComparisonPt = "O Subjuntivo em inglês é surpreendentemente simples comparado ao português, mas parece estranho aos olhos de quem está no B1/B2 porque 'She be' ou 'He attend' parecem 'errados'! Em português diríamos 'É essencial que ele ESTEJA lá' -> em inglês culto: 'It is essential that he BE there' (nunca 'is there' em registros formais americanos/jurídicos).",
                    vocabulary = listOf(
                        VocabItem("Imperative", "/ɪmˈperətɪv/", "Imperativo / Indispensável", "It is imperative that every member comply.", "É indispensável que todo membro cumpra a regra."),
                        VocabItem("Mandate", "/ˈmændeɪt/", "Exigir / Determinar", "The policy mandates that data be encrypted.", "A política determina que os dados sejam criptografados."),
                        VocabItem("Resilience", "/rɪˈzɪliəns/", "Resiliência", "What impressed us was her resilience.", "O que nos impressionou foi a resiliência dela."),
                        VocabItem("Stipulate", "/ˈstɪpjuleɪt/", "Estipular", "The contract stipulates that payment be made upfront.", "O contrato estipula que o pagamento seja feito adiantado."),
                        VocabItem("Set apart", "/set əˈpɑːrt/", "Diferenciar / Destacar", "It is attention to detail that sets them apart.", "É a atenção aos detalhes que os diferencia.")
                    ),
                    examples = listOf(
                        ExampleSentence("The committee recommended that the proposal be revised.", "O comitê recomendou que a proposta fosse revisada.", "be revised"),
                        ExampleSentence("It is essential that every applicant submit their portfolio by noon.", "É essencial que cada candidato envie seu portfólio até o meio-dia.", "submit"),
                        ExampleSentence("The doctor advised that he not lift anything heavy.", "O médico aconselhou que ele não levantasse nada pesado.", "not lift"),
                        ExampleSentence("What drives long-term mastery is deliberate daily practice.", "O que impulsiona a maestria a longo prazo é a prática diária deliberada.", "What drives ... is"),
                        ExampleSentence("It was in 2024 that the team pivoted to mobile.", "Foi em 2024 que a equipe migrou para o mobile.", "It was ... that")
                    ),
                    culturalPronunciationTipPt = "No inglês britânico informal, às vezes inserem 'should' no subjuntivo ('recommended that she should attend'), mas no inglês americano e jurídico/corporativo global o subjuntivo seco ('recommended that she attend') é o padrão de ouro.",
                    exercises = listOf(
                        Exercise(
                            id = "c1_u1_l2_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Aplique o Subjuntivo Mandativo formal:",
                            prompt = "The security protocol requires that every file ___ encrypted before upload.",
                            options = listOf("be", "is", "will be", "to be"),
                            correctAnswer = "be",
                            explanationPt = "Após 'requires that', o subjuntivo usa a forma pura do verbo: 'be' (sem conjugação para 'is').",
                            grammarRuleRef = "Subjuntivo com 'be' puro"
                        ),
                        Exercise(
                            id = "c1_u1_l2_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Escolha a forma negativa correta no subjuntivo:",
                            prompt = "The judge ordered that the witness ___ the country.",
                            options = listOf("not leave", "doesn't leave", "didn't leave", "not to leave"),
                            correctAnswer = "not leave",
                            explanationPt = "A negativa do subjuntivo é simplesmente 'not + verbo base', sem auxiliar 'do/does/did'.",
                            grammarRuleRef = "Subjuntivo negativo: not + verbo base"
                        ),
                        Exercise(
                            id = "c1_u1_l2_e3",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Construa uma Wh-Cleft: 'O que precisamos é de mais clareza.'",
                            prompt = "O que precisamos é de mais clareza.",
                            wordBankTokens = listOf("What", "we", "need", "is", "greater", "clarity.", "that", "which"),
                            correctAnswer = "What we need is greater clarity.",
                            explanationPt = "'What + sujeito + verbo + is + foco' destaca exatamente o que é necessário.",
                            grammarRuleRef = "Wh-Cleft Sentence"
                        ),
                        Exercise(
                            id = "c1_u1_l2_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça a frase clivada:",
                            prompt = "Qual elemento recebe o foco da frase?",
                            audioText = "It was the lack of communication, not the budget, that delayed the launch.",
                            options = listOf(
                                "A falta de comunicação, e não o orçamento",
                                "Exclusivamente o corte no orçamento",
                                "A equipe de engenharia que atrasou",
                                "O lançamento que foi cancelado definitivamente"
                            ),
                            correctAnswer = "A falta de comunicação, e não o orçamento",
                            explanationPt = "'It was X, not Y, that...' contrasta e isola exatamente a causa real.",
                            grammarRuleRef = "It-Cleft contrastiva"
                        ),
                        Exercise(
                            id = "c1_u1_l2_e5",
                            type = ExerciseType.ERROR_CORRECTION,
                            instructionPt = "Corrija o verbo após adjetivo de urgência:",
                            prompt = "Frase em documento formal: 'It is imperative that the director signs this today.'",
                            options = listOf(
                                "Trocar 'signs' por 'sign' (subjuntivo)",
                                "Trocar 'signs' por 'to sign'",
                                "Trocar 'is' por 'be'",
                                "Trocar 'that' por 'which'"
                            ),
                            correctAnswer = "Trocar 'signs' por 'sign' (subjuntivo)",
                            explanationPt = "No subjuntivo mandativo formal, a 3ª pessoa não recebe '-s': 'that the director sign'.",
                            grammarRuleRef = "Subjuntivo sem -s na 3ª pessoa"
                        ),
                        Exercise(
                            id = "c1_u1_l2_e6",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Conecte cada termo formal ao seu significado:",
                            prompt = "Vocabulário C1",
                            matchPairs = listOf(
                                MatchPair("Imperative", "Indispensável"),
                                MatchPair("Stipulate", "Estipular"),
                                MatchPair("Resilience", "Resiliência"),
                                MatchPair("Set apart", "Diferenciar")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Vocabulário preciso para contratos, ensaios e reuniões estratégicas.",
                            grammarRuleRef = "Léxico C1"
                        ),
                        Exercise(
                            id = "c1_u1_l2_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Pratique em voz alta:",
                            prompt = "What sets this team apart is their resilience.",
                            audioText = "What sets this team apart is their resilience.",
                            correctAnswer = "What sets this team apart is their resilience",
                            explanationPt = "Ótima entonação para destacar diferenciais em apresentações.",
                            grammarRuleRef = "Wh-Cleft falada"
                        ),
                        Exercise(
                            id = "c1_u1_l2_e8",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'É vital que todos estejam cientes da mudança.'",
                            prompt = "É vital que todos estejam cientes da mudança.",
                            wordBankTokens = listOf("It", "is", "vital", "that", "everyone", "be", "aware", "of", "the", "shift."),
                            correctAnswer = "It is vital that everyone be aware of the shift.",
                            explanationPt = "Note o uso culto de 'everyone be aware' após 'It is vital that'.",
                            grammarRuleRef = "It is vital that + subjuntivo"
                        )
                    )
                )
            )
        ),
        CurriculumUnit(
            id = "c1_u2",
            cefrLevel = CefrLevel.C1,
            order = 2,
            titlePt = "Nuances de Registro & Collocations",
            descriptionPt = "Formal vs Informal, collocations avançadas e precisão lexical.",
            lessons = listOf(
                Lesson(
                    id = "c1_u2_l1",
                    cefrLevel = CefrLevel.C1,
                    unitId = "c1_u2",
                    unitTitle = "Nuances de Registro & Collocations",
                    orderInUnit = 1,
                    title = "Registro Formal vs Informal",
                    subtitle = "Escolher o nível exato de formalidade (latino vs anglo-saxão)",
                    xpReward = 75,
                    grammarTitle = "Registro Linguístico e Verbos Anglo-Saxões vs Latinos",
                    grammarExplanationPt = "O inglês possui um sistema duplo de vocabulário que distingue falantes C1 de intermediários:\n• Verbos curtos / Phrasal Verbs (origem germânica): naturais na fala cotidiana e direta ('bring up', 'find out', 'put up with', 'look into').\n• Verbos longos (origem latina/francesa): naturais em textos acadêmicos, jurídicos e executivos ('mention', 'ascertain', 'tolerate', 'investigate').\nO segredo do nível C1 não é falar 'difícil' o tempo todo, mas alinhar TODO o texto ao mesmo registro (sem misturar gíria com vocabulário jurídico na mesma frase!).",
                    grammarTable = listOf(
                        listOf("Informal / Conversa", "Formal / Executivo", "Tradução"),
                        listOf("find out", "ascertain / determine", "descobrir / apurar"),
                        listOf("put up with", "tolerate", "tolerar / aturar"),
                        listOf("look into", "investigate", "investigar / analisar"),
                        listOf("bring up", "raise (an issue)", "levantar (um assunto)"),
                        listOf("wrap up", "conclude / finalize", "encerrar / concluir")
                    ),
                    portugueseComparisonPt = "PARA FALANTES DE PORTUGUÊS: Como nossa língua vem do latim, temos a tendência de achar palavras como 'utilize', 'commence' e 'purchase' mais fáceis que 'use', 'start' e 'buy'! Cuidado: em uma conversa informal com amigos, dizer 'I shall purchase a beverage' soa artificial ou cômico; já em um contrato, 'buy a drink' soa informal demais. Saiba alternar!",
                    vocabulary = listOf(
                        VocabItem("Ascertain", "/ˌæsərˈteɪn/", "Apurar / Averiguar", "We must ascertain the root cause.", "Devemos apurar a causa raiz."),
                        VocabItem("Mitigate", "/ˈmɪtɪɡeɪt/", "Mitigar / Abrandar", "Steps were taken to mitigate the risk.", "Medidas foram tomadas para mitigar o risco."),
                        VocabItem("Feasibility", "/ˌfiːzəˈbɪləti/", "Viabilidade", "They assessed the project's feasibility.", "Eles avaliaram a viabilidade do projeto."),
                        VocabItem("Wrap up", "/ræp ʌp/", "Concluir / Encerrar (informal)", "Let's wrap up this session.", "Vamos encerrar esta sessão."),
                        VocabItem("Put up with", "/pʊt ʌp wɪð/", "Aturar / Tolerar", "I can't put up with constant delays.", "Não consigo tolerar atrasos constantes.")
                    ),
                    examples = listOf(
                        ExampleSentence("Could you look into why the build failed? (casual/work)", "Poderia verificar por que o build falhou?", "look into"),
                        ExampleSentence("The board will investigate the compliance breach. (formal)", "O conselho investigará a violação de conformidade.", "investigate"),
                        ExampleSentence("Let's wrap up early since we covered every item.", "Vamos encerrar mais cedo já que cobrimos todos os itens.", "wrap up"),
                        ExampleSentence("To mitigate latency, we implemented caching.", "Para mitigar a latência, implementamos cache.", "mitigate"),
                        ExampleSentence("She raised a valid concern during the audit.", "Ela levantou uma preocupação válida durante a auditoria.", "raised a valid concern")
                    ),
                    culturalPronunciationTipPt = "Mesmo em empresas de tecnologia americanas, executivos frequentemente misturam verbos de precisão ('mitigate', 'leverage') com phrasal verbs produtivos ('wrap up', 'follow up', 'drill down into'). O segredo é evitar gírias em relatórios escritos e evitar latinismos pesados no café da manhã.",
                    exercises = listOf(
                        Exercise(
                            id = "c1_u2_l1_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Substitua 'find out' pelo equivalente mais adequado a um relatório jurídico formal:",
                            prompt = "The auditors need to ___ whether the records are accurate.",
                            options = listOf("ascertain", "figure out", "check out", "bump into"),
                            correctAnswer = "ascertain",
                            explanationPt = "'Ascertain' é o verbo formal preciso para 'apurar com certeza'.",
                            grammarRuleRef = "Registro formal: Ascertain"
                        ),
                        Exercise(
                            id = "c1_u2_l1_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Qual frase soa mais natural em uma conversa casual entre colegas?",
                            prompt = "Vamos encerrar a reunião por hoje.",
                            options = listOf(
                                "Let's wrap up the meeting for today.",
                                "Let us conclude our assembly forthwith.",
                                "We shall commence the termination of this meeting.",
                                "Let's mitigate the meeting now."
                            ),
                            correctAnswer = "Let's wrap up the meeting for today.",
                            explanationPt = "'Wrap up' é o phrasal verb mais natural e autêntico para 'encerrar' uma reunião ou tarefa.",
                            grammarRuleRef = "Phrasal verb natural: Wrap up"
                        ),
                        Exercise(
                            id = "c1_u2_l1_e3",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Conecte cada phrasal verb informal ao seu par formal:",
                            prompt = "Informal <-> Formal",
                            matchPairs = listOf(
                                MatchPair("Put up with", "Tolerate"),
                                MatchPair("Look into", "Investigate"),
                                MatchPair("Bring up", "Raise (an issue)"),
                                MatchPair("Find out", "Ascertain")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Alternar registros com segurança é marca registrada do nível C1.",
                            grammarRuleRef = "Equivalência de registro"
                        ),
                        Exercise(
                            id = "c1_u2_l1_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça a frase e avalie o registro:",
                            prompt = "Qual é a intenção do orador?",
                            audioText = "We have implemented strict safeguards to mitigate potential data exposure.",
                            options = listOf(
                                "Reduzir/abrandar o risco de exposição de dados (registro formal)",
                                "Apagar todos os dados dos usuários (registro informal)",
                                "Investigar quem vazou a senha ontem",
                                "Encerrar o contrato com o fornecedor"
                            ),
                            correctAnswer = "Reduzir/abrandar o risco de exposição de dados (registro formal)",
                            explanationPt = "'Safeguards' + 'mitigate potential exposure' pertencem ao registro corporativo/técnico formal.",
                            grammarRuleRef = "Compreensão de registro formal"
                        ),
                        Exercise(
                            id = "c1_u2_l1_e5",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'Não posso tolerar esse comportamento.' (com phrasal verb)",
                            prompt = "Não posso tolerar esse comportamento.",
                            wordBankTokens = listOf("I", "cannot", "put", "up", "with", "this", "behavior.", "on", "for"),
                            correctAnswer = "I cannot put up with this behavior.",
                            explanationPt = "'Put up with' é um phrasal verb de 3 partes inseparável significando 'suportar/tolerar'.",
                            grammarRuleRef = "Three-word phrasal verb: put up with"
                        ),
                        Exercise(
                            id = "c1_u2_l1_e6",
                            type = ExerciseType.ERROR_CORRECTION,
                            instructionPt = "Corrija a quebra de registro (mistura inadequada de gíria em relatório formal):",
                            prompt = "Relatório executivo: 'The Q4 metrics were kinda bad, so we gotta fix them.'",
                            options = listOf(
                                "The Q4 metrics underperformed, necessitating immediate corrective measures.",
                                "The Q4 metrics were super lame, so we gotta fix them.",
                                "The Q4 metrics sucked, therefore we fix them.",
                                "A frase já está adequada a um relatório formal"
                            ),
                            correctAnswer = "The Q4 metrics underperformed, necessitating immediate corrective measures.",
                            explanationPt = "'Kinda' e 'gotta' são contrações muito informais da fala, incompatíveis com relatórios executivos.",
                            grammarRuleRef = "Consistência de registro"
                        ),
                        Exercise(
                            id = "c1_u2_l1_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Pratique em voz alta:",
                            prompt = "We need to ascertain the root cause of the issue.",
                            audioText = "We need to ascertain the root cause of the issue.",
                            correctAnswer = "We need to ascertain the root cause of the issue",
                            explanationPt = "Pronúncia clara de 'ascertain' (/ˌæsərˈteɪn/).",
                            grammarRuleRef = "Dicção formal C1"
                        ),
                        Exercise(
                            id = "c1_u2_l1_e8",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'Ela levantou uma questão pertinente na reunião.'",
                            prompt = "Ela levantou uma questão pertinente na reunião.",
                            wordBankTokens = listOf("She", "raised", "a", "pertinent", "question", "at", "the", "meeting.", "arose"),
                            correctAnswer = "She raised a pertinent question at the meeting.",
                            explanationPt = "Atenção: 'raise' pede objeto ('raise a question'), enquanto 'arise' não pede objeto ('a problem arose').",
                            grammarRuleRef = "Raise vs Arise"
                        )
                    )
                ),
                Lesson(
                    id = "c1_u2_l2",
                    cefrLevel = CefrLevel.C1,
                    unitId = "c1_u2",
                    unitTitle = "Nuances de Registro & Collocations",
                    orderInUnit = 2,
                    title = "Collocations Avançadas & Gírias Nativas",
                    subtitle = "Combinações naturais (utterly, deeply, bitterly) e fala autêntica",
                    xpReward = 75,
                    grammarTitle = "Collocations Avançadas e Advérbios Intensificadores",
                    grammarExplanationPt = "Collocations são combinações de palavras que 'soam naturais' juntas para um nativo, mesmo quando sinônimos pareceriam lógicos pela gramática:\n• 'Make a decision' (nunca 'do a decision') | 'Reach a compromise' | 'Bear in mind' (ter em mente).\n• Intensificadores específicos (Adverb + Adjective):\n  - 'Bitterly disappointed' (profundamente desapontado)\n  - 'Utterly ridiculous / exhausted' (completamente absurdo)\n  - 'Widely accepted / recognized' (amplamente aceito)\n  - 'Deadly serious' (falando muitíssimo sério)\n• Gírias nativas C1: 'beat around the bush' (enrolar), 'hit the nail on the head' (acertar na mosca), 'spill the beans' (revelar o segredo).",
                    grammarTable = listOf(
                        listOf("Intensificador", "Adjetivos Parceiros", "Exemplo"),
                        listOf("Bitterly", "disappointed, cold, regret", "He was bitterly disappointed."),
                        listOf("Utterly", "ridiculous, useless, exhausted", "That claim is utterly false."),
                        listOf("Heavily", "criticized, reliant, congested", "The city is heavily congested."),
                        listOf("Expressão Nativa", "Significado", "Uso"),
                        listOf("Beat around the bush", "enrolar / dar voltas", "Stop beating around the bush!")
                    ),
                    portugueseComparisonPt = "Em português dizemos 'fazer uma escolha/decisão', 'dar uma caminhada', 'prestar atenção', 'cometer um erro'. Em inglês não traduzimos 'fazer/dar/prestar' literalmente: usamos collocations fixas: 'make a choice/decision', 'take a walk', 'pay attention', 'make a mistake', 'commit a crime'!",
                    vocabulary = listOf(
                        VocabItem("Bear in mind", "/ber ɪn maɪnd/", "Ter em mente / Lembrar", "Bear in mind that quotas reset daily.", "Tenha em mente que as cotas zeram diariamente."),
                        VocabItem("Utterly", "/ˈʌtərli/", "Completamente / Totalmente", "The plan was utterly unrealistic.", "O plano era totalmente irrealista."),
                        VocabItem("Hit the nail on the head", "/hɪt ðə neɪl/", "Acertar em cheio / na mosca", "You hit the nail on the head with that diagnosis.", "Você acertou na mosca com esse diagnóstico."),
                        VocabItem("Beat around the bush", "/biːt əˈraʊnd ðə bʊʃ/", "Ficar enrolando / rodeando", "Let's not beat around the bush.", "Não vamos ficar enrolando."),
                        VocabItem("Draw the line", "/drɔː ðə laɪn/", "Estabelecer um limite", "I'm flexible, but I draw the line at dishonesty.", "Sou flexível, mas meu limite é a desonestidade.")
                    ),
                    examples = listOf(
                        ExampleSentence("Fans were bitterly disappointed by the cancellation.", "Os fãs ficaram amargamente desapontados com o cancelamento.", "bitterly disappointed"),
                        ExampleSentence("She hit the nail on the head regarding our retention problem.", "Ela acertou na mosca sobre nosso problema de retenção.", "hit the nail on the head"),
                        ExampleSentence("That proposal is heavily reliant on external funding.", "Essa proposta depende fortemente de financiamento externo.", "heavily reliant"),
                        ExampleSentence("Please bear in mind that traffic peaks at 6 p.m.", "Por favor tenha em mente que o trânsito atinge o pico às 18h.", "bear in mind"),
                        ExampleSentence("Don't spill the beans about the surprise party!", "Não dê com a língua nos dentes sobre a festa surpresa!", "spill the beans")
                    ),
                    culturalPronunciationTipPt = "Na fala informal americana, gírias como 'no-brainer' (decisão óbvia), 'wrap your head around' (entender algo complexo) e 'call the shots' (dar as cartas/mandar) aparecem o tempo inteiro em podcasts e reuniões descontraídas.",
                    exercises = listOf(
                        Exercise(
                            id = "c1_u2_l2_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Escolha a collocation natural para 'muito desapontado':",
                            prompt = "After months of preparation, the athletes were ___ disappointed.",
                            options = listOf("bitterly", "heavily", "strongly", "hardly"),
                            correctAnswer = "bitterly",
                            explanationPt = "'Bitterly disappointed' é a collocation idiomática padrão em inglês para grande decepção.",
                            grammarRuleRef = "Collocation: bitterly disappointed"
                        ),
                        Exercise(
                            id = "c1_u2_l2_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "O que significa 'Stop beating around the bush'?",
                            prompt = "Durante uma negociação:",
                            options = listOf(
                                "Pare de enrolar e vá direto ao ponto",
                                "Pare de gritar com a equipe",
                                "Saia do escritório imediatamente",
                                "Concorde com todas as cláusulas"
                            ),
                            correctAnswer = "Pare de enrolar e vá direto ao ponto",
                            explanationPt = "'Beat around the bush' significa evitar falar diretamente sobre o ponto principal.",
                            grammarRuleRef = "Idiom: Beat around the bush"
                        ),
                        Exercise(
                            id = "c1_u2_l2_e3",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Conecte os pares exatos de collocations:",
                            prompt = "Collocations C1",
                            matchPairs = listOf(
                                MatchPair("Bear", "in mind"),
                                MatchPair("Bitterly", "disappointed"),
                                MatchPair("Heavily", "criticized"),
                                MatchPair("Utterly", "ridiculous")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Usar collocations corretas faz seu inglês soar imediatamente natural.",
                            grammarRuleRef = "Collocations advérbio + adjetivo"
                        ),
                        Exercise(
                            id = "c1_u2_l2_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça a reação nativa:",
                            prompt = "Como o ouvinte avaliou o comentário?",
                            audioText = "That's a no-brainer; you really hit the nail on the head!",
                            options = listOf(
                                "Uma escolha óbvia; a pessoa acertou exatamente na mosca",
                                "Uma ideia confusa e difícil de decidir",
                                "Um erro que exigirá retrabalho",
                                "Uma piada fora de hora"
                            ),
                            correctAnswer = "Uma escolha óbvia; a pessoa acertou exatamente na mosca",
                            explanationPt = "'No-brainer' = escolha óbvia sem precisar quebrar a cabeça; 'hit the nail on the head' = acertar em cheio.",
                            grammarRuleRef = "Gírias nativas de trabalho"
                        ),
                        Exercise(
                            id = "c1_u2_l2_e5",
                            type = ExerciseType.ERROR_CORRECTION,
                            instructionPt = "Corrija o verbo na collocation:",
                            prompt = "Frase errada: 'Before taking a decision, make your research carefully.'",
                            options = listOf(
                                "Before making a decision, do your research carefully.",
                                "Before doing a decision, take your research carefully.",
                                "Before giving a decision, make your research carefully.",
                                "A frase está correta"
                            ),
                            correctAnswer = "Before making a decision, do your research carefully.",
                            explanationPt = "Em inglês dizemos 'make a decision' (não 'take' em inglês americano padrão) e 'do research' (não 'make research').",
                            grammarRuleRef = "Make a decision / Do research"
                        ),
                        Exercise(
                            id = "c1_u2_l2_e6",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'Eu estabeleço um limite na desonestidade.'",
                            prompt = "Eu estabeleço meu limite na desonestidade.",
                            wordBankTokens = listOf("I", "draw", "the", "line", "at", "dishonesty.", "on", "make"),
                            correctAnswer = "I draw the line at dishonesty.",
                            explanationPt = "'Draw the line at...' sempre usa a preposição 'at'.",
                            grammarRuleRef = "Draw the line at"
                        ),
                        Exercise(
                            id = "c1_u2_l2_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Pratique em voz alta:",
                            prompt = "Please bear in mind that the deadline is tomorrow.",
                            audioText = "Please bear in mind that the deadline is tomorrow.",
                            correctAnswer = "Please bear in mind that the deadline is tomorrow",
                            explanationPt = "Entonação natural e profissional.",
                            grammarRuleRef = "Bear in mind"
                        ),
                        Exercise(
                            id = "c1_u2_l2_e8",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'Ela acertou na mosca com aquele argumento.'",
                            prompt = "Ela acertou na mosca com aquele argumento.",
                            wordBankTokens = listOf("She", "hit", "the", "nail", "on", "the", "head", "with", "that", "point."),
                            correctAnswer = "She hit the nail on the head with that point.",
                            explanationPt = "O passado de 'hit' também é 'hit'!",
                            grammarRuleRef = "Hit the nail on the head"
                        )
                    )
                )
            )
        ),
        CurriculumUnit(
            id = "c1_u3",
            cefrLevel = CefrLevel.C1,
            order = 3,
            titlePt = "Participle Clauses & Textos Complexos",
            descriptionPt = "Redução com particípios (Having finished..., Built in...) e leitura crítica.",
            lessons = listOf(
                Lesson(
                    id = "c1_u3_l1",
                    cefrLevel = CefrLevel.C1,
                    unitId = "c1_u3",
                    unitTitle = "Participle Clauses & Textos Complexos",
                    orderInUnit = 1,
                    title = "Participle Clauses (Concision C1)",
                    subtitle = "Having finished, Driven by, Faced with em escrita elegante",
                    xpReward = 80,
                    grammarTitle = "Participle Clauses (Present, Past & Perfect Participles)",
                    grammarExplanationPt = "No nível C1, compactamos orações adverbiais e relativas usando particípios no início da frase:\n• PRESENT PARTICIPLE (-ing): Ação simultânea ou causa ativa. Ex: 'Realizing the risk, they paused the rollout.' (= Because they realized...)\n• PAST PARTICIPLE (V3): Sentido passivo. Ex: 'Driven by curiosity, she explored AI.' (= Because she was driven...)\n• PERFECT PARTICIPLE (Having + V3): Uma ação concluída ANTES da principal. Ex: 'Having completed the audit, the team celebrated.'\nREGRA DE OURO: O sujeito logo após a vírgula TEM que ser o mesmo da Participle Clause, senão gera um 'dangling modifier'!",
                    grammarTable = listOf(
                        listOf("Tipo", "Forma", "Exemplo C1"),
                        listOf("Ativa simultânea", "V-ing, ...", "Walking down the street, I spotted an old cafe."),
                        listOf("Passiva", "V3, ...", "Faced with criticism, the CEO apologized."),
                        listOf("Anterior ativa", "Having + V3, ...", "Having reviewed the draft, he approved it."),
                        listOf("Anterior passiva", "Having been + V3, ...", "Having been warned twice, they complied.")
                    ),
                    portugueseComparisonPt = "Em português também temos gerúndio e particípio reduzido ('Tendo terminado o trabalho, saiu...'). O cuidado em inglês é o SUJEITO após a vírgula: 'Having washed the dishes, the kitchen looked clean' está ERRADO porque quem lavou a louça não foi 'the kitchen'! Correto: 'Having washed the dishes, I saw that the kitchen looked clean.'",
                    vocabulary = listOf(
                        VocabItem("Scrutinize", "/ˈskruːtənaɪz/", "Examinar minuciosamente", "Having scrutinized the data, we spotted an anomaly.", "Tendo examinado os dados minuciosamente, notamos uma anomalia."),
                        VocabItem("Compel", "/kəmˈpel/", "Compelir / Impulsionar", "Compelled by urgency, they acted fast.", "Impulsionados pela urgência, agiram rápido."),
                        VocabItem("Discrepancy", "/dɪˈskrepənsi/", "Discrepância / Divergência", "Noticing a discrepancy, she flagged the invoice.", "Notando uma discrepância, ela sinalizou a fatura."),
                        VocabItem("Inherent", "/ɪnˈhɪrənt/", "Inerente", "Aware of the inherent risks, we proceeded.", "Cientes dos riscos inerentes, prosseguimos."),
                        VocabItem("Withstand", "/wɪðˈstænd/", "Resistir a / Suportar", "Built to withstand heavy loads, the bridge held firm.", "Construída para suportar cargas pesadas, a ponte resistiu firme.")
                    ),
                    examples = listOf(
                        ExampleSentence("Having analyzed all variables, the panel issued its verdict.", "Tendo analisado todas as variáveis, o painel emitiu seu veredito.", "Having analyzed"),
                        ExampleSentence("Designed with accessibility in mind, the app supports screen readers.", "Projetado com acessibilidade em mente, o app suporta leitores de tela.", "Designed with"),
                        ExampleSentence("Not knowing what to expect, we prepared two backup plans.", "Não sabendo o que esperar, preparamos dois planos de contingência.", "Not knowing"),
                        ExampleSentence("Having been briefed beforehand, she handled the press smoothly.", "Tendo sido orientada antes, ela lidou com a imprensa com tranquilidade.", "Having been briefed"),
                        ExampleSentence("Realizing the discrepancy, the analyst halted the transfer.", "Percebendo a discrepância, o analista interrompeu a transferência.", "Realizing")
                    ),
                    culturalPronunciationTipPt = "Repare que na negativa de Participle Clauses, 'Not' vem ANTES do particípio: 'Not wanting to intrude...' (Nunca 'Wanting not...').",
                    exercises = listOf(
                        Exercise(
                            id = "c1_u3_l1_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Indique que uma ação terminou ANTES da outra:",
                            prompt = "___ the contract thoroughly, Maria signed on the dotted line.",
                            options = listOf("Having read", "Reading", "Read", "Being read"),
                            correctAnswer = "Having read",
                            explanationPt = "Para enfatizar que a leitura foi concluída antes da assinatura, usamos o Perfect Participle ('Having read').",
                            grammarRuleRef = "Perfect Participle: Having + V3"
                        ),
                        Exercise(
                            id = "c1_u3_l1_e2",
                            type = ExerciseType.ERROR_CORRECTION,
                            instructionPt = "Identifique o erro de 'Dangling Modifier' (sujeito desconexo):",
                            prompt = "Frase errada: 'Walking into the lab, the smell of coffee hit me.'",
                            options = listOf(
                                "Walking into the lab, I was hit by the smell of coffee.",
                                "Walking into the lab, the coffee smelled strong.",
                                "Walked into the lab, the smell hit me.",
                                "A frase está correta"
                            ),
                            correctAnswer = "Walking into the lab, I was hit by the smell of coffee.",
                            explanationPt = "Quem estava entrando no laboratório ('Walking into the lab') era EU ('I'), e não 'the smell of coffee'!",
                            grammarRuleRef = "Evitando Dangling Modifiers"
                        ),
                        Exercise(
                            id = "c1_u3_l1_e3",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene a cláusula passiva: 'Motivada pela curiosidade, ela aprendeu rápido.'",
                            prompt = "Motivada pela curiosidade, ela aprendeu rápido.",
                            wordBankTokens = listOf("Driven", "by", "curiosity,", "she", "learned", "quickly.", "Driving"),
                            correctAnswer = "Driven by curiosity, she learned quickly.",
                            explanationPt = "Sentido passivo ('Being driven') reduz diretamente para 'Driven by...'.",
                            grammarRuleRef = "Past Participle Clause"
                        ),
                        Exercise(
                            id = "c1_u3_l1_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça a frase complexa e identifique a causa:",
                            prompt = "Por que o time pausou a implantação?",
                            audioText = "Having detected a critical discrepancy, the engineers halted the deployment immediately.",
                            options = listOf(
                                "Porque detectaram uma discrepância crítica",
                                "Porque o prazo de entrega já havia acabado",
                                "Porque faltavam engenheiros na equipe",
                                "Porque o cliente pediu um novo recurso"
                            ),
                            correctAnswer = "Porque detectaram uma discrepância crítica",
                            explanationPt = "'Having detected...' expressa a causa anterior que levou à interrupção imediata.",
                            grammarRuleRef = "Participle Clause causal"
                        ),
                        Exercise(
                            id = "c1_u3_l1_e5",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Conecte cada abertura ao seu tipo lógico:",
                            prompt = "Participle Clauses",
                            matchPairs = listOf(
                                MatchPair("Having finished...", "Ação anterior concluída"),
                                MatchPair("Faced with...", "Condição/causa passiva"),
                                MatchPair("Not wanting to...", "Causa negativa ativa"),
                                MatchPair("Scrutinize", "Examinar minuciosamente")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Essas aberturas dão ritmo e concisão de nível C1/C2 à sua escrita.",
                            grammarRuleRef = "Síntese com particípios"
                        ),
                        Exercise(
                            id = "c1_u3_l1_e6",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'Não querendo interromper, ele esperou lá fora.'",
                            prompt = "Não querendo interromper, ele esperou lá fora.",
                            wordBankTokens = listOf("Not", "wanting", "to", "interrupt,", "he", "waited", "outside.", "didn't"),
                            correctAnswer = "Not wanting to interrupt, he waited outside.",
                            explanationPt = "Negativa em participle clause coloca 'Not' diretamente antes do -ing.",
                            grammarRuleRef = "Negativa: Not + V-ing"
                        ),
                        Exercise(
                            id = "c1_u3_l1_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Leia com pausa natural após a vírgula:",
                            prompt = "Built to withstand pressure, the system remained stable.",
                            audioText = "Built to withstand pressure, the system remained stable.",
                            correctAnswer = "Built to withstand pressure the system remained stable",
                            explanationPt = "Uma breve pausa após 'pressure' separa claramente a cláusula reduzida da principal.",
                            grammarRuleRef = "Ritmo de cláusulas reduzidas"
                        ),
                        Exercise(
                            id = "c1_u3_l1_e8",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Escolha a forma passiva anterior correta:",
                            prompt = "___ twice about the glitch, the vendor finally patched it.",
                            options = listOf("Having been notified", "Having notified", "Notifying", "Been notified"),
                            correctAnswer = "Having been notified",
                            explanationPt = "O fornecedor FOI notificado (passiva) ANTES de corrigir (anterior) -> 'Having been notified'.",
                            grammarRuleRef = "Having been + V3"
                        )
                    )
                ),
                Lesson(
                    id = "c1_u3_l2",
                    cefrLevel = CefrLevel.C1,
                    unitId = "c1_u3",
                    unitTitle = "Participle Clauses & Textos Complexos",
                    orderInUnit = 2,
                    title = "Leitura Crítica & Hedging (Moderação)",
                    subtitle = "Argumentação ponderada com hedging e nuance epistêmica",
                    xpReward = 80,
                    grammarTitle = "Hedging Language & Nuance Argumentativa",
                    grammarExplanationPt = "Em textos acadêmicos, científicos e análises críticas C1, afirmações absolutas ('Technology ALWAYS destroys jobs') são vistas como ingênuas. Usamos HEDGING (linguagem de cautela e precisão) para calibrar o grau de certeza:\n• Verbos: 'tend to', 'appear to', 'seem to', 'suggest', 'indicate'.\n• Advérbios: 'arguably', 'conceivably', 'broadly speaking', 'to some extent'.\n• Modais cautelosos: 'may well', 'could potentially'.\n• Marcadores críticos: 'ostensibly' (aparentemente, mas talvez não de fato), 'albeit' (embora/ainda que, sem verbo!).",
                    grammarTable = listOf(
                        listOf("Categórico (Fraco no C1)", "Com Hedging (Preciso C1)"),
                        listOf("This proves X is wrong.", "This strongly suggests that X may be flawed."),
                        listOf("AI replaces every task.", "AI tends to automate repetitive tasks, albeit unevenly."),
                        listOf("It is the best method.", "It is arguably one of the most effective approaches.")
                    ),
                    portugueseComparisonPt = "A palavra 'ALBEIT' (/ɔːlˈbiːɪt/) equivale ao nosso 'embora / ainda que', mas é usada SEM verbo — apenas antes de adjetivos, advérbios ou sintagmas nominais: 'The progress was real, albeit slow' (O progresso foi real, ainda que lento). Nunca coloque verbo conjugado depois de 'albeit'!",
                    vocabulary = listOf(
                        VocabItem("Albeit", "/ɔːlˈbiːɪt/", "Embora / Ainda que (sem verbo)", "The solution works, albeit at a high cost.", "A solução funciona, ainda que a um custo alto."),
                        VocabItem("Arguably", "/ˈɑːrɡjuəbli/", "Possivelmente / Discutivelmente", "This is arguably her finest essay.", "Este é possivelmente o melhor ensaio dela."),
                        VocabItem("Ostensibly", "/ɑːˈstensəbli/", "Aparentemente (com ressalva)", "The rule was ostensibly created for safety.", "A regra foi aparentemente criada por segurança."),
                        VocabItem("Flawed", "/flɔːd/", "Falho / Com imperfeições", "The initial assumption proved deeply flawed.", "A premissa inicial mostrou-se profundamente falha."),
                        VocabItem("To some extent", "/tuː sʌm ɪkˈstent/", "Até certo ponto", "I agree with that view to some extent.", "Concordo com essa visão até certo ponto.")
                    ),
                    examples = listOf(
                        ExampleSentence("The reform yielded positive results, albeit slower than anticipated.", "A reforma gerou resultados positivos, ainda que mais lentos do que o previsto.", "albeit slower"),
                        ExampleSentence("Such findings appear to contradict earlier assumptions.", "Tais descobertas parecem contradizer suposições anteriores.", "appear to"),
                        ExampleSentence("It may well be that remote collaboration reshapes urban planning.", "Pode muito bem ser que a colaboração remota remodele o planejamento urbano.", "may well be"),
                        ExampleSentence("He is arguably the most influential linguist of his generation.", "Ele é possivelmente o linguista mais influente de sua geração.", "arguably"),
                        ExampleSentence("Ostensibly a cost-cutting measure, the merger also boosted reach.", "Aparentemente uma medida de corte de custos, a fusão também ampliou o alcance.", "Ostensibly")
                    ),
                    culturalPronunciationTipPt = "Na pronúncia, 'albeit' tem 3 sílabas claras: /ɔːlˈbiːɪt/ ('ól-bí-it'). E 'may well' significa 'é bem provável que' — um recurso sutil muito admirado em debates.",
                    exercises = listOf(
                        Exercise(
                            id = "c1_u3_l2_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Complete usando 'albeit' corretamente (sem verbo conjugado):",
                            prompt = "The prototype performed well, ___ with minor latency spikes.",
                            options = listOf("albeit", "although it", "despite of", "whereas"),
                            correctAnswer = "albeit",
                            explanationPt = "'Albeit' liga perfeitamente um adjetivo ou locução preposicional ('with minor latency spikes') sem precisar de verbo.",
                            grammarRuleRef = "Albeit + sintagma sem verbo"
                        ),
                        Exercise(
                            id = "c1_u3_l2_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Qual advérbio indica 'aparentemente (mas talvez haja outra intenção real)'?",
                            prompt = "The policy was ___ designed to simplify onboarding, though it added extra steps.",
                            options = listOf("ostensibly", "utterly", "bitterly", "consequently"),
                            correctAnswer = "ostensibly",
                            explanationPt = "'Ostensibly' sinaliza ceticismo sutil sobre o motivo declarado.",
                            grammarRuleRef = "Nuance crítica: Ostensibly"
                        ),
                        Exercise(
                            id = "c1_u3_l2_e3",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene a frase com hedging: 'Concordo com você até certo ponto.'",
                            prompt = "Concordo com você até certo ponto.",
                            wordBankTokens = listOf("I", "agree", "with", "you", "to", "some", "extent.", "utterly"),
                            correctAnswer = "I agree with you to some extent.",
                            explanationPt = "'To some extent' modera o grau de concordância de forma elegante.",
                            grammarRuleRef = "Hedging: To some extent"
                        ),
                        Exercise(
                            id = "c1_u3_l2_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça a análise crítica:",
                            prompt = "Qual é a postura do autor em relação ao estudo?",
                            audioText = "While the sample size is impressive, the methodology appears somewhat flawed.",
                            options = listOf(
                                "Reconhece a amostra grande, mas aponta falhas na metodologia com cautela",
                                "Rejeita completamente a amostra por ser pequena",
                                "Confirma que a metodologia é perfeita",
                                "Afirma que os dados foram inventados"
                            ),
                            correctAnswer = "Reconhece a amostra grande, mas aponta falhas na metodologia com cautela",
                            explanationPt = "'Appears somewhat flawed' exemplifica o hedging acadêmico elegante.",
                            grammarRuleRef = "Crítica ponderada com Hedging"
                        ),
                        Exercise(
                            id = "c1_u3_l2_e5",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Conecte cada palavra C1 à sua definição:",
                            prompt = "Vocabulário crítico",
                            matchPairs = listOf(
                                MatchPair("Albeit", "Ainda que (sem verbo)"),
                                MatchPair("Arguably", "Possivelmente / Sustentavelmente"),
                                MatchPair("Ostensibly", "Aparentemente (com ressalva)"),
                                MatchPair("Flawed", "Falho / Defeituoso")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Ferramentas indispensáveis para leitura crítica de artigos e ensaios.",
                            grammarRuleRef = "Léxico crítico C1"
                        ),
                        Exercise(
                            id = "c1_u3_l2_e6",
                            type = ExerciseType.ERROR_CORRECTION,
                            instructionPt = "Corrija o uso gramatical de 'albeit':",
                            prompt = "Frase errada: 'He accepted the offer, albeit he was hesitant.'",
                            options = listOf(
                                "He accepted the offer, albeit hesitantly (ou: although he was hesitant).",
                                "He accepted the offer, albeit he hesitating.",
                                "He accepted the offer, albeit that he was hesitant.",
                                "A frase está correta"
                            ),
                            correctAnswer = "He accepted the offer, albeit hesitantly (ou: although he was hesitant).",
                            explanationPt = "Não colocamos uma oração completa com sujeito e verbo após 'albeit'; use advérbio/adjetivo ('albeit hesitantly') ou troque por 'although'.",
                            grammarRuleRef = "Restrição sintática de Albeit"
                        ),
                        Exercise(
                            id = "c1_u3_l2_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Pronuncie 'albeit' (/ɔːlˈbiːɪt/) com clareza:",
                            prompt = "The recovery was steady, albeit gradual.",
                            audioText = "The recovery was steady, albeit gradual.",
                            correctAnswer = "The recovery was steady albeit gradual",
                            explanationPt = "Excelente cadência na pausa antes de 'albeit'.",
                            grammarRuleRef = "Pronúncia de Albeit"
                        ),
                        Exercise(
                            id = "c1_u3_l2_e8",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'Pode muito bem ser o melhor filme do ano.'",
                            prompt = "Pode muito bem ser o melhor filme do ano.",
                            wordBankTokens = listOf("It", "may", "well", "be", "the", "best", "film", "of", "the", "year."),
                            correctAnswer = "It may well be the best film of the year.",
                            explanationPt = "'May well + verbo' expressa alta probabilidade com elegância.",
                            grammarRuleRef = "Modal enfático: may well"
                        )
                    )
                )
            )
        )
    )
}

package com.example.data

import com.example.model.CefrLevel
import com.example.model.CurriculumUnit
import com.example.model.ExampleSentence
import com.example.model.Exercise
import com.example.model.ExerciseType
import com.example.model.Lesson
import com.example.model.MatchPair
import com.example.model.VocabItem

object CurriculumB1 {
    val units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "b1_u1",
            cefrLevel = CefrLevel.B1,
            order = 1,
            titlePt = "Tempos do Passado & Experiências",
            descriptionPt = "Present Perfect vs Simple Past, Past Continuous e narração.",
            lessons = listOf(
                Lesson(
                    id = "b1_u1_l1",
                    cefrLevel = CefrLevel.B1,
                    unitId = "b1_u1",
                    unitTitle = "Tempos do Passado & Experiências",
                    orderInUnit = 1,
                    title = "Present Perfect vs Simple Past",
                    subtitle = "Experiências de vida e ações com impacto no presente",
                    xpReward = 55,
                    grammarTitle = "Present Perfect (have/has + particípio) vs Simple Past",
                    grammarExplanationPt = "Esta é a divisão mais importante do nível B1:\n• SIMPLE PAST: Ação encerrada com tempo passado DEFINIDO (yesterday, in 2019, last night). Ex: 'I visited Paris in 2019.'\n• PRESENT PERFECT (have/has + 3ª coluna): Ação do passado SEM data específica (experiências de vida: ever/never), ações recentes (just/already/yet) ou que começaram no passado e CONTINUAM até hoje (for/since). Ex: 'I have visited Paris twice.' / 'She has lived here for five years.'",
                    grammarTable = listOf(
                        listOf("Marcador", "Tempo Verbal", "Exemplo"),
                        listOf("yesterday / in 2020 / ago", "Simple Past", "I met him two years ago."),
                        listOf("ever / never / before", "Present Perfect", "Have you ever tried sushi?"),
                        listOf("just / already / yet", "Present Perfect", "She has already finished."),
                        listOf("for (duração) / since (início)", "Present Perfect", "We've worked here since May.")
                    ),
                    portugueseComparisonPt = "EM PORTUGUÊS USAMOS O PRESENTE ('Eu moro aqui há 5 anos') para algo que começou no passado e continua! Em inglês, isso é ERRO GRAVE — jamais diga 'I live here for 5 years' ou 'I am here since 2020'. Obrigatório usar Present Perfect: 'I have lived here for 5 years' / 'I have been here since 2020'.",
                    vocabulary = listOf(
                        VocabItem("Experience", "/ɪkˈspɪriəns/", "Experiência", "Have you ever had a similar experience?", "Você já teve uma experiência parecida?"),
                        VocabItem("Already", "/ɔːlˈredi/", "Já (em afirmativas)", "I have already sent the email.", "Eu já enviei o e-mail."),
                        VocabItem("Yet", "/jet/", "Ainda / Já (neg. e perg.)", "Have they arrived yet?", "Eles já chegaram?"),
                        VocabItem("Since", "/sɪns/", "Desde (ponto inicial)", "We haven't spoken since Monday.", "Não nos falamos desde segunda."),
                        VocabItem("Accomplish", "/əˈkɑːmplɪʃ/", "Realizar / Conquistar", "She has accomplished so much.", "Ela conquistou tanta coisa.")
                    ),
                    examples = listOf(
                        ExampleSentence("I've never been to Japan, but I went to Korea in 2023.", "Nunca estive no Japão, mas fui à Coreia em 2023.", "I've never been / went"),
                        ExampleSentence("Have you finished the report yet?", "Você já terminou o relatório?", "Have you finished ... yet"),
                        ExampleSentence("He has worked as a developer for six years.", "Ele trabalha como desenvolvedor há seis anos.", "has worked ... for"),
                        ExampleSentence("They've just left the office.", "Eles acabaram de sair do escritório.", "'ve just left"),
                        ExampleSentence("Did you see her yesterday?", "Você a viu ontem?", "Did you see")
                    ),
                    culturalPronunciationTipPt = "'Have' e 'has' raramente são pronunciados inteiros em frases afirmativas: 'I have' vira 'I've' (/aɪv/), e 'He has' vira 'He's' (/hiːz/). Como 'He's' pode ser 'He is' ou 'He has', o verbo seguinte decide ('He's working' = is; 'He's worked' = has).",
                    exercises = listOf(
                        Exercise(
                            id = "b1_u1_l1_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Escolha entre Present Perfect e Simple Past:",
                            prompt = "I ___ in São Paulo since 2021, and I ___ a new job last month.",
                            options = listOf(
                                "have lived / started",
                                "live / have started",
                                "lived / started",
                                "have lived / have started"
                            ),
                            correctAnswer = "have lived / started",
                            explanationPt = "'Since 2021' indica continuidade até agora (Present Perfect: have lived). 'Last month' é passado fechado (Simple Past: started).",
                            grammarRuleRef = "Since -> Present Perfect | Last month -> Simple Past"
                        ),
                        Exercise(
                            id = "b1_u1_l1_e2",
                            type = ExerciseType.ERROR_CORRECTION,
                            instructionPt = "Identifique qual parte da frase está errada e selecione a correção:",
                            prompt = "Frase: 'Have you ever went to Canada?'",
                            options = listOf(
                                "Trocar 'went' por 'been' (ou 'gone')",
                                "Trocar 'Have' por 'Did'",
                                "Trocar 'ever' por 'yet'",
                                "A frase está 100% correta"
                            ),
                            correctAnswer = "Trocar 'went' por 'been' (ou 'gone')",
                            explanationPt = "Após 'Have/Has', usamos o particípio passado (3ª coluna): 'go -> went -> gone/been'. 'Went' é apenas Simple Past!",
                            grammarRuleRef = "Particípio passado no Present Perfect"
                        ),
                        Exercise(
                            id = "b1_u1_l1_e3",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'Eu ainda não li este livro.'",
                            prompt = "Eu ainda não li este livro.",
                            wordBankTokens = listOf("I", "haven't", "read", "this", "book", "yet.", "already", "didn't"),
                            correctAnswer = "I haven't read this book yet.",
                            explanationPt = "Para 'ainda não' até o momento presente, usamos Present Perfect negativo + 'yet' no final.",
                            grammarRuleRef = "Haven't + particípio + yet"
                        ),
                        Exercise(
                            id = "b1_u1_l1_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça e identifique o que acabou de acontecer:",
                            prompt = "O que o falante disse?",
                            audioText = "We have just received the confirmation email from the client.",
                            options = listOf(
                                "Acabaram de receber o e-mail de confirmação do cliente",
                                "Vão enviar o e-mail ao cliente amanhã",
                                "Ainda não receberam nenhuma resposta",
                                "Perderam o e-mail de confirmação ontem"
                            ),
                            correctAnswer = "Acabaram de receber o e-mail de confirmação do cliente",
                            explanationPt = "'Have just + particípio' expressa algo que acabou de acontecer há instantes.",
                            grammarRuleRef = "Have just = acabar de"
                        ),
                        Exercise(
                            id = "b1_u1_l1_e5",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Conecte cada advérbio ao seu uso no Present Perfect:",
                            prompt = "Marcadores do Present Perfect",
                            matchPairs = listOf(
                                MatchPair("For", "Duração (for 3 years)"),
                                MatchPair("Since", "Ponto de início (since 2022)"),
                                MatchPair("Just", "Acabou de acontecer"),
                                MatchPair("Yet", "Negativas e perguntas (final)")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Memorizar esses 4 marcadores elimina 90% das dúvidas sobre Present Perfect.",
                            grammarRuleRef = "Marcadores temporais B1"
                        ),
                        Exercise(
                            id = "b1_u1_l1_e6",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte a pergunta: 'Você já trabalhou remotamente?'",
                            prompt = "Você já trabalhou remotamente?",
                            wordBankTokens = listOf("Have", "you", "ever", "worked", "remotely?", "Did", "never"),
                            correctAnswer = "Have you ever worked remotely?",
                            explanationPt = "'Ever' em perguntas significa 'alguma vez na vida / já'.",
                            grammarRuleRef = "Have you ever + particípio?"
                        ),
                        Exercise(
                            id = "b1_u1_l1_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Diga a frase ligando 'I've' e 'for':",
                            prompt = "I have studied English for two years.",
                            audioText = "I have studied English for two years.",
                            correctAnswer = "I have studied English for two years",
                            explanationPt = "Perfeito para descrever sua própria jornada no inglês!",
                            grammarRuleRef = "Duração até o presente"
                        ),
                        Exercise(
                            id = "b1_u1_l1_e8",
                            type = ExerciseType.ERROR_CORRECTION,
                            instructionPt = "Corrija o erro típico de tradução do português:",
                            prompt = "Frase errada: 'I live in Brazil since I was born.'",
                            options = listOf(
                                "I have lived in Brazil since I was born.",
                                "I am living in Brazil since I was born.",
                                "I lived in Brazil since I am born.",
                                "I living in Brazil since I was born."
                            ),
                            correctAnswer = "I have lived in Brazil since I was born.",
                            explanationPt = "Ações iniciadas no passado que seguem verdadeiras hoje exigem Present Perfect ('have lived'), não presente simples.",
                            grammarRuleRef = "Since + Present Perfect"
                        )
                    )
                ),
                Lesson(
                    id = "b1_u1_l2",
                    cefrLevel = CefrLevel.B1,
                    unitId = "b1_u1",
                    unitTitle = "Tempos do Passado & Experiências",
                    orderInUnit = 2,
                    title = "Past Continuous & Used to",
                    subtitle = "Ações interrompidas e hábitos antigos que mudaram",
                    xpReward = 55,
                    grammarTitle = "Past Continuous (was/were + -ing) e Used to",
                    grammarExplanationPt = "1. PAST CONTINUOUS (was/were + verbo-ing): Descreve uma ação em andamento no passado (pano de fundo) que frequentemente é interrompida por uma ação curta no Simple Past. Use 'while' (enquanto) para a ação longa e 'when' (quando) para a interrupção: 'I was cooking dinner WHEN the lights went out.'\n2. USED TO + verbo base: Indica hábitos repetidos ou estados no passado que NÃO existem mais hoje. Negativa/Pergunta: 'didn't use to' / 'Did you use to...?' (sem o 'd'!).",
                    grammarTable = listOf(
                        listOf("Estrutura", "Uso", "Exemplo"),
                        listOf("was/were + -ing", "Ação em curso no passado", "She was driving at 8 p.m."),
                        listOf("when + Simple Past", "Interrupção pontual", "...when her phone rang."),
                        listOf("used to + verbo", "Hábito passado extinto", "I used to play soccer every day."),
                        listOf("didn't use to", "Não costumava antes", "We didn't use to have smartphones.")
                    ),
                    portugueseComparisonPt = "Cuidado para não confundir 'used to' (costumava no passado) com 'be used to + -ing' (estar acostumado a algo no presente)! Ex: 'I used to wake up early' (eu costumava acordar cedo, não mais) vs 'I'm used to waking up early' (estou acostumado a acordar cedo). E atenção: no presente NÃO existe 'I use to' para 'eu costumo' — use 'I usually'!",
                    vocabulary = listOf(
                        VocabItem("Meanwhile", "/ˈmiːnwaɪl/", "Enquanto isso", "Meanwhile, the team was preparing the slides.", "Enquanto isso, a equipe estava preparando os slides."),
                        VocabItem("Power outage", "/ˈpaʊər ˈaʊtɪdʒ/", "Queda de energia", "We had a power outage while I was working.", "Tivemos uma queda de energia enquanto eu trabalhava."),
                        VocabItem("Childhood", "/ˈtʃaɪldhʊd/", "Infância", "In my childhood, I used to climb trees.", "Na minha infância, eu costumava subir em árvores."),
                        VocabItem("Interrupt", "/ˌɪntəˈrʌpt/", "Interromper", "Sorry to interrupt while you're speaking.", "Desculpe interromper enquanto você fala."),
                        VocabItem("Eventually", "/ɪˈventʃuəli/", "Finalmente / Por fim (falso cognato!)", "Eventually, the rain stopped.", "Por fim, a chuva parou.")
                    ),
                    examples = listOf(
                        ExampleSentence("While I was walking home, I ran into an old friend.", "Enquanto caminhava para casa, encontrei um velho amigo por acaso.", "was walking / ran into"),
                        ExampleSentence("They were discussing the contract when the manager arrived.", "Eles estavam discutindo o contrato quando o gerente chegou.", "were discussing / arrived"),
                        ExampleSentence("I used to drink a lot of soda, but now I prefer water.", "Eu costumava tomar muito refrigerante, mas agora prefiro água.", "used to drink"),
                        ExampleSentence("Did you use to live in another city?", "Você costumava morar em outra cidade?", "Did you use to"),
                        ExampleSentence("She wasn't paying attention during the call.", "Ela não estava prestando atenção durante a ligação.", "wasn't paying")
                    ),
                    culturalPronunciationTipPt = "'Used to' é pronunciado junto como /ˈjuːstə/ (o 'd' some na ligação com o 't' de 'to'!). E atenção ao falso cognato 'eventually': ele NÃO significa 'eventualmente' (= às vezes / occasionally), mas sim 'no fim das contas / finalmente'!",
                    exercises = listOf(
                        Exercise(
                            id = "b1_u1_l2_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Combine ação contínua e interrupção no passado:",
                            prompt = "While she ___ dinner, her brother ___ with great news.",
                            options = listOf(
                                "was making / called",
                                "made / was calling",
                                "was making / was calling",
                                "makes / called"
                            ),
                            correctAnswer = "was making / called",
                            explanationPt = "A ação longa de fundo ('while she was making') foi interrompida pela ação pontual ('called').",
                            grammarRuleRef = "While + Past Continuous | Simple Past"
                        ),
                        Exercise(
                            id = "b1_u1_l2_e2",
                            type = ExerciseType.ERROR_CORRECTION,
                            instructionPt = "Corrija o erro na negativa de 'used to':",
                            prompt = "Frase errada: 'He didn't used to like vegetables.'",
                            options = listOf(
                                "He didn't use to like vegetables.",
                                "He doesn't used to like vegetables.",
                                "He wasn't use to like vegetables.",
                                "He didn't used liking vegetables."
                            ),
                            correctAnswer = "He didn't use to like vegetables.",
                            explanationPt = "Com o auxiliar 'didn't', 'used' perde o '-d' e volta para 'use to'.",
                            grammarRuleRef = "Negativa: didn't use to"
                        ),
                        Exercise(
                            id = "b1_u1_l2_e3",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'Eu costumava morar perto da praia.'",
                            prompt = "Eu costumava morar perto da praia.",
                            wordBankTokens = listOf("I", "used", "to", "live", "near", "the", "beach.", "usually"),
                            correctAnswer = "I used to live near the beach.",
                            explanationPt = "Hábito ou moradia do passado que mudou usa 'used to + verbo base'.",
                            grammarRuleRef = "Used to para estados passados"
                        ),
                        Exercise(
                            id = "b1_u1_l2_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça a narrativa:",
                            prompt = "Qual é o sentido real de 'eventually' nesta frase?",
                            audioText = "We waited in traffic for an hour, and eventually we reached the airport.",
                            options = listOf(
                                "Finalmente / por fim chegamos ao aeroporto",
                                "Às vezes chegamos ao aeroporto",
                                "Nunca chegamos ao aeroporto",
                                "Eventualmente pegamos outro caminho"
                            ),
                            correctAnswer = "Finalmente / por fim chegamos ao aeroporto",
                            explanationPt = "'Eventually' significa 'por fim / depois de um tempo', nunca 'de vez em quando'.",
                            grammarRuleRef = "Falso cognato: Eventually"
                        ),
                        Exercise(
                            id = "b1_u1_l2_e5",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Conecte os conectivos e estruturas de narração:",
                            prompt = "Associe corretamente",
                            matchPairs = listOf(
                                MatchPair("While", "Enquanto (ação longa)"),
                                MatchPair("Meanwhile", "Enquanto isso"),
                                MatchPair("Eventually", "Finalmente / Por fim"),
                                MatchPair("Used to", "Costumava (no passado)")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Estes conectivos tornam suas histórias muito mais fluidas e naturais.",
                            grammarRuleRef = "Conectivos de narração B1"
                        ),
                        Exercise(
                            id = "b1_u1_l2_e6",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'O que você estava fazendo ontem às 20h?'",
                            prompt = "O que você estava fazendo ontem às 20h?",
                            wordBankTokens = listOf("What", "were", "you", "doing", "yesterday", "at", "8 p.m.?", "did"),
                            correctAnswer = "What were you doing yesterday at 8 p.m.?",
                            explanationPt = "Para perguntar o que estava em progresso em um horário específico do passado, use Past Continuous.",
                            grammarRuleRef = "Interrogativa Past Continuous"
                        ),
                        Exercise(
                            id = "b1_u1_l2_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Fale ligando 'used to' (/ˈjuːstə/):",
                            prompt = "I used to wake up much later on Sundays.",
                            audioText = "I used to wake up much later on Sundays.",
                            correctAnswer = "I used to wake up much later on Sundays",
                            explanationPt = "Pratique o ritmo natural de 'I used to wake up'.",
                            grammarRuleRef = "Pronúncia de Used to"
                        ),
                        Exercise(
                            id = "b1_u1_l2_e8",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Como dizer 'Eu costumo estudar de manhã' (no PRESENTE)?",
                            prompt = "Hábito atual:",
                            options = listOf(
                                "I usually study in the morning.",
                                "I use to study in the morning.",
                                "I used to study in the morning.",
                                "I am used to study in the morning."
                            ),
                            correctAnswer = "I usually study in the morning.",
                            explanationPt = "'Used to' existe APENAS no passado. Para hábitos presentes, use 'usually' ou 'normally'.",
                            grammarRuleRef = "Usually (presente) vs Used to (passado)"
                        )
                    )
                )
            )
        ),
        CurriculumUnit(
            id = "b1_u2",
            cefrLevel = CefrLevel.B1,
            order = 2,
            titlePt = "Condicionais & Voz Passiva",
            descriptionPt = "First e Second Conditionals e introdução à Voz Passiva.",
            lessons = listOf(
                Lesson(
                    id = "b1_u2_l1",
                    cefrLevel = CefrLevel.B1,
                    unitId = "b1_u2",
                    unitTitle = "Condicionais & Voz Passiva",
                    orderInUnit = 1,
                    title = "First & Second Conditionals",
                    subtitle = "Situações reais possíveis vs cenários hipotéticos",
                    xpReward = 55,
                    grammarTitle = "Condicionais 1 e 2 (If + Present vs If + Past)",
                    grammarExplanationPt = "• FIRST CONDITIONAL (Real / Provável no futuro):\n  If + Simple Present, ... will/can/should + verbo base.\n  Ex: 'If it rains tomorrow, I'll stay home.' (É possível chover.)\n• SECOND CONDITIONAL (Hipotética / Imaginária no presente ou futuro):\n  If + Simple Past, ... would ('d) / could + verbo base.\n  Ex: 'If I had more money, I would travel around the world.' (Não tenho agora, estou imaginando.)\n  Nota clássica: Com o verbo 'to be', preferimos 'were' para todas as pessoas em situações hipotéticas: 'If I were you...' (Se eu fosse você...).",
                    grammarTable = listOf(
                        listOf("Tipo", "Condição (If)", "Resultado", "Sentido"),
                        listOf("1st Conditional", "If + Presente", "will + verbo", "Real e provável"),
                        listOf("2nd Conditional", "If + Passado", "would + verbo", "Imaginário / conselho"),
                        listOf("Conselho fixo", "If I were you,", "I would + verbo", "Se eu fosse você...")
                    ),
                    portugueseComparisonPt = "ALERTA CRÍTICO: Em português dizemos 'Se eu TIVESSE tempo, eu IRIA' (Subjuntivo) ou 'Se eu FOR lá, eu te ligo' (Futuro do Subjuntivo). Em inglês NUNCA coloque 'will' nem 'would' dentro da parte com 'IF'! Diga 'If I GO there, I will call you' (nunca 'If I will go') e 'If I HAD time, I would go' (nunca 'If I would have').",
                    vocabulary = listOf(
                        VocabItem("Opportunity", "/ˌɑːpərˈtuːnəti/", "Oportunidade", "If you get the opportunity, take it.", "Se você tiver a oportunidade, agarre-a."),
                        VocabItem("Remote", "/rɪˈmoʊt/", "Remoto / A distância", "If I worked remotely, I'd move to the coast.", "Se eu trabalhasse remotamente, me mudaria para o litoral."),
                        VocabItem("Negotiate", "/nɪˈɡoʊʃieɪt/", "Negociar", "If I were you, I would negotiate the salary.", "Se eu fosse você, negociaria o salário."),
                        VocabItem("Unless", "/ənˈles/", "A menos que (= if not)", "We won't finish unless we focus.", "Não vamos terminar a menos que foquemos."),
                        VocabItem("Lottery", "/ˈlɑːtəri/", "Loteria", "What would you do if you won the lottery?", "O que você faria se ganhasse na loteria?")
                    ),
                    examples = listOf(
                        ExampleSentence("If she studies hard, she will pass the exam.", "Se ela estudar bastante, passará na prova.", "studies / will pass"),
                        ExampleSentence("If I spoke fluent French, I'd apply for that job.", "Se eu falasse francês fluente, me candidataria àquela vaga.", "spoke / 'd apply"),
                        ExampleSentence("If I were you, I wouldn't worry about it.", "Se eu fosse você, não me preocuparia com isso.", "were / wouldn't"),
                        ExampleSentence("You won't catch the bus unless you hurry.", "Você não vai pegar o ônibus a menos que se apresse.", "unless"),
                        ExampleSentence("What would happen if everyone worked four days a week?", "O que aconteceria se todos trabalhassem quatro dias por semana?", "would happen / worked")
                    ),
                    culturalPronunciationTipPt = "'Would' vira apenas um som suave de 'd' na fala rápida: 'I would' -> 'I'd' (/aɪd/), 'What would' -> 'What'd' (/ˈwʌtəd/). E lembre-se: 'If I were you' é uma das expressões mais queridas para dar conselhos gentis.",
                    exercises = listOf(
                        Exercise(
                            id = "b1_u2_l1_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Complete a Second Conditional (situação hipotética):",
                            prompt = "If I ___ more free time, I ___ learn how to play the piano.",
                            options = listOf("had / would", "have / would", "would have / would", "had / will"),
                            correctAnswer = "had / would",
                            explanationPt = "Second Conditional usa Simple Past na cláusula do 'If' ('had') e 'would' na cláusula principal.",
                            grammarRuleRef = "If + Simple Past, would + verbo"
                        ),
                        Exercise(
                            id = "b1_u2_l1_e2",
                            type = ExerciseType.ERROR_CORRECTION,
                            instructionPt = "Corrija o erro clássico com 'will' na cláusula 'if':",
                            prompt = "Frase errada: 'If it will rain tomorrow, we will cancel the picnic.'",
                            options = listOf(
                                "If it rains tomorrow, we will cancel the picnic.",
                                "If it rained tomorrow, we will cancel the picnic.",
                                "If it raining tomorrow, we cancel the picnic.",
                                "A frase está correta"
                            ),
                            correctAnswer = "If it rains tomorrow, we will cancel the picnic.",
                            explanationPt = "Na First Conditional, após 'if' usamos Simple Present ('rains'), nunca 'will'.",
                            grammarRuleRef = "Sem 'will' após 'if'"
                        ),
                        Exercise(
                            id = "b1_u2_l1_e3",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene o conselho: 'Se eu fosse você, eu aceitaria a oferta.'",
                            prompt = "Se eu fosse você, eu aceitaria a oferta.",
                            wordBankTokens = listOf("If", "I", "were", "you,", "I", "would", "accept", "the", "offer.", "am"),
                            correctAnswer = "If I were you, I would accept the offer.",
                            explanationPt = "Em condicionais hipotéticas, 'If I were you' é a forma padrão culta e natural.",
                            grammarRuleRef = "If I were you, I would..."
                        ),
                        Exercise(
                            id = "b1_u2_l1_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça a condição e responda:",
                            prompt = "Qual é a condição para o projeto dar certo?",
                            audioText = "We won't finish on time unless everyone collaborates.",
                            options = listOf(
                                "Todos precisam colaborar para terminar no prazo",
                                "Ninguém precisa colaborar desta vez",
                                "O prazo já foi estendido",
                                "Eles vão cancelar o projeto se todos ajudarem"
                            ),
                            correctAnswer = "Todos precisam colaborar para terminar no prazo",
                            explanationPt = "'Unless' equivale a 'if not' ('a menos que todos colaborem').",
                            grammarRuleRef = "Unless = if not"
                        ),
                        Exercise(
                            id = "b1_u2_l1_e5",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Relacione início e fim lógico das condicionais:",
                            prompt = "Complete as ideias",
                            matchPairs = listOf(
                                MatchPair("If it's sunny,", "we'll go to the park."),
                                MatchPair("If I were rich,", "I'd buy an island."),
                                MatchPair("Unless you study,", "you won't pass."),
                                MatchPair("If she calls,", "tell her I'm busy.")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Observe a concordância exata entre presente+will e passado+would.",
                            grammarRuleRef = "Concordância das condicionais"
                        ),
                        Exercise(
                            id = "b1_u2_l1_e6",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'O que você faria se falasse inglês perfeitamente?'",
                            prompt = "O que você faria se falasse inglês perfeitamente?",
                            wordBankTokens = listOf("What", "would", "you", "do", "if", "you", "spoke", "English", "perfectly?"),
                            correctAnswer = "What would you do if you spoke English perfectly?",
                            explanationPt = "Pergunta hipotética usa 'would' na pergunta e Simple Past ('spoke') após 'if'.",
                            grammarRuleRef = "2nd Conditional em perguntas"
                        ),
                        Exercise(
                            id = "b1_u2_l1_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Pratique em voz alta:",
                            prompt = "If I were you, I would negotiate the deadline.",
                            audioText = "If I were you, I would negotiate the deadline.",
                            correctAnswer = "If I were you I would negotiate the deadline",
                            explanationPt = "Capriche na pronúncia de 'negotiate' (/nɪˈɡoʊʃieɪt/).",
                            grammarRuleRef = "Pronúncia fluente de condicionais"
                        ),
                        Exercise(
                            id = "b1_u2_l1_e8",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Substitua 'if ... not' por uma única palavra:",
                            prompt = "I won't go to the party if you don't come with me.",
                            options = listOf("unless", "despite", "although", "whereas"),
                            correctAnswer = "unless",
                            explanationPt = "'Unless you come with me' significa exatamente 'if you don't come with me'.",
                            grammarRuleRef = "Uso de Unless"
                        )
                    )
                ),
                Lesson(
                    id = "b1_u2_l2",
                    cefrLevel = CefrLevel.B1,
                    unitId = "b1_u2",
                    unitTitle = "Condicionais & Voz Passiva",
                    orderInUnit = 2,
                    title = "Voz Passiva Básica",
                    subtitle = "Focar na ação ou no resultado (is made, was built)",
                    xpReward = 55,
                    grammarTitle = "Passive Voice (Be + Particípio Passado)",
                    grammarExplanationPt = "Usamos a Voz Passiva quando o foco está no QUE aconteceu (ou no objeto que recebeu a ação), e não em quem fez, ou quando o autor é desconhecido/óbvio.\n• Fórmula: Verbo TO BE (no tempo desejado) + Particípio Passado (3ª coluna).\n• Presente: 'Coffee is grown in Brazil.' (O café é cultivado no Brasil.)\n• Passado: 'This app was built in 2026.' (Este app foi construído em 2026.)\n• Futuro: 'The results will be announced tomorrow.'\n• Para citar quem realizou a ação, use 'by': 'Directed by Christopher Nolan.'",
                    grammarTable = listOf(
                        listOf("Tempo", "Voz Ativa", "Voz Passiva"),
                        listOf("Presente", "People speak English here.", "English is spoken here."),
                        listOf("Passado", "Da Vinci painted it.", "It was painted by Da Vinci."),
                        listOf("Present Perfect", "Someone has fixed it.", "It has been fixed."),
                        listOf("Modal / Futuro", "We will send the package.", "The package will be sent.")
                    ),
                    portugueseComparisonPt = "Em português usamos muito o 'se' indeterminado ('Fala-se inglês aqui', 'Vendem-se casas', 'Conserta-se sapatos'). Em inglês NÃO existe essa construção com 'se'! A solução natural e obrigatória é usar a Voz Passiva: 'English is spoken here', 'Houses are sold', 'Shoes are repaired'.",
                    vocabulary = listOf(
                        VocabItem("Manufacture", "/ˌmænjuˈfæktʃər/", "Fabricar", "These chips are manufactured in Asia.", "Estes chips são fabricados na Ásia."),
                        VocabItem("Deliver", "/dɪˈlɪvər/", "Entregar", "Your order was delivered this morning.", "Seu pedido foi entregue esta manhã."),
                        VocabItem("Invent", "/ɪnˈvent/", "Inventar", "The telephone was invented in the 19th century.", "O telefone foi inventado no século XIX."),
                        VocabItem("Publish", "/ˈpʌblɪʃ/", "Publicar", "The report will be published next week.", "O relatório será publicado na próxima semana."),
                        VocabItem("Release", "/rɪˈliːs/", "Lançar / Divulgar", "The new update was released yesterday.", "A nova atualização foi lançada ontem.")
                    ),
                    examples = listOf(
                        ExampleSentence("Portuguese is spoken in Brazil and Portugal.", "Fala-se português no Brasil e em Portugal.", "is spoken"),
                        ExampleSentence("The Mona Lisa was painted by Leonardo da Vinci.", "A Mona Lisa foi pintada por Leonardo da Vinci.", "was painted by"),
                        ExampleSentence("All flights were canceled due to the storm.", "Todos os voos foram cancelados devido à tempestade.", "were canceled"),
                        ExampleSentence("The winners will be chosen by the jury.", "Os vencedores serão escolhidos pelo júri.", "will be chosen"),
                        ExampleSentence("My bike was stolen last night!", "Minha bicicleta foi roubada ontem à noite!", "was stolen")
                    ),
                    culturalPronunciationTipPt = "Em placas, avisos e notícias em inglês, a voz passiva costuma ser abreviada (reduzida): 'Made in Brazil' (em vez de 'This is made in Brazil') ou 'Batteries not included'.",
                    exercises = listOf(
                        Exercise(
                            id = "b1_u2_l2_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Passe para a voz passiva no passado:",
                            prompt = "This historic bridge ___ in 1895.",
                            options = listOf("was built", "built", "was build", "is built"),
                            correctAnswer = "was built",
                            explanationPt = "Passado passivo singular usa 'was' + particípio irregular de build ('built').",
                            grammarRuleRef = "Passiva no passado: was/were + particípio"
                        ),
                        Exercise(
                            id = "b1_u2_l2_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Como traduzir 'Fala-se espanhol aqui'?",
                            prompt = "Placa em uma loja:",
                            options = listOf(
                                "Spanish is spoken here.",
                                "Speaks Spanish here.",
                                "Spanish speaks here.",
                                "Spanish is spoke here."
                            ),
                            correctAnswer = "Spanish is spoken here.",
                            explanationPt = "Indeterminação com '-se' em português vira Voz Passiva em inglês ('is spoken').",
                            grammarRuleRef = "Equivalente ao 'se' indeterminado"
                        ),
                        Exercise(
                            id = "b1_u2_l2_e3",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'O e-mail foi enviado pelo gerente.'",
                            prompt = "O e-mail foi enviado pelo gerente.",
                            wordBankTokens = listOf("The", "email", "was", "sent", "by", "the", "manager.", "for"),
                            correctAnswer = "The email was sent by the manager.",
                            explanationPt = "O agente da passiva ('pelo...') usa sempre 'by', nunca 'for'.",
                            grammarRuleRef = "Agente da passiva -> by"
                        ),
                        Exercise(
                            id = "b1_u2_l2_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça o aviso de entrega:",
                            prompt = "Quando o pacote chegará?",
                            audioText = "Your package will be delivered tomorrow afternoon.",
                            options = listOf(
                                "Será entregue amanhã à tarde",
                                "Foi entregue ontem à tarde",
                                "Está sendo embalado agora",
                                "Foi cancelado pelo remetente"
                            ),
                            correctAnswer = "Será entregue amanhã à tarde",
                            explanationPt = "'Will be delivered' é a voz passiva no futuro.",
                            grammarRuleRef = "Passiva no futuro: will be + particípio"
                        ),
                        Exercise(
                            id = "b1_u2_l2_e5",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Conecte cada verbo ao seu particípio passado:",
                            prompt = "Base -> Particípio (usado na passiva)",
                            matchPairs = listOf(
                                MatchPair("Speak", "Spoken"),
                                MatchPair("Write", "Written"),
                                MatchPair("Build", "Built"),
                                MatchPair("Steal", "Stolen")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "A voz passiva sempre exige a 3ª coluna dos verbos irregulares.",
                            grammarRuleRef = "Particípios irregulares"
                        ),
                        Exercise(
                            id = "b1_u2_l2_e6",
                            type = ExerciseType.ERROR_CORRECTION,
                            instructionPt = "Corrija o erro na frase passiva:",
                            prompt = "Frase errada: 'The article was wrote by a famous journalist.'",
                            options = listOf(
                                "Trocar 'wrote' por 'written'",
                                "Trocar 'was' por 'were'",
                                "Trocar 'by' por 'from'",
                                "Remover 'was'"
                            ),
                            correctAnswer = "Trocar 'wrote' por 'written'",
                            explanationPt = "'Wrote' é Simple Past; na passiva precisamos do particípio 'written'.",
                            grammarRuleRef = "Was + particípio (written)"
                        ),
                        Exercise(
                            id = "b1_u2_l2_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Diga em voz alta:",
                            prompt = "The new version was released yesterday.",
                            audioText = "The new version was released yesterday.",
                            correctAnswer = "The new version was released yesterday",
                            explanationPt = "Pronuncie 'released' como /rɪˈliːst/ (sem sílaba extra no final).",
                            grammarRuleRef = "Pronúncia da passiva"
                        ),
                        Exercise(
                            id = "b1_u2_l2_e8",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'Estes carros são fabricados no Brasil.'",
                            prompt = "Estes carros são fabricados no Brasil.",
                            wordBankTokens = listOf("These", "cars", "are", "made", "in", "Brazil.", "is", "make"),
                            correctAnswer = "These cars are made in Brazil.",
                            explanationPt = "'These cars' é plural, então usamos 'are' + particípio 'made'.",
                            grammarRuleRef = "Passiva plural no presente"
                        )
                    )
                )
            )
        ),
        CurriculumUnit(
            id = "b1_u3",
            cefrLevel = CefrLevel.B1,
            order = 3,
            titlePt = "Relative Clauses & Phrasal Verbs",
            descriptionPt = "Who, which, that, where e os Phrasal Verbs essenciais com conectivos.",
            lessons = listOf(
                Lesson(
                    id = "b1_u3_l1",
                    cefrLevel = CefrLevel.B1,
                    unitId = "b1_u3",
                    unitTitle = "Relative Clauses & Phrasal Verbs",
                    orderInUnit = 1,
                    title = "Relative Clauses (Who, Which, That, Where)",
                    subtitle = "Conectar ideias com clareza e sem repetições",
                    xpReward = 55,
                    grammarTitle = "Orações Relativas: Who, Which, That, Where, Whose",
                    grammarExplanationPt = "Pronomes relativos conectam duas frases para explicar quem ou o quê estamos descrevendo:\n• WHO (ou THAT): Para PESSOAS. Ex: 'The woman who lives next door is a pilot.'\n• WHICH (ou THAT): Para COISAS e animais. Ex: 'The laptop which I bought is super fast.'\n• WHERE: Para LUGARES ('onde'). Ex: 'That's the café where we met.'\n• WHOSE: Indica POSSE ('cujo/cuja'). Ex: 'The designer whose work won the prize is Brazilian.'\nRegra de ouro: Em cláusulas com vírgula (explicativas), NÃO podemos usar 'that' — use apenas 'who' ou 'which'!",
                    grammarTable = listOf(
                        listOf("Pronome", "Referente", "Exemplo"),
                        listOf("who / that", "Pessoas", "He is the engineer who built it."),
                        listOf("which / that", "Objetos / Ideias", "The book that you lent me is great."),
                        listOf("where", "Lugares", "The city where I grew up is quiet."),
                        listOf("whose", "Posse (cujo)", "A friend whose sister lives in NY.")
                    ),
                    portugueseComparisonPt = "Cuidado com 'that' após vírgula! Em português até falamos 'Meu irmão, que mora em Recife...', mas em inglês NÃO se usa 'that' depois de vírgula: diga 'My brother, WHO lives in Recife, is visiting me' (nunca ', that lives'). E para posse, não traduza 'do qual o nome' — use simplesmente 'whose name'!",
                    vocabulary = listOf(
                        VocabItem("Colleague", "/ˈkɑːliːɡ/", "Colega de trabalho", "The colleague who sits next to me is helpful.", "O colega que senta ao meu lado é prestativo."),
                        VocabItem("Feature", "/ˈfiːtʃər/", "Funcionalidade / Recurso", "This is the feature that users love.", "Este é o recurso que os usuários adoram."),
                        VocabItem("Reliable", "/rɪˈlaɪəbl/", "Confiável", "She is someone who is always reliable.", "Ela é alguém que é sempre confiável."),
                        VocabItem("Hometown", "/ˈhoʊmtaʊn/", "Cidade natal", "This is the hometown where I was raised.", "Esta é a cidade natal onde fui criado."),
                        VocabItem("Feedback", "/ˈfiːdbæk/", "Retorno / Avaliação", "The feedback which we received was positive.", "O retorno que recebemos foi positivo.")
                    ),
                    examples = listOf(
                        ExampleSentence("The teacher who helped me was very patient.", "A professora que me ajudou foi muito paciente.", "who helped"),
                        ExampleSentence("Do you remember the restaurant where we ate sushi?", "Você lembra do restaurante onde comemos sushi?", "where we ate"),
                        ExampleSentence("London, which is the capital of the UK, has great museums.", "Londres, que é a capital do Reino Unido, tem ótimos museus.", ", which is"),
                        ExampleSentence("That's the startup whose founder spoke at the event.", "Aquela é a startup cujo fundador falou no evento.", "whose founder"),
                        ExampleSentence("The movie (that) we watched last night was brilliant.", "O filme que assistimos ontem à noite foi brilhante.", "(that)")
                    ),
                    culturalPronunciationTipPt = "Quando 'who/which/that' funciona como OBJETO da frase (seguido de outro sujeito, ex: 'The book [that] I bought'), os nativos frequentemente OMITAM o pronome na fala: 'The book I bought is great!' — isso soa super fluente.",
                    exercises = listOf(
                        Exercise(
                            id = "b1_u3_l1_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Complete com o pronome relativo correto (atenção à vírgula!):",
                            prompt = "My cousin Sofia, ___ works in Lisbon, is coming to visit.",
                            options = listOf("who", "that", "which", "whose"),
                            correctAnswer = "who",
                            explanationPt = "Para pessoas após vírgula (non-defining relative clause), só podemos usar 'who', nunca 'that'.",
                            grammarRuleRef = "Sem 'that' após vírgula"
                        ),
                        Exercise(
                            id = "b1_u3_l1_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Qual pronome indica posse ('cujo')?",
                            prompt = "I met an author ___ latest novel became a bestseller.",
                            options = listOf("whose", "who's", "which", "where"),
                            correctAnswer = "whose",
                            explanationPt = "'Whose' indica posse ('cujo último romance'). Não confunda com 'who's' (= who is / who has).",
                            grammarRuleRef = "Whose (posse) vs Who's"
                        ),
                        Exercise(
                            id = "b1_u3_l1_e3",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'Esta é a cafeteria onde eu costumo estudar.'",
                            prompt = "Esta é a cafeteria onde eu costumo estudar.",
                            wordBankTokens = listOf("This", "is", "the", "café", "where", "I", "usually", "study.", "which"),
                            correctAnswer = "This is the café where I usually study.",
                            explanationPt = "Para indicar 'em qual lugar' a ação ocorre, usamos 'where'.",
                            grammarRuleRef = "Where para lugares"
                        ),
                        Exercise(
                            id = "b1_u3_l1_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça a frase e escolha o sentido:",
                            prompt = "Sobre quem ou o que estão falando?",
                            audioText = "The software update that was released yesterday fixed three major bugs.",
                            options = listOf(
                                "Uma atualização de software que corrigiu três erros graves",
                                "Um computador novo comprado ontem",
                                "Um desenvolvedor que saiu da empresa",
                                "Um bug que impediu o lançamento"
                            ),
                            correctAnswer = "Uma atualização de software que corrigiu três erros graves",
                            explanationPt = "'That was released' conecta a atualização ao resultado ('fixed three major bugs').",
                            grammarRuleRef = "Relative clause + Passiva"
                        ),
                        Exercise(
                            id = "b1_u3_l1_e5",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Conecte cada pronome relativo ao seu uso:",
                            prompt = "Pronomes relativos",
                            matchPairs = listOf(
                                MatchPair("Who", "Pessoas"),
                                MatchPair("Which", "Objetos / ideias"),
                                MatchPair("Where", "Lugares"),
                                MatchPair("Whose", "Posse (cujo)")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Base sólida para construir frases complexas de nível B1+.",
                            grammarRuleRef = "Tabela de relative pronouns"
                        ),
                        Exercise(
                            id = "b1_u3_l1_e6",
                            type = ExerciseType.ERROR_CORRECTION,
                            instructionPt = "Identifique o erro na frase relativa:",
                            prompt = "Frase errada: 'The hotel who we stayed at was amazing.'",
                            options = listOf(
                                "Trocar 'who' por 'which' ou 'that' (ou usar 'where' sem 'at')",
                                "Trocar 'stayed' por 'stay'",
                                "Remover 'was'",
                                "Trocar 'amazing' por 'amazed'"
                            ),
                            correctAnswer = "Trocar 'who' por 'which' ou 'that' (ou usar 'where' sem 'at')",
                            explanationPt = "Hotel é uma coisa/lugar, nunca uma pessoa ('who').",
                            grammarRuleRef = "Who apenas para pessoas"
                        ),
                        Exercise(
                            id = "b1_u3_l1_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Pratique omitindo o pronome opcional (fala natural):",
                            prompt = "The movie we watched yesterday was great.",
                            audioText = "The movie we watched yesterday was great.",
                            correctAnswer = "The movie we watched yesterday was great",
                            explanationPt = "Note como 'The movie we watched' soa fluido e natural sem precisar de 'that'.",
                            grammarRuleRef = "Omissão natural do objeto relativo"
                        ),
                        Exercise(
                            id = "b1_u3_l1_e8",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'O livro que está sobre a mesa é meu.'",
                            prompt = "O livro que está sobre a mesa é meu.",
                            wordBankTokens = listOf("The", "book", "which", "is", "on", "the", "table", "is", "mine.", "who"),
                            correctAnswer = "The book which is on the table is mine.",
                            explanationPt = "Quando o relativo é sujeito do verbo seguinte ('which is'), ele NÃO pode ser omitido.",
                            grammarRuleRef = "Sujeito relativo obrigatório"
                        )
                    )
                ),
                Lesson(
                    id = "b1_u3_l2",
                    cefrLevel = CefrLevel.B1,
                    unitId = "b1_u3",
                    unitTitle = "Relative Clauses & Phrasal Verbs",
                    orderInUnit = 2,
                    title = "Phrasal Verbs Essenciais & Conectivos",
                    subtitle = "Give up, figure out, look forward to e argumentação",
                    xpReward = 60,
                    grammarTitle = "Phrasal Verbs e Conectivos de Opinião (Although, However, Therefore)",
                    grammarExplanationPt = "Phrasal Verbs combinam um verbo + preposição/advérbio criando um significado novo:\n• Separáveis: quando o objeto é um PRONOME (it/them), ele TEM QUE ir no meio! Ex: 'Turn off the light' ou 'Turn the light off' -> MAS obrigatoriamente 'Turn IT off' (nunca 'Turn off it').\n• Conectivos de opinião: 'Although' (embora + frase), 'Despite / In spite of' (apesar de + substantivo/-ing), 'However' (no entanto), 'Therefore' (portanto).",
                    grammarTable = listOf(
                        listOf("Phrasal Verb", "Significado", "Exemplo"),
                        listOf("figure out", "descobrir / resolver", "Let's figure out the problem."),
                        listOf("give up", "desistir", "Never give up on your goals."),
                        listOf("put off", "adiar", "We had to put the meeting off."),
                        listOf("look forward to", "estar ansioso por", "I look forward to seeing you.")
                    ),
                    portugueseComparisonPt = "Duas armadilhas clássicas:\n1. Após 'look forward to' (aguardar ansiosamente), o 'to' é PREPOSIÇÃO, então o verbo seguinte vai para o -ING: 'I look forward to MEETING you', jamais 'to meet you'!\n2. Não confunda 'Although' (Embora + sujeito+verbo: 'Although it rained...') com 'Despite' (Apesar de + substantivo/-ing: 'Despite the rain...'). Nunca diga 'Despite of'!",
                    vocabulary = listOf(
                        VocabItem("Figure out", "/ˈfɪɡjər aʊt/", "Entender / Resolver", "I finally figured out how it works.", "Finalmente entendi como funciona."),
                        VocabItem("Put off", "/pʊt ɔːf/", "Adiar", "Stop putting off your tasks.", "Pare de adiar suas tarefas."),
                        VocabItem("Run out of", "/rʌn aʊt əv/", "Ficar sem (acabar o estoque)", "We ran out of coffee.", "Ficamos sem café."),
                        VocabItem("Although", "/ɔːlˈðoʊ/", "Embora", "Although I was tired, I kept studying.", "Embora eu estivesse cansado, continuei estudando."),
                        VocabItem("However", "/haʊˈevər/", "No entanto / Porém", "It's challenging; however, it's worth it.", "É desafiador; porém, vale a pena.")
                    ),
                    examples = listOf(
                        ExampleSentence("Please turn it down; the music is too loud.", "Por favor abaixe isso; a música está muito alta.", "turn it down"),
                        ExampleSentence("I'm really looking forward to hearing from you.", "Estou realmente ansioso para ter notícias suas.", "looking forward to hearing"),
                        ExampleSentence("Despite the heavy traffic, we arrived on time.", "Apesar do trânsito intenso, chegamos na hora.", "Despite"),
                        ExampleSentence("Although she was nervous, she gave an amazing talk.", "Embora estivesse nervosa, ela deu uma palestra incrível.", "Although"),
                        ExampleSentence("We ran out of time, so we'll continue tomorrow.", "Ficamos sem tempo, então continuaremos amanhã.", "ran out of")
                    ),
                    culturalPronunciationTipPt = "Em phrasal verbs separáveis com pronome, o foco de entonação cai na partícula final: 'Pick it UP!', 'Turn it OFF!'. E em e-mails profissionais, 'I look forward to hearing from you' é o fechamento padrão ouro.",
                    exercises = listOf(
                        Exercise(
                            id = "b1_u3_l2_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Complete o fechamento clássico de e-mail:",
                            prompt = "I look forward to ___ you at the conference next week.",
                            options = listOf("meeting", "meet", "met", "have meet"),
                            correctAnswer = "meeting",
                            explanationPt = "Na expressão 'look forward to', 'to' é preposição, exigindo o verbo seguinte no gerúndio (-ing).",
                            grammarRuleRef = "Look forward to + verbo-ing"
                        ),
                        Exercise(
                            id = "b1_u3_l2_e2",
                            type = ExerciseType.ERROR_CORRECTION,
                            instructionPt = "Corrija a posição do pronome no phrasal verb:",
                            prompt = "Frase errada: 'That jacket is great! Put on it!'",
                            options = listOf(
                                "Put it on!",
                                "Put it in!",
                                "It put on!",
                                "A frase está correta"
                            ),
                            correctAnswer = "Put it on!",
                            explanationPt = "Com pronomes (it, them, him), phrasal verbs separáveis exigem o pronome NO MEIO ('Put it on').",
                            grammarRuleRef = "Pronome no meio do phrasal verb"
                        ),
                        Exercise(
                            id = "b1_u3_l2_e3",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'Apesar da chuva, fomos caminhar.'",
                            prompt = "Apesar da chuva, fomos caminhar.",
                            wordBankTokens = listOf("Despite", "the", "rain,", "we", "went", "for", "a", "walk.", "of", "although"),
                            correctAnswer = "Despite the rain, we went for a walk.",
                            explanationPt = "'Despite' nunca leva 'of' ('In spite of' leva 'of', 'Despite' vai direto ao substantivo).",
                            grammarRuleRef = "Despite + substantivo (sem 'of')"
                        ),
                        Exercise(
                            id = "b1_u3_l2_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça o diálogo e identifique o phrasal verb:",
                            prompt = "O que eles precisam fazer?",
                            audioText = "We ran out of printer paper, so let's figure out where to buy more.",
                            options = listOf(
                                "Acabou o papel e precisam descobrir onde comprar mais",
                                "Eles desistiram de imprimir o documento",
                                "Adiaram a compra para o mês que vem",
                                "A impressora quebrou durante a reunião"
                            ),
                            correctAnswer = "Acabou o papel e precisam descobrir onde comprar mais",
                            explanationPt = "'Ran out of' = ficou sem; 'figure out' = descobrir/resolver.",
                            grammarRuleRef = "Run out of & Figure out"
                        ),
                        Exercise(
                            id = "b1_u3_l2_e5",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Conecte cada phrasal verb ao seu sinônimo:",
                            prompt = "Phrasal Verb -> Sinônimo formal",
                            matchPairs = listOf(
                                MatchPair("Put off", "Postpone (adiar)"),
                                MatchPair("Give up", "Quit (desistir)"),
                                MatchPair("Figure out", "Solve (resolver)"),
                                MatchPair("Run out of", "Deplete (ficar sem)")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Saber tanto o phrasal verb quanto o equivalente latino ajuda muito do B1 ao C1.",
                            grammarRuleRef = "Phrasal verbs vs verbos formais"
                        ),
                        Exercise(
                            id = "b1_u3_l2_e6",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'Embora fosse difícil, ela não desistiu.'",
                            prompt = "Embora fosse difícil, ela não desistiu.",
                            wordBankTokens = listOf("Although", "it", "was", "hard,", "she", "didn't", "give", "up.", "despite"),
                            correctAnswer = "Although it was hard, she didn't give up.",
                            explanationPt = "'Although' introduz uma oração completa com sujeito e verbo ('it was hard').",
                            grammarRuleRef = "Although + sujeito + verbo"
                        ),
                        Exercise(
                            id = "b1_u3_l2_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Fale em voz alta:",
                            prompt = "I am looking forward to practicing more English.",
                            audioText = "I am looking forward to practicing more English.",
                            correctAnswer = "I am looking forward to practicing more English",
                            explanationPt = "Observe a fluidez de 'looking forward to practicing'.",
                            grammarRuleRef = "Pronúncia de expressão fixa"
                        ),
                        Exercise(
                            id = "b1_u3_l2_e8",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Complete com o conectivo de conclusão adequado:",
                            prompt = "The data was incomplete; ___, we postponed the launch.",
                            options = listOf("therefore", "although", "despite", "unless"),
                            correctAnswer = "therefore",
                            explanationPt = "'Therefore' significa 'portanto / por isso', conectando causa e consequência.",
                            grammarRuleRef = "Conectivo de consequência: Therefore"
                        )
                    )
                )
            )
        )
    )
}

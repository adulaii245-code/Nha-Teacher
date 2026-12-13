package com.example.data

import com.example.model.CefrLevel
import com.example.model.CurriculumUnit
import com.example.model.ExampleSentence
import com.example.model.Exercise
import com.example.model.ExerciseType
import com.example.model.Lesson
import com.example.model.MatchPair
import com.example.model.VocabItem

object CurriculumB2 {
    val units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "b2_u1",
            cefrLevel = CefrLevel.B2,
            order = 1,
            titlePt = "Tempos Perfeitos Avançados",
            descriptionPt = "Present Perfect Continuous, Past Perfect e linha do tempo complexa.",
            lessons = listOf(
                Lesson(
                    id = "b2_u1_l1",
                    cefrLevel = CefrLevel.B2,
                    unitId = "b2_u1",
                    unitTitle = "Tempos Perfeitos Avançados",
                    orderInUnit = 1,
                    title = "Present Perfect Continuous & Past Perfect",
                    subtitle = "Ênfase na duração contínua e o passado antes do passado",
                    xpReward = 65,
                    grammarTitle = "Present Perfect Continuous vs Past Perfect",
                    grammarExplanationPt = "1. PRESENT PERFECT CONTINUOUS (have/has been + -ing): Enfatiza a DURAÇÃO ou o esforço contínuo de uma ação que começou no passado e continua agora (ou acabou de parar deixando sinais visíveis). Ex: 'I've been coding for three hours.' / 'Your eyes are red — have you been crying?'\n2. PAST PERFECT (had + particípio): É o 'passado do passado'. Mostra qual de duas ações no passado aconteceu PRIMEIRO. Ex: 'When I arrived at the station, the train had already left.'",
                    grammarTable = listOf(
                        listOf("Tempo", "Estrutura", "Foco Principal"),
                        listOf("Present Perfect Simple", "have/has + particípio", "Resultado / Quantidade (3 emails)"),
                        listOf("Present Perfect Cont.", "have/has been + -ing", "Duração / Processo (for 2 hours)"),
                        listOf("Past Perfect", "had + particípio", "Ação anterior a outra no passado")
                    ),
                    portugueseComparisonPt = "O Past Perfect ('had done') equivale exatamente ao nosso Pretérito Mais-que-Perfeito composto ('tinha feito' / 'havia partido'). Já o Present Perfect Continuous ('I have been waiting for an hour') muitas vezes traduzimos para o português como 'Estou esperando há uma hora' — mas em inglês jamais use 'I am waiting for an hour'!",
                    vocabulary = listOf(
                        VocabItem("Exhausted", "/ɪɡˈzɔːstɪd/", "Exausto", "She's exhausted because she's been working nonstop.", "Ela está exausta porque tem trabalhado sem parar."),
                        VocabItem("Nonstop", "/ˌnɑːnˈstɑːp/", "Sem parar", "It has been raining nonstop since dawn.", "Tem chovido sem parar desde o amanhecer."),
                        VocabItem("Previously", "/ˈpriːviəsli/", "Anteriormente", "He had previously managed a bigger team.", "Ele havia gerenciado uma equipe maior anteriormente."),
                        VocabItem("Prior to", "/ˈpraɪər tuː/", "Antes de (formal)", "Prior to joining us, she had lived in Berlin.", "Antes de se juntar a nós, ela tinha morado em Berlim."),
                        VocabItem("Overwhelmed", "/ˌoʊvərˈwelmd/", "Sobrecarregado", "I've been feeling overwhelmed lately.", "Tenho me sentido sobrecarregado ultimamente.")
                    ),
                    examples = listOf(
                        ExampleSentence("How long have you been learning English?", "Há quanto tempo você está aprendendo inglês?", "have you been learning"),
                        ExampleSentence("I've written five pages, and I've been writing since 8 a.m.", "Escrevi cinco páginas e estou escrevendo desde as 8h.", "'ve written / 've been writing"),
                        ExampleSentence("By the time we got to the theater, the play had started.", "Quando chegamos ao teatro, a peça já tinha começado.", "had started"),
                        ExampleSentence("She realized she had left her passport at home.", "Ela percebeu que tinha deixado o passaporte em casa.", "had left"),
                        ExampleSentence("They'd been negotiating for months before signing.", "Eles vinham negociando há meses antes de assinar.", "'d been negotiating")
                    ),
                    culturalPronunciationTipPt = "'Had' também se contrai para ''d' após pronomes ('She'd left' = She had left). Como 'would' também vira ''d', o verbo seguinte tira a dúvida: ''d + particípio' = had; ''d + verbo base' = would!",
                    exercises = listOf(
                        Exercise(
                            id = "b2_u1_l1_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Escolha o tempo que destaca a ação anterior no passado:",
                            prompt = "When the ambulance arrived, the witnesses ___ already ___ first aid.",
                            options = listOf("had / provided", "have / provided", "were / providing", "did / provide"),
                            correctAnswer = "had / provided",
                            explanationPt = "Os primeiros socorros aconteceram ANTES da ambulância chegar -> Past Perfect ('had already provided').",
                            grammarRuleRef = "Past Perfect = passado anterior"
                        ),
                        Exercise(
                            id = "b2_u1_l1_e2",
                            type = ExerciseType.ERROR_CORRECTION,
                            instructionPt = "Corrija o erro de tempo verbal na duração contínua:",
                            prompt = "Frase errada: 'I am working on this bug since 9 a.m.!'",
                            options = listOf(
                                "I have been working on this bug since 9 a.m.!",
                                "I was working on this bug since 9 a.m.!",
                                "I work on this bug since 9 a.m.!",
                                "I had working on this bug since 9 a.m.!"
                            ),
                            correctAnswer = "I have been working on this bug since 9 a.m.!",
                            explanationPt = "Duração contínua desde o passado até o agora exige Present Perfect Continuous ('have been working').",
                            grammarRuleRef = "Present Perfect Continuous + since/for"
                        ),
                        Exercise(
                            id = "b2_u1_l1_e3",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'Há quanto tempo você está esperando?'",
                            prompt = "Há quanto tempo você está esperando?",
                            wordBankTokens = listOf("How", "long", "have", "you", "been", "waiting?", "are", "had"),
                            correctAnswer = "How long have you been waiting?",
                            explanationPt = "'How long have you been + -ing?' é a estrutura padrão para perguntar há quanto tempo alguém faz algo.",
                            grammarRuleRef = "How long have you been...?"
                        ),
                        Exercise(
                            id = "b2_u1_l1_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça e identifique a ordem cronológica:",
                            prompt = "O que aconteceu primeiro?",
                            audioText = "She didn't want lunch because she had eaten a huge breakfast.",
                            options = listOf(
                                "Primeiro ela tomou um café da manhã reforçado",
                                "Primeiro ela recusou o almoço e depois tomou café",
                                "Ela não tomou café da manhã",
                                "Ela almoçou antes de sair"
                            ),
                            correctAnswer = "Primeiro ela tomou um café da manhã reforçado",
                            explanationPt = "'Had eaten' marca o evento que ocorreu antes da recusa do almoço.",
                            grammarRuleRef = "Cronologia com Past Perfect"
                        ),
                        Exercise(
                            id = "b2_u1_l1_e5",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Diferencie resultado vs duração:",
                            prompt = "Conecte cada frase ao seu foco",
                            matchPairs = listOf(
                                MatchPair("I've read 3 chapters.", "Resultado concluído"),
                                MatchPair("I've been reading all day.", "Duração contínua"),
                                MatchPair("The meeting had ended.", "Passado antes de outro"),
                                MatchPair("Prior to that,", "Antes disso (formal)")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Quantidade -> Simple; Duração -> Continuous; Anterioridade passada -> Past Perfect.",
                            grammarRuleRef = "Contraste dos tempos perfeitos"
                        ),
                        Exercise(
                            id = "b2_u1_l1_e6",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'Quando cheguei, o filme já tinha começado.'",
                            prompt = "Quando cheguei, o filme já tinha começado.",
                            wordBankTokens = listOf("When", "I", "arrived,", "the", "movie", "had", "already", "started.", "has"),
                            correctAnswer = "When I arrived, the movie had already started.",
                            explanationPt = "A partida do filme precedeu minha chegada no passado -> 'had already started'.",
                            grammarRuleRef = "When + Simple Past, Past Perfect"
                        ),
                        Exercise(
                            id = "b2_u1_l1_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Fale com entonação natural:",
                            prompt = "I have been practicing English nonstop this week.",
                            audioText = "I have been practicing English nonstop this week.",
                            correctAnswer = "I have been practicing English nonstop this week",
                            explanationPt = "Mantenha o ritmo fluido em 'have been practicing'.",
                            grammarRuleRef = "Fluência no Present Perfect Continuous"
                        ),
                        Exercise(
                            id = "b2_u1_l1_e8",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "O que significa ''d' na frase 'She'd never seen snow before'?",
                            prompt = "Identifique a contração:",
                            options = listOf("She had", "She would", "She did", "She could"),
                            correctAnswer = "She had",
                            explanationPt = "Como 'seen' é particípio passado, ''d' só pode ser 'had' (Past Perfect).",
                            grammarRuleRef = "Desambiguando 'd (had vs would)"
                        )
                    )
                ),
                Lesson(
                    id = "b2_u1_l2",
                    cefrLevel = CefrLevel.B2,
                    unitId = "b2_u1",
                    unitTitle = "Tempos Perfeitos Avançados",
                    orderInUnit = 2,
                    title = "Third & Mixed Conditionals",
                    subtitle = "Arrependimentos passados e consequências no presente",
                    xpReward = 65,
                    grammarTitle = "Third Conditional & Mixed Conditionals",
                    grammarExplanationPt = "• THIRD CONDITIONAL (Passado impossível / arrependimento):\n  If + Past Perfect (had + particípio), ... would have + particípio.\n  Ex: 'If I had studied harder, I would have passed.' (Não estudei e não passei.)\n• MIXED CONDITIONAL (Causa no passado -> Efeito HOJE):\n  If + Past Perfect, ... would + verbo base (+ now).\n  Ex: 'If I had accepted that job in 2020, I would be living in London now.' (Decisão passada alterando o presente!)",
                    grammarTable = listOf(
                        listOf("Condicional", "If-clause", "Main clause", "Linha temporal"),
                        listOf("3rd Conditional", "If + had + particípio", "would have + particípio", "Tudo no passado"),
                        listOf("Mixed (Passado -> Presente)", "If + had + particípio", "would + verbo base (now)", "Passado afetando o hoje"),
                        listOf("Mixed (Presente -> Passado)", "If + Simple Past", "would have + particípio", "Traço permanente afetou passado")
                    ),
                    portugueseComparisonPt = "Em português usamos o 'se tivesse feito, teria acontecido'. O erro mais comum é colocar 'would have' depois do 'if' ('If I would have known' é erro gramatical no inglês padrão!). A forma correta é sempre 'If I HAD known, I would have told you'.",
                    vocabulary = listOf(
                        VocabItem("Regret", "/rɪˈɡret/", "Arrepender-se / Arrependimento", "I don't regret the choices I made.", "Não me arrependo das escolhas que fiz."),
                        VocabItem("Oversleep", "/ˌoʊvərˈsliːp/", "Dormir demais / Perder a hora", "If I hadn't overslept, I wouldn't have missed the flight.", "Se eu não tivesse dormido demais, não teria perdido o voo."),
                        VocabItem("Outcome", "/ˈaʊtkʌm/", "Desfecho / Resultado", "The outcome would have been different.", "O desfecho teria sido diferente."),
                        VocabItem("Hindsight", "/ˈhaɪndsaɪt/", "Visão retrospectiva", "In hindsight, we should have acted sooner.", "Olhando para trás, deveríamos ter agido antes."),
                        VocabItem("Avoidable", "/əˈvɔɪdəbl/", "Evitável", "The mistake was completely avoidable.", "O erro era completamente evitável.")
                    ),
                    examples = listOf(
                        ExampleSentence("If we had left earlier, we wouldn't have gotten stuck in traffic.", "Se tivéssemos saído mais cedo, não teríamos ficado presos no trânsito.", "had left / wouldn't have gotten"),
                        ExampleSentence("If she had taken that course, she would be fluent today.", "Se ela tivesse feito aquele curso, seria fluente hoje.", "had taken / would be"),
                        ExampleSentence("He wouldn't have made that mistake if he had read the instructions.", "Ele não teria cometido aquele erro se tivesse lido as instruções.", "wouldn't have made / had read"),
                        ExampleSentence("If I weren't afraid of heights, I would have gone skydiving.", "Se eu não tivesse medo de altura, teria saltado de paraquedas.", "weren't / would have gone"),
                        ExampleSentence("What would you have done in my shoes?", "O que você teria feito no meu lugar?", "would you have done")
                    ),
                    culturalPronunciationTipPt = "Na fala natural rápida, 'would have' vira 'would've' (/ˈwʊdəv/), 'could have' vira 'could've' (/ˈkʊdəv/) e 'should have' vira 'should've' (/ˈʃʊdəv/). Atenção: muitos nativos até erram escrevendo 'would of' por causa do som — nunca escreva 'of', é sempre 'have' ou ''ve'!",
                    exercises = listOf(
                        Exercise(
                            id = "b2_u1_l2_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Complete a Third Conditional corretamente:",
                            prompt = "If they ___ the map, they ___ lost in the mountains.",
                            options = listOf(
                                "had checked / wouldn't have gotten",
                                "checked / wouldn't get",
                                "would have checked / hadn't gotten",
                                "had checked / wouldn't get"
                            ),
                            correctAnswer = "had checked / wouldn't have gotten",
                            explanationPt = "Situação 100% no passado hipotético: 'had checked' + 'wouldn't have gotten'.",
                            grammarRuleRef = "3rd Conditional completa"
                        ),
                        Exercise(
                            id = "b2_u1_l2_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Identifique a Mixed Conditional (ação passada -> resultado AGORA):",
                            prompt = "If I had invested in that company ten years ago, I ___ rich today.",
                            options = listOf("would be", "would have been", "will be", "am"),
                            correctAnswer = "would be",
                            explanationPt = "A condição está no passado ('had invested'), mas o resultado é AGORA ('today'), pedindo 'would be'.",
                            grammarRuleRef = "Mixed Conditional: Passado -> Presente"
                        ),
                        Exercise(
                            id = "b2_u1_l2_e3",
                            type = ExerciseType.ERROR_CORRECTION,
                            instructionPt = "Corrija o erro na cláusula 'if':",
                            prompt = "Frase errada: 'If I would have known about the traffic, I would have taken the train.'",
                            options = listOf(
                                "If I had known about the traffic, I would have taken the train.",
                                "If I knew about the traffic, I would have taken the train.",
                                "If I have known about the traffic, I would take the train.",
                                "A frase está correta"
                            ),
                            correctAnswer = "If I had known about the traffic, I would have taken the train.",
                            explanationPt = "Nunca use 'would have' na parte com 'if'; use o Past Perfect ('had known').",
                            grammarRuleRef = "Sem 'would have' após 'if'"
                        ),
                        Exercise(
                            id = "b2_u1_l2_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça e interprete o arrependimento:",
                            prompt = "O que o falante lamenta?",
                            audioText = "If I hadn't overslept, I wouldn't have missed the opening keynote.",
                            options = listOf(
                                "Ele perdeu a palestra de abertura porque dormiu demais",
                                "Ele chegou cedo e assistiu à palestra inteira",
                                "A palestra foi cancelada de última hora",
                                "Ele não queria ir à conferência"
                            ),
                            correctAnswer = "Ele perdeu a palestra de abertura porque dormiu demais",
                            explanationPt = "'Hadn't overslept' + 'wouldn't have missed' expressa arrependimento por dormir além da hora.",
                            grammarRuleRef = "3rd Conditional negativa"
                        ),
                        Exercise(
                            id = "b2_u1_l2_e5",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Conecte cada construção ao seu tempo:",
                            prompt = "Condicionais B2",
                            matchPairs = listOf(
                                MatchPair("If + had + V3 -> would have + V3", "Passado -> Passado"),
                                MatchPair("If + had + V3 -> would + V1 (now)", "Passado -> Presente"),
                                MatchPair("In hindsight", "Olhando em retrospecto"),
                                MatchPair("In your shoes", "No seu lugar")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Dominar Mixed Conditionals permite expressar nuances sofisticadas de causa e efeito.",
                            grammarRuleRef = "Estrutura 3rd vs Mixed"
                        ),
                        Exercise(
                            id = "b2_u1_l2_e6",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'O que você teria feito no meu lugar?'",
                            prompt = "O que você teria feito no meu lugar?",
                            wordBankTokens = listOf("What", "would", "you", "have", "done", "in", "my", "place?", "did"),
                            correctAnswer = "What would you have done in my place?",
                            explanationPt = "'Would you have + particípio (done)' forma perguntas na 3rd Conditional.",
                            grammarRuleRef = "Interrogativa 3rd Conditional"
                        ),
                        Exercise(
                            id = "b2_u1_l2_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Fale com a redução natural 'would've':",
                            prompt = "If I had known earlier, I would have helped you.",
                            audioText = "If I had known earlier, I would have helped you.",
                            correctAnswer = "If I had known earlier I would have helped you",
                            explanationPt = "Na fala fluida, 'would have' se liga suavemente como 'would've'.",
                            grammarRuleRef = "Pronúncia de would have"
                        ),
                        Exercise(
                            id = "b2_u1_l2_e8",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'Se ela tivesse treinado mais, seria campeã hoje.'",
                            prompt = "Se ela tivesse treinado mais, seria campeã hoje.",
                            wordBankTokens = listOf("If", "she", "had", "trained", "more,", "she", "would", "be", "champion", "today."),
                            correctAnswer = "If she had trained more, she would be champion today.",
                            explanationPt = "Mixed Conditional ligando esforço passado ('had trained') ao status atual ('would be ... today').",
                            grammarRuleRef = "Mixed Conditional aplicada"
                        )
                    )
                )
            )
        ),
        CurriculumUnit(
            id = "b2_u2",
            cefrLevel = CefrLevel.B2,
            order = 2,
            titlePt = "Discurso Indireto & Modais Perfeitos",
            descriptionPt = "Reported Speech, dedução no passado (must have, should have) e passiva avançada.",
            lessons = listOf(
                Lesson(
                    id = "b2_u2_l1",
                    cefrLevel = CefrLevel.B2,
                    unitId = "b2_u2",
                    unitTitle = "Discurso Indireto & Modais Perfeitos",
                    orderInUnit = 1,
                    title = "Reported Speech & Modais Perfeitos",
                    subtitle = "Relatar falas e fazer deduções/críticas sobre o passado",
                    xpReward = 65,
                    grammarTitle = "Reported Speech (Backshift) & Modais Perfeitos",
                    grammarExplanationPt = "1. REPORTED SPEECH: Ao relatar o que alguém disse no passado ('He said that...'), os verbos recuam um tempo (backshift):\n   • Simple Present -> Simple Past ('I am busy' -> He said he was busy.)\n   • Present Perfect / Simple Past -> Past Perfect ('I finished' -> She said she had finished.)\n   • Will -> Would | Can -> Could.\n   • Perguntas indiretas perdem a inversão: 'Where do you live?' -> 'He asked me where I lived.' (sem 'did'!).\n2. MODAIS PERFEITOS (Modal + have + particípio):\n   • SHOULD HAVE + V3: Arrependimento/crítica ('Deveria ter feito, mas não fez').\n   • MUST HAVE + V3: Dedução lógica quase certa sobre o passado ('Deve ter acontecido').\n   • COULD HAVE + V3: Possibilidade passada não aproveitada ('Poderia ter feito').",
                    grammarTable = listOf(
                        listOf("Modal Perfeito", "Significado", "Exemplo"),
                        listOf("should have + V3", "Crítica / Arrependimento", "You should have backed up the file."),
                        listOf("must have + V3", "Dedução forte sobre o passado", "The lights are off; they must have left."),
                        listOf("might / could have + V3", "Possibilidade incerta no passado", "She might have missed the train."),
                        listOf("can't have + V3", "Impossibilidade lógica passada", "He can't have forgotten — I reminded him!")
                    ),
                    portugueseComparisonPt = "Dois cuidados fundamentais:\n1. Diferença entre SAY e TELL: 'Say' não pede pessoa direta ('He said that...' ou 'He said TO me'), enquanto 'Tell' EXIGE a pessoa logo em seguida ('He told ME that...'). Nunca diga 'He told that...' ou 'He said me...'!\n2. Nunca use 'mustn't have' para dedução negativa no passado — o contrário de 'must have' (deve ter) em deduções é 'CAN'T HAVE' (não pode ter sido)!",
                    vocabulary = listOf(
                        VocabItem("Claim", "/kleɪm/", "Afirmar / Alegar", "The witness claimed she had seen nothing.", "A testemunha alegou não ter visto nada."),
                        VocabItem("Deny", "/dɪˈnaɪ/", "Negar", "He denied leaking the report.", "Ele negou ter vazado o relatório."),
                        VocabItem("Back up", "/bæk ʌp/", "Fazer cópia de segurança", "We should have backed up the database.", "Deveríamos ter feito backup do banco de dados."),
                        VocabItem("Inquire", "/ɪnˈkwaɪər/", "Perguntar / Indagar", "She inquired whether the flight was on time.", "Ela perguntou se o voo estava no horário."),
                        VocabItem("Overlook", "/ˌoʊvərˈlʊk/", "Deixar passar / Ignorar", "I must have overlooked that detail.", "Devo ter deixado passar esse detalhe.")
                    ),
                    examples = listOf(
                        ExampleSentence("She told me she would send the contract by Friday.", "Ela me disse que enviaria o contrato até sexta.", "told me / would"),
                        ExampleSentence("He asked me where I had learned English.", "Ele me perguntou onde eu tinha aprendido inglês.", "where I had learned"),
                        ExampleSentence("The streets are wet — it must have rained last night.", "As ruas estão molhadas — deve ter chovido ontem à noite.", "must have rained"),
                        ExampleSentence("You shouldn't have spoken to him like that.", "Você não deveria ter falado com ele daquele jeito.", "shouldn't have spoken"),
                        ExampleSentence("They can't have finished the whole project in one hour!", "Eles não podem ter terminado o projeto inteiro em uma hora!", "can't have finished")
                    ),
                    culturalPronunciationTipPt = "Em perguntas relatadas de Sim/Não, usamos 'if' ou 'whether': 'She asked if I was ready'. E lembre-se: na ordem afirmativa da pergunta indireta, NUNCA use 'do/does/did' ('He asked what time the train left', nunca 'what time did the train leave').",
                    exercises = listOf(
                        Exercise(
                            id = "b2_u2_l1_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Transforme para Reported Speech: 'I am working from home today.'",
                            prompt = "Mark ___ he was working from home that day.",
                            options = listOf("told me", "said me", "told that", "spoke me"),
                            correctAnswer = "told me",
                            explanationPt = "'Tell' pede objeto indireto direto ('told me'); 'say' exigiria 'said that' ou 'said to me'.",
                            grammarRuleRef = "Say vs Tell"
                        ),
                        Exercise(
                            id = "b2_u2_l1_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Escolha o modal perfeito para dedução lógica:",
                            prompt = "No one is answering the phone at the office. Everyone ___ already gone home.",
                            options = listOf("must have", "should have", "mustn't have", "had to"),
                            correctAnswer = "must have",
                            explanationPt = "Evidência presente (ninguém atende) -> dedução lógica forte sobre o passado: 'must have gone'.",
                            grammarRuleRef = "Must have + particípio (dedução)"
                        ),
                        Exercise(
                            id = "b2_u2_l1_e3",
                            type = ExerciseType.ERROR_CORRECTION,
                            instructionPt = "Corrija a pergunta indireta:",
                            prompt = "Frase errada: 'She asked me where did I buy my jacket.'",
                            options = listOf(
                                "She asked me where I had bought my jacket.",
                                "She asked me where did I bought my jacket.",
                                "She asked me where was I buy my jacket.",
                                "A frase está correta"
                            ),
                            correctAnswer = "She asked me where I had bought my jacket.",
                            explanationPt = "Perguntas indiretas seguem ordem de frase afirmativa (sujeito antes do verbo) e não usam o auxiliar 'did'.",
                            grammarRuleRef = "Ordem direta em Reported Questions"
                        ),
                        Exercise(
                            id = "b2_u2_l1_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça a crítica sobre uma decisão passada:",
                            prompt = "Qual é a mensagem principal?",
                            audioText = "We should have tested the app thoroughly before releasing it.",
                            options = listOf(
                                "Deveríamos ter testado melhor o app antes de lançá-lo",
                                "Testamos o app perfeitamente antes do lançamento",
                                "Temos que testar o app na semana que vem",
                                "Não pudemos lançar o app porque falhou nos testes"
                            ),
                            correctAnswer = "Deveríamos ter testado melhor o app antes de lançá-lo",
                            explanationPt = "'Should have tested' indica algo que não foi feito e gerou arrependimento.",
                            grammarRuleRef = "Should have + particípio"
                        ),
                        Exercise(
                            id = "b2_u2_l1_e5",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Associe cada modal perfeito à sua intenção:",
                            prompt = "Modais perfeitos",
                            matchPairs = listOf(
                                MatchPair("Must have", "Certeza lógica passada"),
                                MatchPair("Can't have", "Impossibilidade passada"),
                                MatchPair("Should have", "Arrependimento / Crítica"),
                                MatchPair("Might have", "Hipótese incerta")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Modais perfeitos são marcas registradas de fluência B2.",
                            grammarRuleRef = "Semântica dos modais perfeitos"
                        ),
                        Exercise(
                            id = "b2_u2_l1_e6",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'Ela não pode ter esquecido a reunião!'",
                            prompt = "Ela não pode ter esquecido a reunião!",
                            wordBankTokens = listOf("She", "can't", "have", "forgotten", "the", "meeting!", "mustn't", "forget"),
                            correctAnswer = "She can't have forgotten the meeting!",
                            explanationPt = "O oposto lógico de 'must have' em deduções é 'can't have', nunca 'mustn't have'.",
                            grammarRuleRef = "Dedução negativa: can't have"
                        ),
                        Exercise(
                            id = "b2_u2_l1_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Pratique em voz alta:",
                            prompt = "He told me he had already finished the report.",
                            audioText = "He told me he had already finished the report.",
                            correctAnswer = "He told me he had already finished the report",
                            explanationPt = "Observe o backshift natural de 'finished' para 'had finished'.",
                            grammarRuleRef = "Backshift no Reported Speech"
                        ),
                        Exercise(
                            id = "b2_u2_l1_e8",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'Eles negaram ter recebido o arquivo.'",
                            prompt = "Eles negaram ter recebido o arquivo.",
                            wordBankTokens = listOf("They", "denied", "receiving", "the", "file.", "to", "receive"),
                            correctAnswer = "They denied receiving the file.",
                            explanationPt = "O verbo 'deny' é seguido por gerúndio (-ing), não infinitivo com 'to'.",
                            grammarRuleRef = "Reporting verbs + -ing (deny)"
                        )
                    )
                ),
                Lesson(
                    id = "b2_u2_l2",
                    cefrLevel = CefrLevel.B2,
                    unitId = "b2_u2",
                    unitTitle = "Discurso Indireto & Modais Perfeitos",
                    orderInUnit = 2,
                    title = "Voz Passiva Avançada & Causative",
                    subtitle = "Passiva contínua, modal e estrutura 'have something done'",
                    xpReward = 65,
                    grammarTitle = "Passiva Avançada e Causative (Have/Get something done)",
                    grammarExplanationPt = "1. PASSIVA CONTÍNUA & MODAL: Podemos combinar tempos contínuos e modais na passiva:\n   • 'The bridge is being repaired.' (Está sendo consertada agora.)\n   • 'The issue must be solved immediately.' (Deve ser resolvido.)\n   • 'It is believed that...' / 'He is said to be...' (Passiva impessoal jornalística).\n2. CAUSATIVE (HAVE / GET + objeto + particípio): Quando você CONTRATA ou pede para alguém fazer um serviço para você (cabelo, carro, reforma). Ex: 'I had my hair cut.' (Cortei o cabelo [no salão]), diferente de 'I cut my hair' (eu mesmo cortei).",
                    grammarTable = listOf(
                        listOf("Estrutura", "Fórmula", "Exemplo"),
                        listOf("Passiva Contínua", "is/was + being + V3", "The app is being updated."),
                        listOf("Passiva com Modal", "modal + be + V3", "This policy should be reviewed."),
                        listOf("Causative", "have/get + objeto + V3", "I got my car repaired yesterday."),
                        listOf("Passiva Impessoal", "It is said that / He is said to", "It is said that prices will drop.")
                    ),
                    portugueseComparisonPt = "Em português dizemos 'Eu cortei meu cabelo' ou 'Eu consertei meu carro' mesmo quando um profissional fez por nós. Em inglês, se você disser 'I cut my hair', vão achar que você pegou a tesoura sozinho! Use 'I had my hair cut' ou 'I got my car fixed'.",
                    vocabulary = listOf(
                        VocabItem("Renovate", "/ˈrenəveɪt/", "Reformar", "They are having their office renovated.", "Eles estão reformando o escritório (com equipe contratada)."),
                        VocabItem("Compromise", "/ˈkɑːmprəmaɪz/", "Chegar a um acordo / Comprometer", "Security must not be compromised.", "A segurança não deve ser comprometida."),
                        VocabItem("Allegedly", "/əˈledʒɪdli/", "Supostamente", "The data was allegedly leaked.", "Os dados foram supostamente vazados."),
                        VocabItem("Conduct", "/kənˈdʌkt/", "Conduzir / Realizar", "An audit is being conducted right now.", "Uma auditoria está sendo conduzida agora."),
                        VocabItem("Inspect", "/ɪnˈspekt/", "Inspecionar", "We need to get the building inspected.", "Precisamos mandar inspecionar o prédio.")
                    ),
                    examples = listOf(
                        ExampleSentence("A new feature is being tested by the QA team.", "Um novo recurso está sendo testado pela equipe de QA.", "is being tested"),
                        ExampleSentence("I need to have my laptop repaired before Monday.", "Preciso mandar consertar meu notebook antes de segunda.", "have my laptop repaired"),
                        ExampleSentence("Sensitive data should never be shared via plain email.", "Dados sensíveis nunca devem ser compartilhados por e-mail comum.", "should never be shared"),
                        ExampleSentence("She got her visa approved in just two weeks.", "Ela teve seu visto aprovado em apenas duas semanas.", "got her visa approved"),
                        ExampleSentence("It is widely believed that remote work is here to stay.", "Acredita-se amplamente que o trabalho remoto veio para ficar.", "It is widely believed")
                    ),
                    culturalPronunciationTipPt = "No inglês falado cotidiano, 'get something done' é ainda mais comum que 'have something done': 'I need to get my car washed', 'Go get your eyes checked'.",
                    exercises = listOf(
                        Exercise(
                            id = "b2_u2_l2_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Indique que o serviço foi feito por um profissional:",
                            prompt = "My suit was dirty, so I ___ at the dry cleaner's.",
                            options = listOf("had it cleaned", "cleaned it myself", "had cleaned it", "was cleaning it"),
                            correctAnswer = "had it cleaned",
                            explanationPt = "A ordem correta do Causative é 'have + objeto (it) + particípio (cleaned)'.",
                            grammarRuleRef = "Causative: have + objeto + V3"
                        ),
                        Exercise(
                            id = "b2_u2_l2_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Complete a voz passiva contínua:",
                            prompt = "You can't enter the lab right now; the equipment ___.",
                            options = listOf("is being calibrated", "is calibrating", "is been calibrated", "be calibrated"),
                            correctAnswer = "is being calibrated",
                            explanationPt = "Passiva em andamento no presente exige 'is/are + being + particípio'.",
                            grammarRuleRef = "Present Continuous Passive"
                        ),
                        Exercise(
                            id = "b2_u2_l2_e3",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'Este documento precisa ser assinado hoje.'",
                            prompt = "Este documento precisa ser assinado hoje.",
                            wordBankTokens = listOf("This", "document", "must", "be", "signed", "today.", "been", "signing"),
                            correctAnswer = "This document must be signed today.",
                            explanationPt = "Passiva com modal segue 'modal + be + particípio'.",
                            grammarRuleRef = "Modal + be + particípio"
                        ),
                        Exercise(
                            id = "b2_u2_l2_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça a frase e entenda o sentido do Causative:",
                            prompt = "Quem está fazendo a reforma?",
                            audioText = "We are having our kitchen renovated this month.",
                            options = listOf(
                                "Profissionais contratados por eles estão reformando a cozinha",
                                "Eles mesmos estão pintando tudo sozinhos",
                                "A reforma já terminou no mês passado",
                                "Eles compraram uma cozinha pronta"
                            ),
                            correctAnswer = "Profissionais contratados por eles estão reformando a cozinha",
                            explanationPt = "'Having our kitchen renovated' indica serviço terceirizado em andamento.",
                            grammarRuleRef = "Causative contínuo"
                        ),
                        Exercise(
                            id = "b2_u2_l2_e5",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Associe cada estrutura à sua tradução:",
                            prompt = "Passiva e Causative",
                            matchPairs = listOf(
                                MatchPair("is being built", "está sendo construído"),
                                MatchPair("must be verified", "deve ser verificado"),
                                MatchPair("had my car fixed", "mandei consertar meu carro"),
                                MatchPair("It is said that", "Diz-se que")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Essas 4 estruturas aparecem constantemente em notícias e textos corporativos.",
                            grammarRuleRef = "Estruturas B2"
                        ),
                        Exercise(
                            id = "b2_u2_l2_e6",
                            type = ExerciseType.ERROR_CORRECTION,
                            instructionPt = "Corrija a ordem das palavras no Causative:",
                            prompt = "Frase errada: 'I got repaired my watch yesterday.'",
                            options = listOf(
                                "I got my watch repaired yesterday.",
                                "I got my watch repair yesterday.",
                                "I had repair my watch yesterday.",
                                "A frase está correta"
                            ),
                            correctAnswer = "I got my watch repaired yesterday.",
                            explanationPt = "O objeto ('my watch') sempre fica ENTRE 'got/had' e o particípio ('repaired').",
                            grammarRuleRef = "Ordem no Causative"
                        ),
                        Exercise(
                            id = "b2_u2_l2_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Pronuncie com clareza:",
                            prompt = "An independent audit is being conducted right now.",
                            audioText = "An independent audit is being conducted right now.",
                            correctAnswer = "An independent audit is being conducted right now",
                            explanationPt = "Boa fluência ao ligar 'is being conducted'.",
                            grammarRuleRef = "Passiva contínua em negócios"
                        ),
                        Exercise(
                            id = "b2_u2_l2_e8",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'Acredita-se amplamente que o sono melhora a memória.'",
                            prompt = "Acredita-se amplamente que o sono melhora a memória.",
                            wordBankTokens = listOf("It", "is", "widely", "believed", "that", "sleep", "improves", "memory."),
                            correctAnswer = "It is widely believed that sleep improves memory.",
                            explanationPt = "Passiva impessoal acadêmica/jornalística perfeita para redações B2+.",
                            grammarRuleRef = "Impersonal Passive"
                        )
                    )
                )
            )
        ),
        CurriculumUnit(
            id = "b2_u3",
            cefrLevel = CefrLevel.B2,
            order = 3,
            titlePt = "Inglês Corporativo & Idioms",
            descriptionPt = "Expressões idiomáticas naturais, reuniões, negociações e apresentações.",
            lessons = listOf(
                Lesson(
                    id = "b2_u3_l1",
                    cefrLevel = CefrLevel.B2,
                    unitId = "b2_u3",
                    unitTitle = "Inglês Corporativo & Idioms",
                    orderInUnit = 1,
                    title = "Idioms & Expressões Corporativas",
                    subtitle = "Break the ice, on the same page, call it a day",
                    xpReward = 70,
                    grammarTitle = "Expressões Idiomáticas & Linguagem de Negócios",
                    grammarExplanationPt = "No nível B2, você deixa de traduzir palavra por palavra e passa a dominar blocos idiomáticos (chunks) usados diariamente em empresas globais e conversas informais:\n• 'Get on the same page': alinhar expectativas entre a equipe.\n• 'Break the ice': quebrar o gelo no início de uma conversa.\n• 'Cut corners': fazer algo às pressas cortando qualidade/custos.\n• 'Touch base': fazer um contato rápido de acompanhamento.\n• 'Call it a day': encerrar o trabalho do dia.\n• 'Think outside the box': pensar de forma criativa.",
                    grammarTable = listOf(
                        listOf("Idiom", "Significado Real", "Contexto"),
                        listOf("on the same page", "alinhados / de acordo", "Let's make sure we're on the same page."),
                        listOf("touch base", "fazer contato rápido", "I'll touch base with you on Friday."),
                        listOf("cut corners", "economizar cortando qualidade", "We can't cut corners on safety."),
                        listOf("up in the air", "indefinido / em aberto", "The travel dates are still up in the air.")
                    ),
                    portugueseComparisonPt = "Cuidado com 'pretend' e 'push'! Em português 'pretender' é 'intend' ('I intend to travel'); já 'PRETEND' em inglês significa 'FINGIR' ('He pretended to agree'). E 'PUSH' na porta significa 'EMPURRAR', não 'puxar' ('puxar' é PULL!).",
                    vocabulary = listOf(
                        VocabItem("Stakeholder", "/ˈsteɪkhoʊldər/", "Parte interessada", "All stakeholders must approve the roadmap.", "Todas as partes interessadas devem aprovar o plano."),
                        VocabItem("Consensus", "/kənˈsensəs/", "Consenso", "We finally reached a consensus.", "Finalmente chegamos a um consenso."),
                        VocabItem("Leverage", "/ˈlevərɪdʒ/", "Alavancar / Aproveitar estrategicamente", "Let's leverage our existing data.", "Vamos aproveitar estrategicamente nossos dados atuais."),
                        VocabItem("Feasible", "/ˈfiːzəbl/", "Viável / Factível", "Is that timeline feasible?", "Esse cronograma é viável?"),
                        VocabItem("Takeaway", "/ˈteɪkəweɪ/", "Aprendizado / Ponto-chave", "What was your main takeaway from the talk?", "Qual foi seu principal aprendizado da palestra?")
                    ),
                    examples = listOf(
                        ExampleSentence("Before we dive in, let's make sure everyone is on the same page.", "Antes de mergulharmos no assunto, vamos garantir que todos estejam alinhados.", "on the same page"),
                        ExampleSentence("We've been debugging for six hours — let's call it a day.", "Estamos depurando há seis horas — vamos encerrar por hoje.", "call it a day"),
                        ExampleSentence("Don't cut corners when writing security tests.", "Não pule etapas ao escrever testes de segurança.", "cut corners"),
                        ExampleSentence("Our launch date is still up in the air due to compliance.", "Nossa data de lançamento ainda está indefinida devido à conformidade.", "up in the air"),
                        ExampleSentence("Let's touch base next week once you review the proposal.", "Vamos conversar rapidamente na semana que vem assim que você revisar a proposta.", "touch base")
                    ),
                    culturalPronunciationTipPt = "Em reuniões em inglês, nativos suavizam discordâncias diretas ('You are wrong' soa agressivo!). Prefira 'I see your point, however...', 'Have we considered...?' ou 'I'm not sure that's feasible right now.'",
                    exercises = listOf(
                        Exercise(
                            id = "b2_u3_l1_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "O que significa 'Let's call it a day' no final de uma reunião longa?",
                            prompt = "Escolha o sentido correto:",
                            options = listOf(
                                "Vamos encerrar o trabalho por hoje",
                                "Vamos ligar para o cliente amanhã",
                                "Vamos marcar uma reunião o dia inteiro",
                                "Vamos começar tudo do zero"
                            ),
                            correctAnswer = "Vamos encerrar o trabalho por hoje",
                            explanationPt = "'Call it a day' significa parar de trabalhar após cumprir o suficiente no dia.",
                            grammarRuleRef = "Idiom: Call it a day"
                        ),
                        Exercise(
                            id = "b2_u3_l1_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Qual falso cognato significa 'fingir'?",
                            prompt = "She wasn't really surprised; she just ___ to be.",
                            options = listOf("pretended", "intended", "pushed", "attended"),
                            correctAnswer = "pretended",
                            explanationPt = "'Pretend' = fingir. Para 'pretender/ter intenção', use 'intend' ou 'plan'.",
                            grammarRuleRef = "Falso cognato: Pretend vs Intend"
                        ),
                        Exercise(
                            id = "b2_u3_l1_e3",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'Precisamos garantir que estamos alinhados.'",
                            prompt = "Precisamos garantir que estamos alinhados.",
                            wordBankTokens = listOf("We", "need", "to", "make", "sure", "we're", "on", "the", "same", "page."),
                            correctAnswer = "We need to make sure we're on the same page.",
                            explanationPt = "'On the same page' é a forma mais idiomática de dizer 'alinhados' no trabalho.",
                            grammarRuleRef = "Idiom: On the same page"
                        ),
                        Exercise(
                            id = "b2_u3_l1_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça a frase do gerente:",
                            prompt = "Qual é o status do orçamento?",
                            audioText = "The Q3 budget is still up in the air until the board meets.",
                            options = listOf(
                                "Ainda está indefinido até o conselho se reunir",
                                "Já foi aprovado pelo conselho",
                                "Foi cortado pela metade hoje",
                                "Está superando todas as expectativas"
                            ),
                            correctAnswer = "Ainda está indefinido até o conselho se reunir",
                            explanationPt = "'Up in the air' = pendente de decisão, em aberto.",
                            grammarRuleRef = "Idiom: Up in the air"
                        ),
                        Exercise(
                            id = "b2_u3_l1_e5",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Relacione cada expressão corporativa ao sentido:",
                            prompt = "Business English",
                            matchPairs = listOf(
                                MatchPair("Touch base", "Fazer contato rápido"),
                                MatchPair("Cut corners", "Fazer às pressas sem qualidade"),
                                MatchPair("Feasible", "Viável"),
                                MatchPair("Takeaway", "Principal aprendizado")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Vocabulário direto de reuniões internacionais e apresentações.",
                            grammarRuleRef = "Expressões corporativas B2"
                        ),
                        Exercise(
                            id = "b2_u3_l1_e6",
                            type = ExerciseType.ERROR_CORRECTION,
                            instructionPt = "Suavize a discordância para soar profissional em inglês:",
                            prompt = "Muito direto/rude: 'Your idea is bad and impossible.' -> Melhor:",
                            options = listOf(
                                "I see your point, though I'm not sure that's feasible.",
                                "No, you are wrong completely.",
                                "I pretend your idea works.",
                                "Let's cut corners on your idea."
                            ),
                            correctAnswer = "I see your point, though I'm not sure that's feasible.",
                            explanationPt = "Em inglês profissional, validar o ponto do colega antes de discordar ('I see your point, though...') é essencial.",
                            grammarRuleRef = "Diplomacia em reuniões"
                        ),
                        Exercise(
                            id = "b2_u3_l1_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Pratique em voz alta:",
                            prompt = "I will touch base with you early next week.",
                            audioText = "I will touch base with you early next week.",
                            correctAnswer = "I will touch base with you early next week",
                            explanationPt = "Excelente expressão para follow-ups de trabalho!",
                            grammarRuleRef = "Pronúncia de idiom"
                        ),
                        Exercise(
                            id = "b2_u3_l1_e8",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'Não podemos abrir mão da qualidade.'",
                            prompt = "Não podemos pular etapas na qualidade.",
                            wordBankTokens = listOf("We", "cannot", "cut", "corners", "on", "quality.", "in", "touch"),
                            correctAnswer = "We cannot cut corners on quality.",
                            explanationPt = "'Cut corners on + substantivo' significa economizar ou acelerar comprometendo o padrão.",
                            grammarRuleRef = "Cut corners on"
                        )
                    )
                ),
                Lesson(
                    id = "b2_u3_l2",
                    cefrLevel = CefrLevel.B2,
                    unitId = "b2_u3",
                    unitTitle = "Inglês Corporativo & Idioms",
                    orderInUnit = 2,
                    title = "Inglês Acadêmico & Coesão Textual",
                    subtitle = "Whereas, nevertheless, furthermore e argumentação estruturada",
                    xpReward = 70,
                    grammarTitle = "Conectivos Avançados e Registro Acadêmico",
                    grammarExplanationPt = "Para escrever redações, relatórios e e-mails executivos no nível B2, conecte argumentos com precisão:\n• Adição: 'Furthermore', 'Moreover', 'In addition' (Além disso).\n• Contraste direto: 'Whereas' / 'While' (enquanto que, comparando dois fatos), 'Nevertheless' / 'Nonetheless' (ainda assim / todavia).\n• Causa/Razão: 'Due to + substantivo' / 'Owing to + substantivo' (Devido a).\n• Consequência: 'Consequently', 'As a result', 'Thus'.",
                    grammarTable = listOf(
                        listOf("Função", "Conectivo B2", "Pontuação típica"),
                        listOf("Contraste entre dois itens", "whereas", "A is fast, whereas B is thorough."),
                        listOf("Concessão (mesmo assim)", "nevertheless", "It's risky; nevertheless, we'll proceed."),
                        listOf("Causa + substantivo", "due to / owing to", "Due to high demand, stock ran out."),
                        listOf("Adição formal", "furthermore / moreover", "Furthermore, costs fell by 12%.")
                    ),
                    portugueseComparisonPt = "Cuidado ao usar 'Due to' vs 'Because': 'Because' pede uma oração completa (sujeito + verbo: 'because it rained'), enquanto 'Due to' pede um SUBSTANTIVO ou -ing ('due to the rain'). Não diga 'due to it rained'!",
                    vocabulary = listOf(
                        VocabItem("Whereas", "/ˌwerˈæz/", "Ao passo que / Enquanto que", "Cats are independent, whereas dogs seek attention.", "Gatos são independentes, ao passo que cães buscam atenção."),
                        VocabItem("Nevertheless", "/ˌnevərðəˈles/", "Não obstante / Ainda assim", "The task was complex; nevertheless, he succeeded.", "A tarefa era complexa; ainda assim, ele teve êxito."),
                        VocabItem("Furthermore", "/ˌfɜːrðərˈmɔːr/", "Além disso / Ademais", "Furthermore, the data supports our thesis.", "Além disso, os dados sustentam nossa tese."),
                        VocabItem("Drawback", "/ˈdrɔːbæk/", "Desvantagem / Ponto negativo", "The only drawback is the high initial cost.", "A única desvantagem é o alto custo inicial."),
                        VocabItem("Substantial", "/səbˈstænʃəl/", "Substancial / Expressivo", "There was a substantial increase in engagement.", "Houve um aumento expressivo no engajamento.")
                    ),
                    examples = listOf(
                        ExampleSentence("Remote work increases flexibility, whereas in-office work fosters spontaneous chats.", "O trabalho remoto aumenta a flexibilidade, enquanto o presencial favorece conversas espontâneas.", "whereas"),
                        ExampleSentence("The deadline was tight; nevertheless, the team delivered on schedule.", "O prazo era apertado; todavia, a equipe entregou no prazo.", "nevertheless"),
                        ExampleSentence("The flight was grounded due to severe weather.", "O voo foi impedido de decolar devido ao clima severo.", "due to"),
                        ExampleSentence("The proposal is cost-effective. Furthermore, it is scalable.", "A proposta é econômica. Além disso, é escalável.", "Furthermore"),
                        ExampleSentence("Despite its drawbacks, the strategy yielded substantial gains.", "Apesar das desvantagens, a estratégia gerou ganhos substanciais.", "drawbacks / substantial")
                    ),
                    culturalPronunciationTipPt = "'Furthermore' e 'Nevertheless' brilham em redações, artigos e apresentações formais — em um bate-papo casual com amigos, use 'Also' ou 'Still/Even so' para não soar robótico.",
                    exercises = listOf(
                        Exercise(
                            id = "b2_u3_l2_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Complete com o conectivo de causa seguido de substantivo:",
                            prompt = "___ the sudden surge in traffic, the servers slowed down.",
                            options = listOf("Due to", "Because", "Whereas", "Furthermore"),
                            correctAnswer = "Due to",
                            explanationPt = "'The sudden surge' é um grupo nominal (substantivo), portanto pede 'Due to' (não 'Because').",
                            grammarRuleRef = "Due to + substantivo"
                        ),
                        Exercise(
                            id = "b2_u3_l2_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Qual palavra contrasta duas características opostas na mesma frase?",
                            prompt = "Solar power is renewable, ___ fossil fuels are finite.",
                            options = listOf("whereas", "furthermore", "therefore", "due to"),
                            correctAnswer = "whereas",
                            explanationPt = "'Whereas' equivale a 'ao passo que / enquanto que', perfeito para contrastes paralelos.",
                            grammarRuleRef = "Whereas para contraste"
                        ),
                        Exercise(
                            id = "b2_u3_l2_e3",
                            type = ExerciseType.ERROR_CORRECTION,
                            instructionPt = "Corrija o erro de registro/gramática após 'due to':",
                            prompt = "Frase errada: 'The event was postponed due to the keynote speaker fell ill.'",
                            options = listOf(
                                "Trocar 'due to' por 'because' (ou 'due to the speaker falling ill')",
                                "Trocar 'was postponed' por 'postponed'",
                                "Trocar 'fell ill' por 'fall ill'",
                                "A frase está correta"
                            ),
                            correctAnswer = "Trocar 'due to' por 'because' (ou 'due to the speaker falling ill')",
                            explanationPt = "'The keynote speaker fell ill' é uma oração completa (sujeito + verbo), então exige 'because', não 'due to'.",
                            grammarRuleRef = "Because + oração vs Due to + nome"
                        ),
                        Exercise(
                            id = "b2_u3_l2_e4",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'A única desvantagem é o custo inicial.'",
                            prompt = "A única desvantagem é o custo inicial.",
                            wordBankTokens = listOf("The", "only", "drawback", "is", "the", "initial", "cost.", "outcome"),
                            correctAnswer = "The only drawback is the initial cost.",
                            explanationPt = "'Drawback' é uma palavra elegante de nível B2/C1 para 'desvantagem / ponto negativo'.",
                            grammarRuleRef = "Vocabulário argumentativo"
                        ),
                        Exercise(
                            id = "b2_u3_l2_e5",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça o argumento executivo:",
                            prompt = "O que o palestrante conclui?",
                            audioText = "The transition requires effort; nevertheless, the long-term benefits are substantial.",
                            options = listOf(
                                "Exige esforço, mas ainda assim os benefícios a longo prazo são expressivos",
                                "Não vale o esforço porque os benefícios são pequenos",
                                "A transição foi cancelada por falta de recursos",
                                "Os custos de curto prazo superam qualquer benefício"
                            ),
                            correctAnswer = "Exige esforço, mas ainda assim os benefícios a longo prazo são expressivos",
                            explanationPt = "'Nevertheless' introduz o contraponto positivo apesar do esforço.",
                            grammarRuleRef = "Nevertheless em argumentos"
                        ),
                        Exercise(
                            id = "b2_u3_l2_e6",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Associe cada conectivo B2 à sua categoria:",
                            prompt = "Coesão textual",
                            matchPairs = listOf(
                                MatchPair("Furthermore", "Adição"),
                                MatchPair("Whereas", "Contraste paralelo"),
                                MatchPair("Nevertheless", "Concessão (ainda assim)"),
                                MatchPair("Due to", "Causa (+ substantivo)")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Variar conectivos eleva instantaneamente notas de escrita (IELTS/TOEFL/Cambridge).",
                            grammarRuleRef = "Coesão B2"
                        ),
                        Exercise(
                            id = "b2_u3_l2_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Pronuncie com firmeza:",
                            prompt = "Furthermore, the results show a substantial improvement.",
                            audioText = "Furthermore, the results show a substantial improvement.",
                            correctAnswer = "Furthermore the results show a substantial improvement",
                            explanationPt = "Observe a tonicidade em 'sub-STAN-tial'.",
                            grammarRuleRef = "Pronúncia acadêmica"
                        ),
                        Exercise(
                            id = "b2_u3_l2_e8",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'Ela fala rápido; ainda assim, é fácil entendê-la.'",
                            prompt = "Ela fala rápido; ainda assim, é fácil entendê-la.",
                            wordBankTokens = listOf("She", "speaks", "fast;", "nevertheless,", "it", "is", "easy", "to", "understand", "her."),
                            correctAnswer = "She speaks fast; nevertheless, it is easy to understand her.",
                            explanationPt = "'Nevertheless' após ponto e vírgula e seguido de vírgula é a pontuação acadêmica ideal.",
                            grammarRuleRef = "Pontuação de conectivos"
                        )
                    )
                )
            )
        )
    )
}

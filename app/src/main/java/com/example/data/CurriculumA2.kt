package com.example.data

import com.example.model.CefrLevel
import com.example.model.CurriculumUnit
import com.example.model.ExampleSentence
import com.example.model.Exercise
import com.example.model.ExerciseType
import com.example.model.Lesson
import com.example.model.MatchPair
import com.example.model.VocabItem

object CurriculumA2 {
    val units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "a2_u1",
            cefrLevel = CefrLevel.A2,
            order = 1,
            titlePt = "Ações em Andamento & Passado",
            descriptionPt = "Present Continuous, Simple Past (regulares e irregulares) e viagens.",
            lessons = listOf(
                Lesson(
                    id = "a2_u1_l1",
                    cefrLevel = CefrLevel.A2,
                    unitId = "a2_u1",
                    unitTitle = "Ações em Andamento & Passado",
                    orderInUnit = 1,
                    title = "Present Continuous vs Simple Present",
                    subtitle = "O que está acontecendo agora vs hábitos",
                    xpReward = 45,
                    grammarTitle = "Present Continuous (am / is / are + verbo-ing)",
                    grammarExplanationPt = "Usamos o Present Continuous para ações acontecendo AGORA ou planos futuros já agendados:\n• Afirmativa: Sujeito + am/is/are + verbo-ing (I'm reading a book.)\n• Negativa: Sujeito + am/is/are + not + verbo-ing (She isn't working today.)\n• Interrogativa: Am/Is/Are + sujeito + verbo-ing? (Are they traveling?)\nAtenção: Verbos de estado (stative verbs) como 'know, love, want, need, believe' normalmente NÃO vão para o -ing.",
                    grammarTable = listOf(
                        listOf("Tempo", "Uso", "Exemplo"),
                        listOf("Simple Present", "Rotina, hábito, fato", "I drink tea every day."),
                        listOf("Present Continuous", "Agora / temporário", "I'm drinking tea right now."),
                        listOf("Plano futuro", "Já combinado com data", "We're flying to Lisbon tomorrow.")
                    ),
                    portugueseComparisonPt = "Em português, às vezes usamos o presente simples para o agora ('O que você faz?' = 'O que está fazendo?'). Em inglês a diferença é rígida: para o momento da fala, USE sempre o -ing ('What are you doing?'). Além disso, não traduza 'Eu estou gostando' com 'I'm loving' em contextos formais — prefira 'I really like it' (embora 'I'm loving it' exista em slogans).",
                    vocabulary = listOf(
                        VocabItem("Boarding pass", "/ˈbɔːrdɪŋ pæs/", "Cartão de embarque", "I'm looking for my boarding pass.", "Estou procurando meu cartão de embarque."),
                        VocabItem("Luggage", "/ˈlʌɡɪdʒ/", "Bagagem (incontável)", "She is carrying heavy luggage.", "Ela está carregando bagagem pesada."),
                        VocabItem("Currently", "/ˈkɜːrəntli/", "Atualmente (falso cognato!)", "He is currently living in Dublin.", "Atualmente ele está morando em Dublin."),
                        VocabItem("Actually", "/ˈæktʃuəli/", "Na verdade (falso cognato!)", "Actually, I'm not traveling today.", "Na verdade, não vou viajar hoje."),
                        VocabItem("Flight", "/flaɪt/", "Voo", "Our flight is boarding now.", "Nosso voo está embarcando agora.")
                    ),
                    examples = listOf(
                        ExampleSentence("Look! It's snowing outside.", "Olhe! Está nevando lá fora.", "It's snowing"),
                        ExampleSentence("I usually drive to work, but today I'm taking the bus.", "Geralmente dirijo para o trabalho, mas hoje estou pegando o ônibus.", "drive / I'm taking"),
                        ExampleSentence("Are you waiting for the taxi?", "Você está esperando o táxi?", "Are you waiting"),
                        ExampleSentence("She isn't answering her phone right now.", "Ela não está atendendo o telefone agora.", "isn't answering"),
                        ExampleSentence("We're staying at a boutique hotel this week.", "Estamos ficando em um hotel boutique esta semana.", "We're staying")
                    ),
                    culturalPronunciationTipPt = "Na fala informal americana, a terminação '-ing' muitas vezes perde o som forte do 'g' final e vira /ɪn/ (ex: 'going' -> 'goin'', 'working' -> 'workin''). Em entrevistas e fala cuidada, mantenha o som nasal /ŋ/.",
                    exercises = listOf(
                        Exercise(
                            id = "a2_u1_l1_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Escolha o tempo verbal correto para a situação:",
                            prompt = "Please be quiet! The baby ___ right now.",
                            options = listOf("is sleeping", "sleeps", "sleep", "sleeping"),
                            correctAnswer = "is sleeping",
                            explanationPt = "'Right now' indica uma ação em progresso no exato momento da fala, exigindo 'is + sleeping'.",
                            grammarRuleRef = "Ação no momento da fala -> Present Continuous"
                        ),
                        Exercise(
                            id = "a2_u1_l1_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Qual frase usa corretamente o falso cognato 'actually'?",
                            prompt = "Na verdade, eu falo três idiomas.",
                            options = listOf(
                                "Actually, I speak three languages.",
                                "Currently, I speak three languages (meaning 'na verdade').",
                                "Actually means 'atualmente'.",
                                "I am speaking actually."
                            ),
                            correctAnswer = "Actually, I speak three languages.",
                            explanationPt = "'Actually' significa 'na verdade / de fato'. Para dizer 'atualmente', use 'currently' ou 'nowadays'.",
                            grammarRuleRef = "Falso cognato: Actually vs Currently"
                        ),
                        Exercise(
                            id = "a2_u1_l1_e3",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'Nós estamos esperando o voo agora.'",
                            prompt = "Nós estamos esperando o voo agora.",
                            wordBankTokens = listOf("We", "are", "waiting", "for", "the", "flight", "now.", "wait"),
                            correctAnswer = "We are waiting for the flight now.",
                            explanationPt = "Em inglês, 'esperar por algo' sempre usa a preposição 'for': 'wait for'.",
                            grammarRuleRef = "Wait + for + objeto"
                        ),
                        Exercise(
                            id = "a2_u1_l1_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça a frase e escolha o significado:",
                            prompt = "O que ela está fazendo?",
                            audioText = "She is packing her luggage because she is flying tomorrow.",
                            options = listOf(
                                "Ela está fazendo as malas porque vai voar amanhã",
                                "Ela perdeu a bagagem no aeroporto ontem",
                                "Ela trabalha na companhia aérea todos os dias",
                                "Ela está comprando uma passagem agora"
                            ),
                            correctAnswer = "Ela está fazendo as malas porque vai voar amanhã",
                            explanationPt = "'Packing her luggage' = fazendo as malas; 'is flying tomorrow' = plano futuro já marcado.",
                            grammarRuleRef = "Present Continuous para planos futuros"
                        ),
                        Exercise(
                            id = "a2_u1_l1_e5",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Associe as palavras ao significado real:",
                            prompt = "Falsos cognatos e vocabulário de viagem",
                            matchPairs = listOf(
                                MatchPair("Actually", "Na verdade"),
                                MatchPair("Currently", "Atualmente"),
                                MatchPair("Luggage", "Bagagem"),
                                MatchPair("Boarding pass", "Cartão de embarque")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Dominar 'actually' vs 'currently' eleva imediatamente a clareza da sua fala.",
                            grammarRuleRef = "Vocabulário A2 de viagens"
                        ),
                        Exercise(
                            id = "a2_u1_l1_e6",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte a negativa: 'Ele não está trabalhando hoje.'",
                            prompt = "Ele não está trabalhando hoje.",
                            wordBankTokens = listOf("He", "isn't", "working", "today.", "doesn't", "work"),
                            correctAnswer = "He isn't working today.",
                            explanationPt = "Situação temporária de hoje usa Present Continuous negativo: 'isn't working'.",
                            grammarRuleRef = "Negativa no Present Continuous"
                        ),
                        Exercise(
                            id = "a2_u1_l1_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Leia em voz alta:",
                            prompt = "I am looking for my boarding pass.",
                            audioText = "I am looking for my boarding pass.",
                            correctAnswer = "I am looking for my boarding pass",
                            explanationPt = "'Look for' significa 'procurar'.",
                            grammarRuleRef = "Phrasal verb básico: look for"
                        ),
                        Exercise(
                            id = "a2_u1_l1_e8",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Qual verbo abaixo geralmente NÃO se usa no Present Continuous?",
                            prompt = "Complete: 'Eu sei a resposta agora.'",
                            options = listOf(
                                "I know the answer now.",
                                "I am knowing the answer now.",
                                "I knowing the answer.",
                                "I am know the answer."
                            ),
                            correctAnswer = "I know the answer now.",
                            explanationPt = "'Know' é um verbo de estado (stative verb) e não vai para o gerúndio (-ing).",
                            grammarRuleRef = "Stative verbs (know, want, like)"
                        )
                    )
                ),
                Lesson(
                    id = "a2_u1_l2",
                    cefrLevel = CefrLevel.A2,
                    unitId = "a2_u1",
                    unitTitle = "Ações em Andamento & Passado",
                    orderInUnit = 2,
                    title = "Simple Past (Regulares & Irregulares)",
                    subtitle = "Contar histórias sobre viagens e experiências passadas",
                    xpReward = 50,
                    grammarTitle = "Simple Past: Verbos Regulares (-ed), Irregulares e DID",
                    grammarExplanationPt = "Usamos o Simple Past para ações finalizadas em um tempo passado definido (yesterday, last week, in 2022):\n• Verbos Regulares: acrescentam -ed (work -> worked, travel -> traveled, study -> studied).\n• Verbos Irregulares: têm forma própria na afirmativa (go -> went, see -> saw, buy -> bought, eat -> ate).\n• Negativa e Pergunta: Usamos DIDN'T e DID, e o verbo principal VOLTA para a forma base! Ex: 'I went to Paris' -> 'I didn't go to Paris' / 'Did you go to Paris?'\n• Exceção: O verbo To Be no passado é WAS / WERE e não usa 'did'!",
                    grammarTable = listOf(
                        listOf("Base", "Passado Afirm.", "Negativa", "Interrogativa"),
                        listOf("work", "worked", "didn't work", "Did you work?"),
                        listOf("go", "went", "didn't go", "Did you go?"),
                        listOf("buy", "bought", "didn't buy", "Did you buy?"),
                        listOf("be (I/he/she/it)", "was", "wasn't", "Was she...?"),
                        listOf("be (you/we/they)", "were", "weren't", "Were they...?")
                    ),
                    portugueseComparisonPt = "Nunca misture 'did/didn't' com o verbo já conjugado no passado! Em português diríamos 'Eu não fui', mas em inglês 'didn't' já carrega o passado, então dizemos 'I didn't go' — jamais 'I didn't went'! Além disso, cuidado com a pronúncia do '-ed': ele NUNCA se pronuncia como uma sílaba extra '/ed/' em verbos como 'worked' (/wɜːrkt/) ou 'liked' (/laɪkt/).",
                    vocabulary = listOf(
                        VocabItem("Itinerary", "/aɪˈtɪnəreri/", "Roteiro de viagem", "We planned our itinerary yesterday.", "Planejamos nosso roteiro ontem."),
                        VocabItem("Sightseeing", "/ˈsaɪtsiːɪŋ/", "Turismo / Passeio turístico", "They went sightseeing in Rome.", "Eles fizeram turismo em Roma."),
                        VocabItem("Delayed", "/dɪˈleɪd/", "Atrasado", "The train was delayed by an hour.", "O trem atrasou uma hora."),
                        VocabItem("Souvenir", "/ˌsuːvəˈnɪr/", "Lembrancinha", "I bought a souvenir for my mom.", "Comprei uma lembrancinha para minha mãe."),
                        VocabItem("Ago", "/əˈɡoʊ/", "Atrás (tempo)", "She arrived two days ago.", "Ela chegou dois dias atrás.")
                    ),
                    examples = listOf(
                        ExampleSentence("We visited three museums yesterday.", "Nós visitamos três museus ontem.", "visited"),
                        ExampleSentence("I went to London last year and loved it.", "Fui a Londres no ano passado e adorei.", "went / loved"),
                        ExampleSentence("She didn't buy the ticket in advance.", "Ela não comprou a passagem com antecedência.", "didn't buy"),
                        ExampleSentence("Did you enjoy the trip?", "Você curtiu a viagem?", "Did you enjoy"),
                        ExampleSentence("The hotel wasn't expensive, and the rooms were clean.", "O hotel não era caro e os quartos estavam limpos.", "wasn't / were")
                    ),
                    culturalPronunciationTipPt = "O '-ed' tem 3 sons: /t/ após sons surdos ('worked' = workt), /d/ após sons sonoros ('played' = playd), e /ɪd/ SOMENTE quando o verbo já termina em som de T ou D ('visited', 'wanted', 'needed').",
                    exercises = listOf(
                        Exercise(
                            id = "a2_u1_l2_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Complete a frase corretamente no Simple Past:",
                            prompt = "I ___ to the beach yesterday, but I ___ in the ocean.",
                            options = listOf(
                                "went / didn't swim",
                                "goed / didn't swam",
                                "went / didn't swam",
                                "go / wasn't swim"
                            ),
                            correctAnswer = "went / didn't swim",
                            explanationPt = "Na afirmativa usamos o irregular 'went'; na negativa com 'didn't', o verbo volta para a base 'swim'.",
                            grammarRuleRef = "Passado irregular + negativa com didn't"
                        ),
                        Exercise(
                            id = "a2_u1_l2_e2",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene a pergunta: 'Você comprou alguma lembrancinha?'",
                            prompt = "Você comprou alguma lembrancinha?",
                            wordBankTokens = listOf("Did", "you", "buy", "any", "souvenirs?", "bought", "were"),
                            correctAnswer = "Did you buy any souvenirs?",
                            explanationPt = "Pergunta no Simple Past usa 'Did' + sujeito + verbo na base ('buy').",
                            grammarRuleRef = "Did + sujeito + verbo base"
                        ),
                        Exercise(
                            id = "a2_u1_l2_e3",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça o relato de viagem e responda:",
                            prompt = "O que aconteceu com o voo?",
                            audioText = "Our flight was delayed, so we arrived at the hotel very late.",
                            options = listOf(
                                "O voo atrasou e eles chegaram tarde ao hotel",
                                "O voo foi cancelado e eles voltaram para casa",
                                "O voo saiu adiantado",
                                "Eles perderam o passaporte no hotel"
                            ),
                            correctAnswer = "O voo atrasou e eles chegaram tarde ao hotel",
                            explanationPt = "'Was delayed' = estava atrasado; 'arrived very late' = chegamos muito tarde.",
                            grammarRuleRef = "Passado de To Be (was) + verbo regular (-ed)"
                        ),
                        Exercise(
                            id = "a2_u1_l2_e4",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Conecte cada verbo ao seu passado irregular:",
                            prompt = "Presente -> Simple Past",
                            matchPairs = listOf(
                                MatchPair("Go", "Went"),
                                MatchPair("Buy", "Bought"),
                                MatchPair("See", "Saw"),
                                MatchPair("Eat", "Ate")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Estes são quatro dos verbos irregulares mais usados no dia a dia.",
                            grammarRuleRef = "Verbos irregulares essenciais"
                        ),
                        Exercise(
                            id = "a2_u1_l2_e5",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Qual palavra completa: 'Eles se casaram há cinco anos'?",
                            prompt = "They got married five years ___.",
                            options = listOf("ago", "before", "last", "past"),
                            correctAnswer = "ago",
                            explanationPt = "Para dizer 'há X tempo / X tempo atrás', colocamos 'ago' sempre no FINAL da expressão de tempo.",
                            grammarRuleRef = "Expressão de tempo: X years ago"
                        ),
                        Exercise(
                            id = "a2_u1_l2_e6",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'Os quartos eram confortáveis.'",
                            prompt = "Os quartos eram confortáveis.",
                            wordBankTokens = listOf("The", "rooms", "were", "comfortable.", "was", "did"),
                            correctAnswer = "The rooms were comfortable.",
                            explanationPt = "'The rooms' é plural, portanto o passado de To Be é 'were'.",
                            grammarRuleRef = "Was (singular) vs Were (plural)"
                        ),
                        Exercise(
                            id = "a2_u1_l2_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Pratique a pronúncia do '-ed' sem sílaba extra em 'worked':",
                            prompt = "I worked yesterday and visited my friend.",
                            audioText = "I worked yesterday and visited my friend.",
                            correctAnswer = "I worked yesterday and visited my friend",
                            explanationPt = "'Worked' tem 1 sílaba (/wɜːrkt/), enquanto 'visited' tem 3 sílabas porque termina em 't'.",
                            grammarRuleRef = "Pronúncia do -ed"
                        ),
                        Exercise(
                            id = "a2_u1_l2_e8",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Em qual verbo o '-ed' forma uma sílaba extra (/ɪd/)?",
                            prompt = "Escolha o verbo terminado em som de T ou D:",
                            options = listOf("needed", "worked", "played", "watched"),
                            correctAnswer = "needed",
                            explanationPt = "'Need' termina em /d/, então 'needed' é pronunciado /ˈniːdɪd/ (com sílaba extra).",
                            grammarRuleRef = "Regra fonética do -ed"
                        )
                    )
                )
            )
        ),
        CurriculumUnit(
            id = "a2_u2",
            cefrLevel = CefrLevel.A2,
            order = 2,
            titlePt = "Futuro & Comparações",
            descriptionPt = "Going to vs Will, comparativos e superlativos em compras e trabalho.",
            lessons = listOf(
                Lesson(
                    id = "a2_u2_l1",
                    cefrLevel = CefrLevel.A2,
                    unitId = "a2_u2",
                    unitTitle = "Futuro & Comparações",
                    orderInUnit = 1,
                    title = "Futuro: Going to vs Will",
                    subtitle = "Planos decididos vs decisões espontâneas",
                    xpReward = 45,
                    grammarTitle = "Be Going To vs Will",
                    grammarExplanationPt = "Há duas formas principais de falar do futuro em inglês:\n1. BE GOING TO + verbo: Para PLANOS já decididos antes da conversa ou previsões com evidência visível agora. Ex: 'I'm going to study medicine next year.' / 'Look at those dark clouds — it's going to rain!'\n2. WILL ('ll) + verbo: Para decisões tomadas NA HORA (espontâneas), promessas, ofertas de ajuda e previsões baseadas em opinião ('I think...'). Ex: 'The phone is ringing — I'll get it!' / 'I won't tell anyone.'",
                    grammarTable = listOf(
                        listOf("Forma", "Quando usar", "Exemplo"),
                        listOf("am/is/are going to", "Plano prévio / evidência", "I'm going to buy a laptop."),
                        listOf("will ('ll) / won't", "Decisão na hora / promessa", "I'm cold. I'll close the window."),
                        listOf("will (opinião)", "Previsão com I think / maybe", "I think it will be great.")
                    ),
                    portugueseComparisonPt = "Não use 'will' para tudo só porque em português temos um único futuro ('vou estudar / estudarei'). Se você já planejou com antecedência (ex: comprou passagem ou decidiu fazer um curso), nativos usam 'going to' (ou Present Continuous), não 'will'!",
                    vocabulary = listOf(
                        VocabItem("Deadline", "/ˈdedlaɪn/", "Prazo final", "We are going to meet the deadline.", "Nós vamos cumprir o prazo."),
                        VocabItem("Schedule", "/ˈskedʒuːl/", "Agenda / Cronograma", "I'll check my schedule right now.", "Vou verificar minha agenda agora mesmo."),
                        VocabItem("Hire", "/ˈhaɪər/", "Contratar", "The company is going to hire two designers.", "A empresa vai contratar dois designers."),
                        VocabItem("Promise", "/ˈprɑːmɪs/", "Prometer", "I promise I won't be late.", "Prometo que não vou me atrasar."),
                        VocabItem("Budget", "/ˈbʌdʒɪt/", "Orçamento", "It's going to fit our budget.", "Vai caber no nosso orçamento.")
                    ),
                    examples = listOf(
                        ExampleSentence("I'm going to start a new job on Monday.", "Eu vou começar um novo emprego na segunda.", "I'm going to start"),
                        ExampleSentence("Oh, you dropped your pen! I'll pick it up for you.", "Ah, você derrubou sua caneta! Eu pego para você.", "I'll pick"),
                        ExampleSentence("Look at the traffic! We're going to be late.", "Olhe o trânsito! Nós vamos nos atrasar.", "We're going to be"),
                        ExampleSentence("I think the presentation will go well.", "Acho que a apresentação vai correr bem.", "will go"),
                        ExampleSentence("Don't worry, I won't forget your birthday.", "Não se preocupe, eu não vou esquecer seu aniversário.", "won't forget")
                    ),
                    culturalPronunciationTipPt = "Na fala americana cotidiana, 'going to' quase sempre vira 'gonna' (/ˈɡʌnə/): 'I'm gonna call you'. Nunca use 'gonna' em textos formais ou e-mails profissionais, e lembre-se que o verbo 'to be' antes de 'gonna' continua obrigatório ('I'm gonna', nunca 'I gonna').",
                    exercises = listOf(
                        Exercise(
                            id = "a2_u2_l1_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Decisão espontânea no momento da fala:",
                            prompt = "A: 'There's someone at the door.' B: 'Ok, I ___ open it!'",
                            options = listOf("will", "am going to", "going to", "open"),
                            correctAnswer = "will",
                            explanationPt = "A decisão foi tomada no exato instante em que a campainha tocou (espontânea) -> usamos 'will' ('I'll open it').",
                            grammarRuleRef = "Decisão instantânea -> Will"
                        ),
                        Exercise(
                            id = "a2_u2_l1_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Previsão baseada em evidência física visível:",
                            prompt = "Watch out! That glass is on the edge — it ___ fall!",
                            options = listOf("is going to", "will", "going to", "falls"),
                            correctAnswer = "is going to",
                            explanationPt = "Há evidência clara no presente (o copo está na beirada) -> 'is going to fall'.",
                            grammarRuleRef = "Evidência presente -> Going to"
                        ),
                        Exercise(
                            id = "a2_u2_l1_e3",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'Eu prometo que não vou me atrasar.'",
                            prompt = "Eu prometo que não vou me atrasar.",
                            wordBankTokens = listOf("I", "promise", "I", "won't", "be", "late.", "don't", "going"),
                            correctAnswer = "I promise I won't be late.",
                            explanationPt = "Promessas usam 'will' / 'won't' (forma negativa de will).",
                            grammarRuleRef = "Promessas -> will / won't"
                        ),
                        Exercise(
                            id = "a2_u2_l1_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça o diálogo de trabalho:",
                            prompt = "O que eles vão fazer na próxima semana?",
                            audioText = "We are going to launch the new website next Tuesday.",
                            options = listOf(
                                "Lançar o novo site na terça-feira que vem",
                                "Contratar um novo gerente hoje",
                                "Cancelar a reunião de terça",
                                "Mudar o orçamento da empresa"
                            ),
                            correctAnswer = "Lançar o novo site na terça-feira que vem",
                            explanationPt = "'Launch the new website' = lançar o novo site; 'are going to' indica plano já definido.",
                            grammarRuleRef = "Planos futuros agendados"
                        ),
                        Exercise(
                            id = "a2_u2_l1_e5",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Conecte cada palavra corporativa ao seu significado:",
                            prompt = "Vocabulário de trabalho",
                            matchPairs = listOf(
                                MatchPair("Deadline", "Prazo final"),
                                MatchPair("Budget", "Orçamento"),
                                MatchPair("Schedule", "Cronograma / Agenda"),
                                MatchPair("Hire", "Contratar")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Termos essenciais para reuniões e planejamento de projetos.",
                            grammarRuleRef = "Vocabulário de trabalho A2"
                        ),
                        Exercise(
                            id = "a2_u2_l1_e6",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'Ela vai estudar no exterior no ano que vem.'",
                            prompt = "Ela vai estudar no exterior no ano que vem.",
                            wordBankTokens = listOf("She", "is", "going", "to", "study", "abroad", "next", "year."),
                            correctAnswer = "She is going to study abroad next year.",
                            explanationPt = "'Study abroad' significa estudar no exterior; plano prévio usa 'is going to'.",
                            grammarRuleRef = "Be going to + verbo base"
                        ),
                        Exercise(
                            id = "a2_u2_l1_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Pratique em voz alta:",
                            prompt = "I will check my schedule and call you back.",
                            audioText = "I will check my schedule and call you back.",
                            correctAnswer = "I will check my schedule and call you back",
                            explanationPt = "Note a pronúncia americana de 'schedule' (/ˈskedʒuːl/).",
                            grammarRuleRef = "Pronúncia corporativa"
                        ),
                        Exercise(
                            id = "a2_u2_l1_e8",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Qual alternativa está gramaticalmente correta?",
                            prompt = "Escolha a frase certa:",
                            options = listOf(
                                "Are they going to hire someone?",
                                "Do they going to hire someone?",
                                "They gonna hire someone?",
                                "Will they going to hire someone?"
                            ),
                            correctAnswer = "Are they going to hire someone?",
                            explanationPt = "Em 'be going to', a pergunta inverte o verbo To Be ('Are they going to...?').",
                            grammarRuleRef = "Interrogativa com Be Going To"
                        )
                    )
                ),
                Lesson(
                    id = "a2_u2_l2",
                    cefrLevel = CefrLevel.A2,
                    unitId = "a2_u2",
                    unitTitle = "Futuro & Comparações",
                    orderInUnit = 2,
                    title = "Comparativos e Superlativos",
                    subtitle = "Comparar produtos, preços, cidades e experiências",
                    xpReward = 50,
                    grammarTitle = "Comparativos (-er / more) e Superlativos (-est / the most)",
                    grammarExplanationPt = "A regra depende do TAMANHO do adjetivo:\n• Adjetivos CURTOS (1 sílaba ou 2 terminados em -y): acrescentam -er + than (comparativo) e the + -est (superlativo). Ex: cheap -> cheaper than -> the cheapest; happy -> happier -> the happiest.\n• Adjetivos LONGOS (2+ sílabas): usam MORE ... than e THE MOST ... Ex: expensive -> more expensive than -> the most expensive.\n• Irregulares importantes: good -> better -> the best | bad -> worse -> the worst | far -> farther -> the farthest.",
                    grammarTable = listOf(
                        listOf("Adjetivo", "Comparativo", "Superlativo"),
                        listOf("fast (curto)", "faster than", "the fastest"),
                        listOf("busy (-y)", "busier than", "the busiest"),
                        listOf("comfortable (longo)", "more comfortable than", "the most comfortable"),
                        listOf("good (irregular)", "better than", "the best"),
                        listOf("bad (irregular)", "worse than", "the worst")
                    ),
                    portugueseComparisonPt = "NUNCA misture 'more' com '-er' ('more faster' é erro grave — diga apenas 'faster') e nunca diga 'more good' ou 'more better' (o correto é apenas 'better'). Além disso, para comparar dois itens em inglês usamos THAN ('taller than me'), e não 'that' ou 'of'!",
                    vocabulary = listOf(
                        VocabItem("Affordable", "/əˈfɔːrdəbl/", "Acessível (preço)", "This jacket is more affordable.", "Esta jaqueta tem preço mais acessível."),
                        VocabItem("Discount", "/ˈdɪskaʊnt/", "Desconto", "They offer the best discount online.", "Eles oferecem o melhor desconto online."),
                        VocabItem("Crowded", "/ˈkraʊdɪd/", "Lotado", "The mall is more crowded on Saturdays.", "O shopping fica mais lotado aos sábados."),
                        VocabItem("Convenient", "/kənˈviːniənt/", "Prático / Conveniente", "Taking the subway is more convenient.", "Pegar o metrô é mais prático."),
                        VocabItem("Receipt", "/rɪˈsiːt/", "Recibo / Nota fiscal", "Keep your receipt just in case.", "Guarde seu recibo por precaução.")
                    ),
                    examples = listOf(
                        ExampleSentence("This smartphone is lighter than my old one.", "Este smartphone é mais leve que o meu antigo.", "lighter than"),
                        ExampleSentence("That was the best restaurant in town.", "Aquele foi o melhor restaurante da cidade.", "the best"),
                        ExampleSentence("Online shopping is more convenient than going to the store.", "Comprar online é mais prático do que ir à loja.", "more convenient than"),
                        ExampleSentence("Today's traffic is worse than yesterday's.", "O trânsito de hoje está pior do que o de ontem.", "worse than"),
                        ExampleSentence("Which size is the cheapest?", "Qual tamanho é o mais barato?", "the cheapest")
                    ),
                    culturalPronunciationTipPt = "Atenção à palavra 'receipt' (recibo): o 'p' é completamente mudo (/rɪˈsiːt/), soando como 'ri-síit'! E após superlativos com lugares, usamos 'in' ('the best café IN the city'), nunca 'of' ('of the city').",
                    exercises = listOf(
                        Exercise(
                            id = "a2_u2_l2_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Complete a comparação corretamente:",
                            prompt = "This blue coat is ___ than the black one, and it's also ___.",
                            options = listOf(
                                "warmer / cheaper",
                                "more warm / more cheap",
                                "more warmer / cheaper",
                                "warmest / cheapest"
                            ),
                            correctAnswer = "warmer / cheaper",
                            explanationPt = "'Warm' e 'cheap' são adjetivos curtos (1 sílaba), logo recebem '-er' no comparativo.",
                            grammarRuleRef = "Adjetivos curtos -> -er"
                        ),
                        Exercise(
                            id = "a2_u2_l2_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Escolha o superlativo correto:",
                            prompt = "That was ___ movie I have ever seen!",
                            options = listOf("the worst", "the most bad", "the baddest", "worse than"),
                            correctAnswer = "the worst",
                            explanationPt = "O superlativo irregular de 'bad' é 'the worst' (o pior).",
                            grammarRuleRef = "Superlativo irregular: bad -> the worst"
                        ),
                        Exercise(
                            id = "a2_u2_l2_e3",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'Este hotel é mais caro do que aquele.'",
                            prompt = "Este hotel é mais caro do que aquele.",
                            wordBankTokens = listOf("This", "hotel", "is", "more", "expensive", "than", "that", "one."),
                            correctAnswer = "This hotel is more expensive than that one.",
                            explanationPt = "'Expensive' é um adjetivo longo (3 sílabas), então usa 'more ... than'.",
                            grammarRuleRef = "Adjetivos longos -> more + adj + than"
                        ),
                        Exercise(
                            id = "a2_u2_l2_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça a opinião da compradora:",
                            prompt = "O que ela decidiu comprar?",
                            audioText = "The red jacket is prettier, but the green one is much more affordable.",
                            options = listOf(
                                "A verde tem preço bem mais acessível que a vermelha",
                                "A vermelha é mais barata que a verde",
                                "Nenhuma das duas serve nela",
                                "Ela quer comprar as duas jaquetas"
                            ),
                            correctAnswer = "A verde tem preço bem mais acessível que a vermelha",
                            explanationPt = "'Prettier' = mais bonita; 'much more affordable' = muito mais acessível.",
                            grammarRuleRef = "Comparativo com -ier e more"
                        ),
                        Exercise(
                            id = "a2_u2_l2_e5",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Conecte cada adjetivo ao seu superlativo:",
                            prompt = "Adjetivo -> Superlativo",
                            matchPairs = listOf(
                                MatchPair("Good", "The best"),
                                MatchPair("Bad", "The worst"),
                                MatchPair("Easy", "The easiest"),
                                MatchPair("Expensive", "The most expensive")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "'Easy' termina em -y e vira 'the easiest'; 'good' e 'bad' são irregulares.",
                            grammarRuleRef = "Superlativos regulares e irregulares"
                        ),
                        Exercise(
                            id = "a2_u2_l2_e6",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'Qual é a melhor praia do Brasil?'",
                            prompt = "Qual é a melhor praia do Brasil?",
                            wordBankTokens = listOf("What", "is", "the", "best", "beach", "in", "Brazil?", "of"),
                            correctAnswer = "What is the best beach in Brazil?",
                            explanationPt = "Após superlativos com lugares, usamos 'in' ('in Brazil', 'in the world'), e não 'of'.",
                            grammarRuleRef = "Superlativo + in + lugar"
                        ),
                        Exercise(
                            id = "a2_u2_l2_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Pratique a pronúncia de 'receipt' (sem som de P):",
                            prompt = "Could I get a receipt with the discount, please?",
                            audioText = "Could I get a receipt with the discount, please?",
                            correctAnswer = "Could I get a receipt with the discount please",
                            explanationPt = "Lembre-se: 'receipt' soa como /rɪˈsiːt/.",
                            grammarRuleRef = "Letra muda em 'receipt'"
                        ),
                        Exercise(
                            id = "a2_u2_l2_e8",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Qual frase está INCORRETA?",
                            prompt = "Identifique o erro:",
                            options = listOf(
                                "My new laptop is more faster than the old one.",
                                "My new laptop is much faster than the old one.",
                                "This exercise is easier than the previous one.",
                                "He is the tallest student in class."
                            ),
                            correctAnswer = "My new laptop is more faster than the old one.",
                            explanationPt = "Nunca combinamos 'more' com '-er'. Para intensificar, use 'much faster', nunca 'more faster'.",
                            grammarRuleRef = "Intensificador 'much' + comparativo"
                        )
                    )
                )
            )
        ),
        CurriculumUnit(
            id = "a2_u3",
            cefrLevel = CefrLevel.A2,
            order = 3,
            titlePt = "Quantificadores & Modais",
            descriptionPt = "Countable/Uncountable (some, any, much, many) e Modais (can, could, must, should).",
            lessons = listOf(
                Lesson(
                    id = "a2_u3_l1",
                    cefrLevel = CefrLevel.A2,
                    unitId = "a2_u3",
                    unitTitle = "Quantificadores & Modais",
                    orderInUnit = 1,
                    title = "Countable, Uncountable & Quantifiers",
                    subtitle = "Some, any, much, many e a lot of sem erro",
                    xpReward = 45,
                    grammarTitle = "Substantivos Contáveis vs Incontáveis (Some, Any, Much, Many)",
                    grammarExplanationPt = "Em inglês, muitos substantivos são INCONTÁVEIS (não têm plural nem levam 'a/an'): water, money, time, information, advice, luggage, homework.\n• SOME: Afirmativas e ofertas/pedidos educados (I have some time. / Would you like some tea?).\n• ANY: Negativas e perguntas gerais (I don't have any money. / Do you have any questions?).\n• MANY: Com contáveis no plural (How many apples?).\n• MUCH: Com incontáveis, geralmente em negativas e perguntas (How much water? / I don't have much time).\n• A LOT OF: Funciona com ambos em qualquer frase!",
                    grammarTable = listOf(
                        listOf("Quantificador", "Contáveis (plural)", "Incontáveis (singular)", "Tipo de frase"),
                        listOf("some", "some books", "some water", "Afirmativa / Oferta"),
                        listOf("any", "any books", "any water", "Negativa / Pergunta"),
                        listOf("many", "many people", "—", "Todas (comum em ? / -)"),
                        listOf("much", "—", "much time / money", "Negativa / Pergunta"),
                        listOf("a lot of", "a lot of friends", "a lot of work", "Todas")
                    ),
                    portugueseComparisonPt = "ATENÇÃO! Em português dizemos 'informações', 'dicas/conselhos' ('advices'), 'bagagens' ('luggages'). Em inglês, 'information', 'advice', 'luggage', 'furniture' e 'news' são SEMPRE INCONTÁVEIS e NUNCA levam '-s' no final! Diga 'some advice' ou 'a piece of advice', jamais 'an advice' ou 'advices'.",
                    vocabulary = listOf(
                        VocabItem("Advice", "/ədˈvaɪs/", "Conselho (incontável)", "Can you give me some advice?", "Você pode me dar um conselho?"),
                        VocabItem("Information", "/ˌɪnfərˈmeɪʃən/", "Informação (incontável)", "I need more information.", "Eu preciso de mais informações."),
                        VocabItem("Symptom", "/ˈsɪmptəm/", "Sintoma", "Do you have any symptoms?", "Você tem algum sintoma?"),
                        VocabItem("Medicine", "/ˈmedɪsɪn/", "Remédio / Medicina", "Drink plenty of water with this medicine.", "Beba bastante água com este remédio."),
                        VocabItem("Appointment", "/əˈpɔɪntmənt/", "Consulta / Hora marcada", "I made a doctor's appointment.", "Eu marquei uma consulta médica.")
                    ),
                    examples = listOf(
                        ExampleSentence("How much water do you drink every day?", "Quanta água você bebe todo dia?", "How much"),
                        ExampleSentence("How many hours do you sleep?", "Quantas horas você dorme?", "How many"),
                        ExampleSentence("She gave me some really useful advice.", "Ela me deu alguns conselhos bem úteis.", "some ... advice"),
                        ExampleSentence("I don't have much free time this week.", "Não tenho muito tempo livre esta semana.", "much"),
                        ExampleSentence("Would you like some herbal tea?", "Você gostaria de um pouco de chá de ervas?", "Would you like some")
                    ),
                    culturalPronunciationTipPt = "'A lot of' costuma ser pronunciado tudo junto como 'a lotta' (/ə ˈlɑːtə/) na fala natural, ex: 'I have a lotta work today'.",
                    exercises = listOf(
                        Exercise(
                            id = "a2_u3_l1_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Complete a pergunta com o quantificador certo:",
                            prompt = "How ___ sleep did you get last night, and how ___ cups of coffee did you drink?",
                            options = listOf("much / many", "many / much", "many / many", "much / much"),
                            correctAnswer = "much / many",
                            explanationPt = "'Sleep' (sono) é incontável -> 'how much'. 'Cups' (xícaras) é contável no plural -> 'how many'.",
                            grammarRuleRef = "How much (incontável) vs How many (contável)"
                        ),
                        Exercise(
                            id = "a2_u3_l1_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Qual frase está gramaticalmente correta?",
                            prompt = "Preciso de algumas informações sobre a consulta.",
                            options = listOf(
                                "I need some information about the appointment.",
                                "I need some informations about the appointment.",
                                "I need an information about the appointment.",
                                "I need many information about the appointment."
                            ),
                            correctAnswer = "I need some information about the appointment.",
                            explanationPt = "'Information' é incontável em inglês: não tem plural ('informations') e não leva 'an'.",
                            grammarRuleRef = "Incontáveis sem plural"
                        ),
                        Exercise(
                            id = "a2_u3_l1_e3",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'Você tem algum sintoma?'",
                            prompt = "Você tem algum sintoma?",
                            wordBankTokens = listOf("Do", "you", "have", "any", "symptoms?", "some", "much"),
                            correctAnswer = "Do you have any symptoms?",
                            explanationPt = "Em perguntas abertas de sim/não usamos 'any'.",
                            grammarRuleRef = "Any em perguntas"
                        ),
                        Exercise(
                            id = "a2_u3_l1_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça a orientação médica:",
                            prompt = "O que o médico recomendou?",
                            audioText = "You don't need any strong medicine, just get some rest and drink a lot of water.",
                            options = listOf(
                                "Descansar e beber bastante água, sem remédio forte",
                                "Tomar três remédios fortes por dia",
                                "Fazer exames de sangue amanhã",
                                "Evitar beber água antes de dormir"
                            ),
                            correctAnswer = "Descansar e beber bastante água, sem remédio forte",
                            explanationPt = "'Don't need any strong medicine' + 'get some rest' + 'drink a lot of water'.",
                            grammarRuleRef = "Some / Any / A lot of"
                        ),
                        Exercise(
                            id = "a2_u3_l1_e5",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Classifique os substantivos corretamente:",
                            prompt = "Conecte cada termo ao seu tipo",
                            matchPairs = listOf(
                                MatchPair("Advice", "Incontável (sem -s)"),
                                MatchPair("Appointments", "Contável plural"),
                                MatchPair("Luggage", "Incontável (sem -s)"),
                                MatchPair("Symptoms", "Contável plural")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "'Advice' e 'luggage' nunca recebem -s em inglês.",
                            grammarRuleRef = "Substantivos incontáveis armadilha"
                        ),
                        Exercise(
                            id = "a2_u3_l1_e6",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte a oferta educada: 'Você gostaria de um pouco de água?'",
                            prompt = "Você gostaria de um pouco de água?",
                            wordBankTokens = listOf("Would", "you", "like", "some", "water?", "any", "many"),
                            correctAnswer = "Would you like some water?",
                            explanationPt = "Quando oferecemos ou pedimos algo educadamente ('Would you like...?', 'Can I have...?'), usamos 'some' mesmo sendo pergunta.",
                            grammarRuleRef = "Exceção: 'some' em ofertas/pedidos"
                        ),
                        Exercise(
                            id = "a2_u3_l1_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Pratique em voz alta:",
                            prompt = "Can you give me some advice about this?",
                            audioText = "Can you give me some advice about this?",
                            correctAnswer = "Can you give me some advice about this",
                            explanationPt = "Note que 'advice' termina em som de /s/, diferente do verbo 'advise' (/z/).",
                            grammarRuleRef = "Advice (substantivo)"
                        ),
                        Exercise(
                            id = "a2_u3_l1_e8",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Qual alternativa está errada?",
                            prompt = "Identifique o erro:",
                            options = listOf(
                                "I don't have any money.",
                                "I don't have no money.",
                                "She gave me a piece of advice.",
                                "There are many clinics downtown."
                            ),
                            correctAnswer = "I don't have no money.",
                            explanationPt = "O inglês padrão evita dupla negativa ('don't' + 'no'). Use 'don't have any' ou 'have no'.",
                            grammarRuleRef = "Evitando dupla negativa"
                        )
                    )
                ),
                Lesson(
                    id = "a2_u3_l2",
                    cefrLevel = CefrLevel.A2,
                    unitId = "a2_u3",
                    unitTitle = "Quantificadores & Modais",
                    orderInUnit = 2,
                    title = "Modais Básicos (Can, Could, Must, Should)",
                    subtitle = "Habilidade, pedidos educados, obrigação e conselhos",
                    xpReward = 50,
                    grammarTitle = "Verbos Modais Essenciais",
                    grammarExplanationPt = "Verbos modais são auxiliares especiais que NUNCA levam '-s' na 3ª pessoa, NÃO usam 'to' depois deles e NÃO usam 'do/does':\n• CAN / CAN'T: Habilidade no presente ou permissão informal ('She can swim.').\n• COULD / COULDN'T: Habilidade no passado ou pedido mais educado ('Could you help me?').\n• SHOULD / SHOULDN'T: Conselho ou recomendação ('You should see a doctor.').\n• MUST / MUSTN'T: Obrigação forte ou proibição ('You must wear a seatbelt. / You mustn't smoke here.').",
                    grammarTable = listOf(
                        listOf("Modal", "Função", "Exemplo"),
                        listOf("can / can't", "Habilidade / Permissão", "I can speak English."),
                        listOf("could", "Passado de can / Pedido educado", "Could you repeat that?"),
                        listOf("should / shouldn't", "Conselho / Recomendação", "You should rest more."),
                        listOf("must / mustn't", "Obrigação / Proibição", "Passengers must fasten seatbelts.")
                    ),
                    portugueseComparisonPt = "Dois erros muito comuns:\n1. Colocar 'to' após o modal: NUNCA diga 'I can to swim' ou 'You should to go'. O verbo vem puro logo depois: 'I can swim', 'You should go'.\n2. Atenção à diferença entre 'mustn't' (PROIBIÇÃO: 'você não pode fazer isso') e 'don't have to' (AUSÊNCIA DE OBRIGAÇÃO: 'você não precisa fazer isso, se não quiser').",
                    vocabulary = listOf(
                        VocabItem("Seatbelt", "/ˈsiːtbelt/", "Cinto de segurança", "You must wear your seatbelt.", "Você deve usar o cinto de segurança."),
                        VocabItem("Prescription", "/prɪˈskrɪpʃən/", "Receita médica", "You must have a prescription for this.", "Você precisa de receita para isto."),
                        VocabItem("Rest", "/rest/", "Descansar", "You should rest for a couple of days.", "Você deveria descansar por alguns dias."),
                        VocabItem("Permission", "/pərˈmɪʃən/", "Permissão", "Can I open the window?", "Posso abrir a janela?"),
                        VocabItem("Fluently", "/ˈfluːəntli/", "Fluentemente", "Soon you'll speak English fluently.", "Em breve você falará inglês fluentemente.")
                    ),
                    examples = listOf(
                        ExampleSentence("She can speak both Portuguese and English.", "Ela sabe falar português e inglês.", "can speak"),
                        ExampleSentence("Could you speak a little more slowly, please?", "Você poderia falar um pouco mais devagar, por favor?", "Could you"),
                        ExampleSentence("You shouldn't skip breakfast before work.", "Você não deveria pular o café da manhã antes do trabalho.", "shouldn't skip"),
                        ExampleSentence("Everyone must show their ID at the entrance.", "Todos devem mostrar seu documento na entrada.", "must show"),
                        ExampleSentence("When I was six, I couldn't ride a bike.", "Quando eu tinha seis anos, não sabia andar de bicicleta.", "couldn't ride")
                    ),
                    culturalPronunciationTipPt = "A letra 'L' em 'could' (/kʊd/) e 'should' (/ʃʊd/) é completamente MUDA! Além disso, 'mustn't' também perde o som do primeiro 't': pronuncia-se /ˈmʌsənt/.",
                    exercises = listOf(
                        Exercise(
                            id = "a2_u3_l2_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Escolha o conselho adequado para alguém com dor de cabeça:",
                            prompt = "You have a terrible headache. You ___ drink water and take a break.",
                            options = listOf("should", "should to", "mustn't", "coulds"),
                            correctAnswer = "should",
                            explanationPt = "Para dar um conselho amigável, usamos 'should' + verbo sem 'to'.",
                            grammarRuleRef = "Should = conselho, sem 'to'"
                        ),
                        Exercise(
                            id = "a2_u3_l2_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Qual frase está estruturalmente CORRETA?",
                            prompt = "Ela sabe dirigir muito bem.",
                            options = listOf(
                                "She can drive very well.",
                                "She cans drive very well.",
                                "She can to drive very well.",
                                "Does she can drive?"
                            ),
                            correctAnswer = "She can drive very well.",
                            explanationPt = "Modais são invariáveis (nunca recebem '-s'), não levam 'to' e não usam 'does'.",
                            grammarRuleRef = "Regras dos verbos modais"
                        ),
                        Exercise(
                            id = "a2_u3_l2_e3",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene o pedido educado: 'Você poderia me ajudar com esta mala?'",
                            prompt = "Você poderia me ajudar com esta mala?",
                            wordBankTokens = listOf("Could", "you", "help", "me", "with", "this", "bag?", "to"),
                            correctAnswer = "Could you help me with this bag?",
                            explanationPt = "'Could you...?' é a forma clássica de fazer um pedido gentil.",
                            grammarRuleRef = "Could you + verbo base"
                        ),
                        Exercise(
                            id = "a2_u3_l2_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça a regra de segurança:",
                            prompt = "Qual é a regra?",
                            audioText = "Passengers must keep their seatbelts fastened during takeoff.",
                            options = listOf(
                                "Os passageiros devem manter o cinto afivelado na decolagem",
                                "Os passageiros podem tirar o cinto quando quiserem",
                                "Não é permitido levar bagagem na decolagem",
                                "O voo vai decolar em dez minutos"
                            ),
                            correctAnswer = "Os passageiros devem manter o cinto afivelado na decolagem",
                            explanationPt = "'Must keep' indica obrigação obrigatória de segurança.",
                            grammarRuleRef = "Must para regras e segurança"
                        ),
                        Exercise(
                            id = "a2_u3_l2_e5",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Conecte cada modal ao seu sentido principal:",
                            prompt = "Modal -> Significado",
                            matchPairs = listOf(
                                MatchPair("Should", "Conselho / Deveria"),
                                MatchPair("Must", "Obrigação forte"),
                                MatchPair("Could", "Pedido educado / Passado"),
                                MatchPair("Can", "Capacidade / Permissão")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Cada modal transmite uma intenção clara na comunicação.",
                            grammarRuleRef = "Funções dos modais"
                        ),
                        Exercise(
                            id = "a2_u3_l2_e6",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte a proibição: 'Você não deve estacionar aqui.'",
                            prompt = "Você não deve estacionar aqui.",
                            wordBankTokens = listOf("You", "mustn't", "park", "here.", "should", "to"),
                            correctAnswer = "You mustn't park here.",
                            explanationPt = "'Mustn't' expressa proibição estrita.",
                            grammarRuleRef = "Mustn't = proibição"
                        ),
                        Exercise(
                            id = "a2_u3_l2_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Pratique o pedido educado (L mudo em 'could'):",
                            prompt = "Could you repeat that a bit slower, please?",
                            audioText = "Could you repeat that a bit slower, please?",
                            correctAnswer = "Could you repeat that a bit slower please",
                            explanationPt = "'Could' soa como /kʊd/, sem pronunciar o L.",
                            grammarRuleRef = "Pronúncia de Could"
                        ),
                        Exercise(
                            id = "a2_u3_l2_e8",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Diferença entre 'mustn't' e 'don't have to':",
                            prompt = "Amanhã é feriado, então você ___ acordar cedo.",
                            options = listOf(
                                "don't have to",
                                "mustn't",
                                "can't to",
                                "shouldn't to"
                            ),
                            correctAnswer = "don't have to",
                            explanationPt = "Não há obrigação (você pode acordar se quiser, mas não precisa) -> 'don't have to'. 'Mustn't' significaria que é proibido acordar cedo!",
                            grammarRuleRef = "Mustn't vs Don't have to"
                        )
                    )
                )
            )
        )
    )
}

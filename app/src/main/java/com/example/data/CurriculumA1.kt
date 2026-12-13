package com.example.data

import com.example.model.CefrLevel
import com.example.model.CurriculumUnit
import com.example.model.ExampleSentence
import com.example.model.Exercise
import com.example.model.ExerciseType
import com.example.model.Lesson
import com.example.model.MatchPair
import com.example.model.VocabItem

object CurriculumA1 {
    val units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "a1_u1",
            cefrLevel = CefrLevel.A1,
            order = 1,
            titlePt = "Primeiros Passos & Verbo To Be",
            descriptionPt = "Alfabeto, cumprimentos, pronomes pessoais e o verbo To Be.",
            lessons = listOf(
                Lesson(
                    id = "a1_u1_l1",
                    cefrLevel = CefrLevel.A1,
                    unitId = "a1_u1",
                    unitTitle = "Primeiros Passos & Verbo To Be",
                    orderInUnit = 1,
                    title = "Verbo To Be & Pronomes",
                    subtitle = "Identidade, origens e estados (am, is, are)",
                    xpReward = 40,
                    grammarTitle = "O Verbo To Be no Presente (Ser / Estar)",
                    grammarExplanationPt = "Em inglês, o verbo 'to be' reúne dois verbos do português: SER e ESTAR. Ele muda de forma conforme o sujeito:\n• Afirmativa: Sujeito + am / is / are + complemento (I am Brazilian. / She is happy.)\n• Negativa: Basta colocar 'not' logo após o verbo (I am not tired. / They aren't here.)\n• Interrogativa: Inverta o verbo para antes do sujeito (Are you ready? / Is he a doctor?).",
                    grammarTable = listOf(
                        listOf("Pronome", "Afirmativa", "Contração", "Negativa"),
                        listOf("I (eu)", "I am", "I'm", "I'm not"),
                        listOf("You (você/vocês)", "You are", "You're", "You aren't"),
                        listOf("He / She / It", "He is / She is / It is", "He's / She's / It's", "isn't"),
                        listOf("We / They", "We are / They are", "We're / They're", "aren't")
                    ),
                    portugueseComparisonPt = "Cuidado com dois erros clássicos de falantes de português:\n1. Em português ocultamos o sujeito ('Está chovendo' ou 'Sou brasileiro'). Em inglês o sujeito é OBRIGATÓRIO: diga 'It is raining' e 'I am Brazilian' — nunca 'Is raining'!\n2. Para idade, o inglês NÃO usa 'have' (ter), mas sim 'to be': 'I am 25 years old', nunca 'I have 25 years'.",
                    vocabulary = listOf(
                        VocabItem("Hello", "/həˈloʊ/", "Olá", "Hello, nice to meet you!", "Olá, prazer em conhecê-lo!"),
                        VocabItem("Student", "/ˈstuːdənt/", "Estudante", "I am an English student.", "Eu sou um estudante de inglês."),
                        VocabItem("Happy", "/ˈhæpi/", "Feliz", "She is very happy today.", "Ela está muito feliz hoje."),
                        VocabItem("Ready", "/ˈredi/", "Pronto(a)", "Are you ready to start?", "Você está pronto para começar?"),
                        VocabItem("From", "/frʌm/", "De (origem)", "We are from Brazil.", "Nós somos do Brasil.")
                    ),
                    examples = listOf(
                        ExampleSentence("I'm Lucas and I'm from São Paulo.", "Eu sou Lucas e sou de São Paulo.", "I'm"),
                        ExampleSentence("She isn't tired; she's excited.", "Ela não está cansada; ela está animada.", "isn't / she's"),
                        ExampleSentence("Are you a software engineer?", "Você é engenheiro de software?", "Are you"),
                        ExampleSentence("It is very cold this morning.", "Está muito frio esta manhã.", "It is"),
                        ExampleSentence("They are my colleagues from work.", "Eles são meus colegas de trabalho.", "They are")
                    ),
                    culturalPronunciationTipPt = "Na fala natural do dia a dia, nativos quase sempre contraem o verbo: 'I am' vira 'I'm' (/aɪm/), 'She is' vira 'She's' (/ʃiːz/) e 'You are' vira 'You're' (/jʊr/). Usar a forma sem contração soa mais enfático ou formal.",
                    exercises = listOf(
                        Exercise(
                            id = "a1_u1_l1_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Complete a frase com a forma correta do verbo To Be:",
                            prompt = "Maria ___ a great teacher, and we ___ her students.",
                            options = listOf("is / are", "am / is", "are / is", "is / am"),
                            correctAnswer = "is / are",
                            explanationPt = "'Maria' equivale a 'she' (usa 'is'), e 'we' (nós) sempre usa 'are'.",
                            grammarRuleRef = "Verbo To Be: He/She/It -> is | We/You/They -> are"
                        ),
                        Exercise(
                            id = "a1_u1_l1_e2",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene os blocos para traduzir: 'Eu não sou de Londres.'",
                            prompt = "Eu não sou de Londres.",
                            wordBankTokens = listOf("I", "am", "not", "from", "London.", "is", "to"),
                            correctAnswer = "I am not from London.",
                            acceptableAnswers = listOf("I'm not from London."),
                            explanationPt = "Na negativa do To Be, 'not' vem imediatamente depois de 'am', e origem usa a preposição 'from'.",
                            grammarRuleRef = "Negativa To Be: Sujeito + am/is/are + not"
                        ),
                        Exercise(
                            id = "a1_u1_l1_e3",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça a frase e escolha a tradução correta:",
                            prompt = "Ouça com atenção",
                            audioText = "Are you ready for the English class?",
                            options = listOf(
                                "Você está pronto para a aula de inglês?",
                                "Você gosta da aula de inglês?",
                                "Onde fica a aula de inglês?",
                                "Eles estão atrasados para a aula?"
                            ),
                            correctAnswer = "Você está pronto para a aula de inglês?",
                            explanationPt = "'Are you ready...?' usa inversão verbo-sujeito para perguntar 'Você está pronto...?'.",
                            grammarRuleRef = "Interrogativa To Be: Are + you + adjetivo?"
                        ),
                        Exercise(
                            id = "a1_u1_l1_e4",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Conecte cada pronome à sua tradução:",
                            prompt = "Associe os pares corretamente",
                            matchPairs = listOf(
                                MatchPair("I am", "Eu sou / estou"),
                                MatchPair("She is", "Ela é / está"),
                                MatchPair("They are", "Eles são / estão"),
                                MatchPair("It is", "Isto é / está")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Lembre-se: 'It' é usado para objetos, animais, clima e ideias no singular.",
                            grammarRuleRef = "Pronomes pessoais + To Be"
                        ),
                        Exercise(
                            id = "a1_u1_l1_e5",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Como dizer sua idade corretamente em inglês?",
                            prompt = "Tenho 28 anos.",
                            options = listOf(
                                "I am 28 years old.",
                                "I have 28 years old.",
                                "I'm having 28 years.",
                                "Is 28 years old."
                            ),
                            correctAnswer = "I am 28 years old.",
                            explanationPt = "Em inglês, idade é um estado ('ser/estar'), nunca posse ('have'). Dizemos 'I am 28 years old'.",
                            grammarRuleRef = "Expressão de idade com To Be"
                        ),
                        Exercise(
                            id = "a1_u1_l1_e6",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte a pergunta em inglês: 'Ele está feliz hoje?'",
                            prompt = "Ele está feliz hoje?",
                            wordBankTokens = listOf("Is", "he", "happy", "today?", "Are", "does"),
                            correctAnswer = "Is he happy today?",
                            explanationPt = "Para fazer perguntas com To Be, colocamos 'Is' na frente do pronome 'he'.",
                            grammarRuleRef = "Inversão na interrogativa: Is + he...?"
                        ),
                        Exercise(
                            id = "a1_u1_l1_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Leia a frase em voz alta em inglês:",
                            prompt = "Hello, I am a student from Brazil.",
                            audioText = "Hello, I am a student from Brazil.",
                            correctAnswer = "Hello I am a student from Brazil",
                            explanationPt = "Pratique a ligação natural entre 'I am' e o som de 'from'.",
                            grammarRuleRef = "Pronúncia de apresentação básica"
                        ),
                        Exercise(
                            id = "a1_u1_l1_e8",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Qual frase está gramaticalmente correta para falar do clima?",
                            prompt = "Está frio hoje.",
                            options = listOf(
                                "It is cold today.",
                                "Is cold today.",
                                "He is cold today.",
                                "Have cold today."
                            ),
                            correctAnswer = "It is cold today.",
                            explanationPt = "Em inglês nenhuma frase declarativa fica sem sujeito; para o clima usamos o sujeito neutro 'It'.",
                            grammarRuleRef = "Sujeito obrigatório 'It' para clima/tempo"
                        )
                    )
                ),
                Lesson(
                    id = "a1_u1_l2",
                    cefrLevel = CefrLevel.A1,
                    unitId = "a1_u1",
                    unitTitle = "Primeiros Passos & Verbo To Be",
                    orderInUnit = 2,
                    title = "Artigos (a, an, the) & Alfabeto",
                    subtitle = "Quando usar a, an ou the e sons essenciais",
                    xpReward = 40,
                    grammarTitle = "Artigos Indefinidos (a / an) e Definido (the)",
                    grammarExplanationPt = "Em inglês há apenas três artigos:\n• 'A' = um/uma antes de SOM de consoante (a book, a university — pois 'university' começa com som de /j/ 'yu').\n• 'AN' = um/uma antes de SOM de vogal (an apple, an hour — pois o 'h' de 'hour' é mudo!).\n• 'THE' = o, a, os, as (algo específico, único ou já mencionado: the sun, the book on the table).\nAtenção: 'a' e 'an' NUNCA são usados no plural!",
                    grammarTable = listOf(
                        listOf("Artigo", "Uso Principal", "Exemplos"),
                        listOf("a", "Singular + som de consoante", "a car, a dog, a uniform"),
                        listOf("an", "Singular + som de vogal", "an egg, an umbrella, an hour"),
                        listOf("the", "Específico (singular ou plural)", "the moon, the cars, the teacher"),
                        listOf("Sem artigo", "Plurais gerais e nomes próprios", "I like dogs. / Brazil is big.")
                    ),
                    portugueseComparisonPt = "Em português dizemos 'O Brasil', 'A Maria', 'Eu gosto de café / do café'. Em inglês NÃO se coloca 'the' antes de nomes próprios de pessoas nem da maioria dos países ('Brazil', não 'the Brazil', exceto países plurais ou com república/reino como 'the USA', 'the UK'). Além disso, para falar em sentido geral ('Eu gosto de gatos'), não usamos artigo: 'I like cats', jamais 'I like the cats'.",
                    vocabulary = listOf(
                        VocabItem("Umbrella", "/ʌmˈbrelə/", "Guarda-chuva", "Take an umbrella, it might rain.", "Leve um guarda-chuva, pode chover."),
                        VocabItem("Hour", "/ˈaʊər/", "Hora", "We waited for an hour.", "Esperamos por uma hora."),
                        VocabItem("University", "/ˌjuːnɪˈvɜːrsəti/", "Universidade", "She studies at a university.", "Ela estuda em uma universidade."),
                        VocabItem("Airport", "/ˈerpɔːrt/", "Aeroporto", "The airport is far from here.", "O aeroporto é longe daqui."),
                        VocabItem("Spelling", "/ˈspelɪŋ/", "Soletração", "How do you spell your name?", "Como você soletra seu nome?")
                    ),
                    examples = listOf(
                        ExampleSentence("I need an orange and a banana.", "Eu preciso de uma laranja e uma banana.", "an / a"),
                        ExampleSentence("He is an honest man.", "Ele é um homem honesto.", "an honest"),
                        ExampleSentence("The coffee on the table is hot.", "O café na mesa está quente.", "The coffee"),
                        ExampleSentence("She works at a hospital in Lisbon.", "Ela trabalha em um hospital em Lisboa.", "a hospital"),
                        ExampleSentence("I love music and books.", "Eu amo música e livros.", "sem 'the'")
                    ),
                    culturalPronunciationTipPt = "O artigo 'the' muda de som! Antes de som de consoante, pronuncia-se /ðə/ ('thâ book'). Antes de som de vogal, pronuncia-se /ðiː/ ('thi apple'), exatamente para facilitar a transição sonora.",
                    exercises = listOf(
                        Exercise(
                            id = "a1_u1_l2_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Escolha os artigos corretos:",
                            prompt = "She has ___ apple and ___ university degree.",
                            options = listOf("an / a", "a / an", "an / an", "a / a"),
                            correctAnswer = "an / a",
                            explanationPt = "'Apple' começa com som de vogal (/æ/), então usa 'an'. 'University' começa com som de consoante (/j/, 'yu'), então usa 'a'.",
                            grammarRuleRef = "A vs AN depende do SOM inicial"
                        ),
                        Exercise(
                            id = "a1_u1_l2_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Qual frase expressa um gosto geral corretamente?",
                            prompt = "Eu gosto de cachorros.",
                            options = listOf("I like dogs.", "I like the dogs.", "I like a dogs.", "I like an dogs."),
                            correctAnswer = "I like dogs.",
                            explanationPt = "Para generalizações no plural ('cachorros em geral'), o inglês omite o artigo 'the'.",
                            grammarRuleRef = "Ausência de artigo em generalizações"
                        ),
                        Exercise(
                            id = "a1_u1_l2_e3",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte a frase: 'O aeroporto fica perto do hotel.'",
                            prompt = "O aeroporto fica perto do hotel.",
                            wordBankTokens = listOf("The", "airport", "is", "near", "the", "hotel.", "an", "a"),
                            correctAnswer = "The airport is near the hotel.",
                            explanationPt = "Tanto o aeroporto quanto o hotel são específicos no contexto, portanto ambos usam 'the'.",
                            grammarRuleRef = "Artigo definido 'the' para lugares específicos"
                        ),
                        Exercise(
                            id = "a1_u1_l2_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça e digite ou complete o que foi dito:",
                            prompt = "Complete a palavra com artigo: 'I will be back in ___'",
                            audioText = "I will be back in an hour.",
                            options = listOf("an hour", "a hour", "the hour", "an hours"),
                            correctAnswer = "an hour",
                            explanationPt = "Como o 'h' em 'hour' é mudo (soa como 'our'), usamos 'an hour'.",
                            grammarRuleRef = "H mudo -> an hour / an honest"
                        ),
                        Exercise(
                            id = "a1_u1_l2_e5",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Associe as palavras ao artigo correto:",
                            prompt = "Conecte cada termo ao seu artigo indefinido ou definido",
                            matchPairs = listOf(
                                MatchPair("___ orange", "an"),
                                MatchPair("___ book", "a"),
                                MatchPair("___ sun", "the"),
                                MatchPair("___ honest person", "an")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "'Sun' é único no céu -> 'the sun'. 'Honest' tem H mudo -> 'an honest person'.",
                            grammarRuleRef = "Uso de a / an / the"
                        ),
                        Exercise(
                            id = "a1_u1_l2_e6",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'Como você soletra seu nome?'",
                            prompt = "Como você soletra seu nome?",
                            wordBankTokens = listOf("How", "do", "you", "spell", "your", "name?", "does"),
                            correctAnswer = "How do you spell your name?",
                            explanationPt = "'Spell' significa soletrar; perguntas no Simple Present com 'you' usam 'do'.",
                            grammarRuleRef = "Soletração em inglês"
                        ),
                        Exercise(
                            id = "a1_u1_l2_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Pronuncie atentando para a ligação 'an_umbrella':",
                            prompt = "Take an umbrella with you.",
                            audioText = "Take an umbrella with you.",
                            correctAnswer = "Take an umbrella with you",
                            explanationPt = "Ligue o 'n' de 'an' ao 'u' de 'umbrella': 'anumbrella'.",
                            grammarRuleRef = "Connected speech com 'an'"
                        ),
                        Exercise(
                            id = "a1_u1_l2_e8",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Qual alternativa NÃO precisa do artigo 'the'?",
                            prompt = "___ is a beautiful country.",
                            options = listOf("Brazil", "The Brazil", "A Brazil", "An Brazil"),
                            correctAnswer = "Brazil",
                            explanationPt = "Nomes da maioria dos países no singular (Brazil, France, Japan) não levam 'the' em inglês.",
                            grammarRuleRef = "Nomes próprios sem artigo"
                        )
                    )
                )
            )
        ),
        CurriculumUnit(
            id = "a1_u2",
            cefrLevel = CefrLevel.A1,
            order = 2,
            titlePt = "Rotinas no Simple Present",
            descriptionPt = "Hábitos diários, conjugação da 3ª pessoa, horas e vocabulário de família.",
            lessons = listOf(
                Lesson(
                    id = "a1_u2_l1",
                    cefrLevel = CefrLevel.A1,
                    unitId = "a1_u2",
                    unitTitle = "Rotinas no Simple Present",
                    orderInUnit = 1,
                    title = "Simple Present: Rotinas e Hábitos",
                    subtitle = "Afirmativa, negativa (don't/doesn't) e perguntas",
                    xpReward = 45,
                    grammarTitle = "Simple Present (Rotinas, Fatos e Verdades Gerais)",
                    grammarExplanationPt = "Usamos o Simple Present para hábitos, rotinas e fatos permanentes.\n• Afirmativa: O verbo fica na forma base para I/You/We/They (I work). Para HE/SHE/IT, adicionamos -S, -ES ou -IES (She works, He watches, It flies).\n• Negativa: Usamos o auxiliar DO NOT (don't) ou DOES NOT (doesn't) + verbo na forma BASE (sem -s!). Ex: She doesn't work.\n• Interrogativa: DO ou DOES vai antes do sujeito (Do you live here? / Does he speak Portuguese?).",
                    grammarTable = listOf(
                        listOf("Sujeito", "Afirmativa", "Negativa", "Interrogativa"),
                        listOf("I / You / We / They", "work / study", "don't work", "Do you work?"),
                        listOf("He / She / It", "works / studies", "doesn't work", "Does she work?"),
                        listOf("Verbo 'have'", "I have / She has", "She doesn't have", "Does she have?")
                    ),
                    portugueseComparisonPt = "Dois cuidados vitais:\n1. Falantes de português costumam esquecer o '-s' de he/she/it ('She work here' -> ERRADO; certo: 'She works here').\n2. Quando usar 'does' ou 'doesn't', o verbo principal VOLTA ao normal sem '-s'! Diga 'Does she like coffee?' e nunca 'Does she likes coffee?'.\n3. O verbo 'do' auxiliar na pergunta não se traduz literalmente; ele apenas avisa que a frase é uma pergunta no presente.",
                    vocabulary = listOf(
                        VocabItem("Wake up", "/weɪk ʌp/", "Acordar", "I wake up at 7 a.m.", "Eu acordo às 7h da manhã."),
                        VocabItem("Breakfast", "/ˈbrekfəst/", "Café da manhã", "He has breakfast with his family.", "Ele toma café da manhã com a família."),
                        VocabItem("Work", "/wɜːrk/", "Trabalhar", "My sister works from home.", "Minha irmã trabalha de casa."),
                        VocabItem("Usually", "/ˈjuːʒuəli/", "Geralmente", "We usually study at night.", "Nós geralmente estudamos à noite."),
                        VocabItem("Sibling", "/ˈsɪblɪŋ/", "Irmão/irmã (gênero neutro)", "Do you have any siblings?", "Você tem irmãos?")
                    ),
                    examples = listOf(
                        ExampleSentence("I drink coffee every morning.", "Eu tomo café todas as manhãs.", "drink"),
                        ExampleSentence("My brother lives in Porto Alegre.", "Meu irmão mora em Porto Alegre.", "lives"),
                        ExampleSentence("She doesn't eat meat.", "Ela não come carne.", "doesn't eat"),
                        ExampleSentence("Does your father speak English?", "Seu pai fala inglês?", "Does ... speak"),
                        ExampleSentence("They always go to bed at 10 p.m.", "Eles sempre vão dormir às 22h.", "go")
                    ),
                    culturalPronunciationTipPt = "Na fala rápida, 'Do you' frequentemente soa quase como 'D'ya' (/djə/), ex: 'Do you work here?' -> 'D'ya work here?'. Já 'doesn't' se pronuncia /ˈdʌzənt/ (com som de Z, não de S).",
                    exercises = listOf(
                        Exercise(
                            id = "a1_u2_l1_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Escolha a forma verbal correta para a 3ª pessoa:",
                            prompt = "Ana ___ English every day, and her brother ___ Spanish.",
                            options = listOf("studies / speaks", "study / speak", "studies / speak", "studys / speaks"),
                            correctAnswer = "studies / speaks",
                            explanationPt = "Com 'Ana' (she) e 'her brother' (he), o verbo recebe -s/-ies. 'Study' termina em consoante+y, virando 'studies'.",
                            grammarRuleRef = "Regra do -S / -IES na 3ª pessoa"
                        ),
                        Exercise(
                            id = "a1_u2_l1_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Qual é a negativa correta de 'He has a car'?",
                            prompt = "Ele não tem um carro.",
                            options = listOf(
                                "He doesn't have a car.",
                                "He doesn't has a car.",
                                "He don't have a car.",
                                "He hasn't a car."
                            ),
                            correctAnswer = "He doesn't have a car.",
                            explanationPt = "Com o auxiliar 'doesn't', o verbo volta para a forma base 'have' (não 'has').",
                            grammarRuleRef = "Auxiliar doesn't + verbo na forma base"
                        ),
                        Exercise(
                            id = "a1_u2_l1_e3",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'Você mora com seus pais?'",
                            prompt = "Você mora com seus pais?",
                            wordBankTokens = listOf("Do", "you", "live", "with", "your", "parents?", "Does", "are"),
                            correctAnswer = "Do you live with your parents?",
                            explanationPt = "Perguntas com 'you' no Simple Present começam com o auxiliar 'Do', nunca com 'Are' quando há outro verbo principal ('live').",
                            grammarRuleRef = "Interrogativa Simple Present: Do + sujeito + verbo"
                        ),
                        Exercise(
                            id = "a1_u2_l1_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça a rotina e escolha a resposta certa:",
                            prompt = "A que horas ele acorda?",
                            audioText = "He usually wakes up at six thirty in the morning.",
                            options = listOf("Às 6h30", "Às 7h30", "Às 6h00", "Às 18h30"),
                            correctAnswer = "Às 6h30",
                            explanationPt = "'Six thirty in the morning' significa 6h30 da manhã.",
                            grammarRuleRef = "Horários e rotina"
                        ),
                        Exercise(
                            id = "a1_u2_l1_e5",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Relacione os membros da família:",
                            prompt = "Conecte inglês e português",
                            matchPairs = listOf(
                                MatchPair("Parents", "Pais (pai e mãe)"),
                                MatchPair("Relatives", "Parentes"),
                                MatchPair("Uncle", "Tio"),
                                MatchPair("Cousin", "Primo(a)")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Atenção ao falso cognato! 'Parents' são 'pais' (pai e mãe), enquanto 'parentes' em inglês é 'relatives'.",
                            grammarRuleRef = "Falso cognato: Parents vs Relatives"
                        ),
                        Exercise(
                            id = "a1_u2_l1_e6",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte a frase: 'Ela não trabalha aos domingos.'",
                            prompt = "Ela não trabalha aos domingos.",
                            wordBankTokens = listOf("She", "doesn't", "work", "on", "Sundays.", "works", "in"),
                            correctAnswer = "She doesn't work on Sundays.",
                            explanationPt = "Com dias da semana usamos 'on' (on Sundays), e com 'doesn't' o verbo é 'work' (sem -s).",
                            grammarRuleRef = "Preposição 'on' + dias da semana"
                        ),
                        Exercise(
                            id = "a1_u2_l1_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Fale em voz alta:",
                            prompt = "I wake up early and drink coffee.",
                            audioText = "I wake up early and drink coffee.",
                            correctAnswer = "I wake up early and drink coffee",
                            explanationPt = "Observe o som de 'early' (/ˈɜːrli/) e a ligação 'wake up'.",
                            grammarRuleRef = "Pronúncia de rotina"
                        ),
                        Exercise(
                            id = "a1_u2_l1_e8",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Qual frase contém um falso cognato mal utilizado?",
                            prompt = "Quero dizer 'Eu visito meus parentes no Natal'.",
                            options = listOf(
                                "I visit my relatives at Christmas.",
                                "I visit my parents at Christmas.",
                                "Both mean the exact same thing.",
                                "I visit my fathers at Christmas."
                            ),
                            correctAnswer = "I visit my relatives at Christmas.",
                            explanationPt = "'Parents' significa apenas pai e mãe; para tios, primos e avós (parentes), use 'relatives'.",
                            grammarRuleRef = "Vocabulário de família e falsos cognatos"
                        )
                    )
                ),
                Lesson(
                    id = "a1_u2_l2",
                    cefrLevel = CefrLevel.A1,
                    unitId = "a1_u2",
                    unitTitle = "Rotinas no Simple Present",
                    orderInUnit = 2,
                    title = "Números, Horas & Comida",
                    subtitle = "Pedir comida, dizer as horas e contar",
                    xpReward = 45,
                    grammarTitle = "Horas, Números e Expressões de Sobrevivência",
                    grammarExplanationPt = "Para perguntar as horas: 'What time is it?'\n• Hora exata: 'It's three o'clock.'\n• Minutos diretos (forma mais comum): 'It's 7:15 (seven fifteen)', 'It's 9:40 (nine forty)'.\n• Forma tradicional: 'half past' (meia hora), 'quarter past' (15 min depois), 'quarter to' (15 min para).\n• Para pedir algo educadamente em restaurantes ou cafés, use 'I'd like...' (Eu gostaria de...) ou 'Can I have...?' (Pode me dar...?).",
                    grammarTable = listOf(
                        listOf("Horário", "Forma Moderna", "Forma Tradicional"),
                        listOf("08:00", "It's eight o'clock", "It's eight o'clock"),
                        listOf("08:15", "It's eight fifteen", "It's a quarter past eight"),
                        listOf("08:30", "It's eight thirty", "It's half past eight"),
                        listOf("08:45", "It's eight forty-five", "It's a quarter to nine")
                    ),
                    portugueseComparisonPt = "Em português usamos 'São duas horas' (no plural). Em inglês as horas são sempre no SINGULAR com 'It is': 'It is two o'clock' (jamais 'They are two hours'). E nunca peça comida dizendo 'Give me a coffee' em inglês — isso soa muito rude! Prefira 'Can I have a coffee, please?' ou 'I'd like a coffee, please.'",
                    vocabulary = listOf(
                        VocabItem("Check / Bill", "/tʃek/ /bɪl/", "A conta", "Can we have the check, please?", "Podemos pedir a conta, por favor?"),
                        VocabItem("Water", "/ˈwɔːtər/", "Água", "I'd like a bottle of water.", "Eu gostaria de uma garrafa de água."),
                        VocabItem("Hungry", "/ˈhʌŋɡri/", "Com fome", "Are you hungry?", "Você está com fome?"),
                        VocabItem("Quarter", "/ˈkwɔːrtər/", "Um quarto (15 min)", "It's a quarter past ten.", "São dez e quinze."),
                        VocabItem("Delicious", "/dɪˈlɪʃəs/", "Delicioso", "This pasta is delicious!", "Esta massa está deliciosa!")
                    ),
                    examples = listOf(
                        ExampleSentence("What time is it? It's half past four.", "Que horas são? São quatro e meia.", "It's half past"),
                        ExampleSentence("I'd like a sandwich and orange juice, please.", "Eu gostaria de um sanduíche e suco de laranja, por favor.", "I'd like"),
                        ExampleSentence("Can I have the menu?", "Posso ver o cardápio?", "Can I have"),
                        ExampleSentence("The meeting starts at nine fifteen.", "A reunião começa às nove e quinze.", "at nine fifteen"),
                        ExampleSentence("Excuse me, how much is this?", "Com licença, quanto custa isto?", "how much")
                    ),
                    culturalPronunciationTipPt = "Nos EUA, 'water' costuma ser pronunciado com som rápido de 'd/r' brando no meio (/ˈwɑːɾər/), enquanto no Reino Unido pronuncia-se o 't' mais nítido (/ˈwɔːtə/). Ambos são perfeitamente compreendidos.",
                    exercises = listOf(
                        Exercise(
                            id = "a1_u2_l2_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Como se diz 'São três horas' em inglês?",
                            prompt = "São três horas.",
                            options = listOf(
                                "It is three o'clock.",
                                "They are three hours.",
                                "Are three o'clock.",
                                "It has three hours."
                            ),
                            correctAnswer = "It is three o'clock.",
                            explanationPt = "Horários em inglês usam o sujeito singular 'It is' + 'o'clock' para horas cheias.",
                            grammarRuleRef = "It is + hora + o'clock"
                        ),
                        Exercise(
                            id = "a1_u2_l2_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Qual é a forma mais educada de pedir um café?",
                            prompt = "No balcão da cafeteria:",
                            options = listOf(
                                "I'd like a coffee, please.",
                                "Give me a coffee now.",
                                "I want you give me coffee.",
                                "Coffee for me."
                            ),
                            correctAnswer = "I'd like a coffee, please.",
                            explanationPt = "'I'd like...' (Eu gostaria...) ou 'Can I have...' são as formas educadas padrão em inglês.",
                            grammarRuleRef = "Polidez ao fazer pedidos"
                        ),
                        Exercise(
                            id = "a1_u2_l2_e3",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'Com licença, quanto custa isto?'",
                            prompt = "Com licença, quanto custa isto?",
                            wordBankTokens = listOf("Excuse", "me,", "how", "much", "is", "this?", "many", "are"),
                            correctAnswer = "Excuse me, how much is this?",
                            explanationPt = "Para perguntar o preço de um item no singular, usamos 'how much is this?'.",
                            grammarRuleRef = "How much is...?"
                        ),
                        Exercise(
                            id = "a1_u2_l2_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça o pedido e identifique os itens:",
                            prompt = "O que o cliente pediu?",
                            audioText = "Can I have a cheese sandwich and a glass of water, please?",
                            options = listOf(
                                "Um sanduíche de queijo e um copo d'água",
                                "Uma pizza de queijo e um suco",
                                "Um café com leite e bolo",
                                "Uma salada e chá gelado"
                            ),
                            correctAnswer = "Um sanduíche de queijo e um copo d'água",
                            explanationPt = "'A cheese sandwich' (sanduíche de queijo) e 'a glass of water' (um copo de água).",
                            grammarRuleRef = "Vocabulário de restaurante"
                        ),
                        Exercise(
                            id = "a1_u2_l2_e5",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Conecte os horários equivalentes:",
                            prompt = "Associe a hora numérica à expressão",
                            matchPairs = listOf(
                                MatchPair("07:30", "half past seven"),
                                MatchPair("07:15", "a quarter past seven"),
                                MatchPair("07:45", "a quarter to eight"),
                                MatchPair("07:00", "seven o'clock")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "'Past' indica minutos após a hora; 'to' indica minutos faltando para a próxima hora.",
                            grammarRuleRef = "Expressões de horário"
                        ),
                        Exercise(
                            id = "a1_u2_l2_e6",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'Podemos pedir a conta, por favor?'",
                            prompt = "Podemos pedir a conta, por favor?",
                            wordBankTokens = listOf("Can", "we", "have", "the", "check,", "please?", "do"),
                            correctAnswer = "Can we have the check, please?",
                            explanationPt = "'Can we have the check, please?' é super natural nos EUA ('bill' no Reino Unido).",
                            grammarRuleRef = "Pedindo a conta"
                        ),
                        Exercise(
                            id = "a1_u2_l2_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Pratique o pedido em voz alta:",
                            prompt = "I would like a glass of water, please.",
                            audioText = "I would like a glass of water, please.",
                            correctAnswer = "I would like a glass of water please",
                            explanationPt = "Mantenha a entonação amigável e ascendente no 'please'.",
                            grammarRuleRef = "Entonação de cortesia"
                        ),
                        Exercise(
                            id = "a1_u2_l2_e8",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Como você expressa 'Eu estou com fome'?",
                            prompt = "Eu estou com fome.",
                            options = listOf("I am hungry.", "I have hungry.", "I am with hungry.", "I feel hunger."),
                            correctAnswer = "I am hungry.",
                            explanationPt = "Sensações como fome (hungry), sede (thirsty) e sono (sleepy) usam o verbo To Be em inglês.",
                            grammarRuleRef = "To Be com estados físicos"
                        )
                    )
                )
            )
        ),
        CurriculumUnit(
            id = "a1_u3",
            cefrLevel = CefrLevel.A1,
            order = 3,
            titlePt = "Espaço, Existência & Preposições",
            descriptionPt = "There is / There are e o uso preciso de IN, ON e AT.",
            lessons = listOf(
                Lesson(
                    id = "a1_u3_l1",
                    cefrLevel = CefrLevel.A1,
                    unitId = "a1_u3",
                    unitTitle = "Espaço, Existência & Preposições",
                    orderInUnit = 1,
                    title = "There is / There are (Existência)",
                    subtitle = "Descrever lugares, objetos e quantidades",
                    xpReward = 45,
                    grammarTitle = "There is & There are (Haver / Existir)",
                    grammarExplanationPt = "Para dizer que algo existe ou está em algum lugar, usamos THERE IS (singular) e THERE ARE (plural):\n• Afirmativa: There is a park near here. / There are two bedrooms.\n• Negativa: There isn't any milk. / There aren't many people.\n• Interrogativa: Is there a bank nearby? / Are there any restaurants here?",
                    grammarTable = listOf(
                        listOf("Número", "Afirmativa", "Negativa", "Pergunta"),
                        listOf("Singular", "There is (There's)", "There isn't", "Is there...?"),
                        listOf("Plural", "There are", "There aren't", "Are there...?")
                    ),
                    portugueseComparisonPt = "ERRO Nº 1 DOS BRASILEIROS: No português falamos 'Tem um supermercado na esquina'. Em inglês JAMAIS use 'Have' para existência! Nunca diga 'Have a supermarket on the corner' — o correto é sempre 'There is a supermarket on the corner'. 'Have' só indica posse de alguém ('I have a car').",
                    vocabulary = listOf(
                        VocabItem("Neighborhood", "/ˈneɪbərhʊd/", "Bairro / Vizinhança", "There are nice cafés in my neighborhood.", "Há bons cafés no meu bairro."),
                        VocabItem("Kitchen", "/ˈkɪtʃən/", "Cozinha", "There is a big table in the kitchen.", "Há uma mesa grande na cozinha."),
                        VocabItem("Nearby", "/ˌnɪrˈbaɪ/", "Por perto", "Is there a pharmacy nearby?", "Tem uma farmácia por perto?"),
                        VocabItem("Subway", "/ˈsʌbweɪ/", "Metrô (EUA)", "There isn't a subway station here.", "Não há estação de metrô aqui."),
                        VocabItem("Several", "/ˈsevrəl/", "Vários(as)", "There are several books on the shelf.", "Há vários livros na estante.")
                    ),
                    examples = listOf(
                        ExampleSentence("There's a bakery across the street.", "Há uma padaria do outro lado da rua.", "There's"),
                        ExampleSentence("There are three chairs in the living room.", "Existem três cadeiras na sala de estar.", "There are"),
                        ExampleSentence("Is there Wi-Fi in the hotel?", "Tem Wi-Fi no hotel?", "Is there"),
                        ExampleSentence("There aren't any apples left.", "Não sobrou nenhuma maçã.", "There aren't"),
                        ExampleSentence("How many students are there in the class?", "Quantos alunos há na turma?", "are there")
                    ),
                    culturalPronunciationTipPt = "'There's' (/ðerz/) é usado em 90% das conversas no singular. Já 'There are' não costuma ser contraído na escrita formal, mas na fala rápida soa como 'There're' (/ˈðerər/).",
                    exercises = listOf(
                        Exercise(
                            id = "a1_u3_l1_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Traduza corretamente: 'Tem um hospital perto daqui?'",
                            prompt = "Tem um hospital perto daqui?",
                            options = listOf(
                                "Is there a hospital near here?",
                                "Have a hospital near here?",
                                "Does it have a hospital near here?",
                                "Are there a hospital near here?"
                            ),
                            correctAnswer = "Is there a hospital near here?",
                            explanationPt = "Para perguntar se algo existe em um local (no singular), usamos 'Is there...?', jamais 'Have...?'.",
                            grammarRuleRef = "Interrogativa singular: Is there...?"
                        ),
                        Exercise(
                            id = "a1_u3_l1_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Complete a frase no plural:",
                            prompt = "___ many great restaurants in this neighborhood.",
                            options = listOf("There are", "There is", "Have", "It has"),
                            correctAnswer = "There are",
                            explanationPt = "'Many great restaurants' está no plural, exigindo 'There are'.",
                            grammarRuleRef = "Plural de existência: There are"
                        ),
                        Exercise(
                            id = "a1_u3_l1_e3",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte a frase: 'Não há leite na geladeira.'",
                            prompt = "Não há leite na geladeira.",
                            wordBankTokens = listOf("There", "isn't", "any", "milk", "in", "the", "fridge.", "aren't"),
                            correctAnswer = "There isn't any milk in the fridge.",
                            explanationPt = "'Milk' é incontável (tratado como singular), por isso usamos 'There isn't'.",
                            grammarRuleRef = "Incontáveis usam singular 'There is/isn't'"
                        ),
                        Exercise(
                            id = "a1_u3_l1_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça e escolha o que existe no quarto:",
                            prompt = "O que há no quarto?",
                            audioText = "There is a big window and two comfortable beds.",
                            options = listOf(
                                "Uma janela grande e duas camas confortáveis",
                                "Duas janelas e uma cama pequena",
                                "Uma mesa e três cadeiras",
                                "Uma televisão e um sofá"
                            ),
                            correctAnswer = "Uma janela grande e duas camas confortáveis",
                            explanationPt = "'A big window' (uma janela grande) e 'two comfortable beds' (duas camas confortáveis).",
                            grammarRuleRef = "There is (singular) + There are (plural)"
                        ),
                        Exercise(
                            id = "a1_u3_l1_e5",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Conecte cada estrutura à sua função:",
                            prompt = "Associe forma e uso",
                            matchPairs = listOf(
                                MatchPair("There is", "Existe (1 coisa)"),
                                MatchPair("There are", "Existem (2+ coisas)"),
                                MatchPair("I have", "Eu possuo"),
                                MatchPair("Is there?", "Tem / Existe?")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Separar 'There is/are' (existência) de 'Have' (posse) evita o erro mais comum de brasileiros.",
                            grammarRuleRef = "There is/are vs Have"
                        ),
                        Exercise(
                            id = "a1_u3_l1_e6",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'Há uma farmácia nesta rua?'",
                            prompt = "Há uma farmácia nesta rua?",
                            wordBankTokens = listOf("Is", "there", "a", "pharmacy", "on", "this", "street?", "are"),
                            correctAnswer = "Is there a pharmacy on this street?",
                            explanationPt = "Com nomes de ruas ('this street'), usamos 'on' em inglês americano ('on this street').",
                            grammarRuleRef = "Is there + on this street"
                        ),
                        Exercise(
                            id = "a1_u3_l1_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Fale em voz alta:",
                            prompt = "There are many parks in my city.",
                            audioText = "There are many parks in my city.",
                            correctAnswer = "There are many parks in my city",
                            explanationPt = "Observe o som vibrante do 'th' em 'there' (/ð/).",
                            grammarRuleRef = "Pronúncia de 'there'"
                        ),
                        Exercise(
                            id = "a1_u3_l1_e8",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Qual frase está ERRADA?",
                            prompt = "Identifique o erro típico de tradução literal:",
                            options = listOf(
                                "Have a good movie on TV tonight.",
                                "There is a good movie on TV tonight.",
                                "We have two dogs at home.",
                                "Are there any buses after midnight?"
                            ),
                            correctAnswer = "Have a good movie on TV tonight.",
                            explanationPt = "'Have a good movie...' traduz literalmente 'Tem um filme bom...', mas em inglês deve ser 'There is a good movie...'.",
                            grammarRuleRef = "Evitando 'Have' impessoal"
                        )
                    )
                ),
                Lesson(
                    id = "a1_u3_l2",
                    cefrLevel = CefrLevel.A1,
                    unitId = "a1_u3",
                    unitTitle = "Espaço, Existência & Preposições",
                    orderInUnit = 2,
                    title = "Preposições IN, ON e AT",
                    subtitle = "Tempo e lugar sem confundir (a pirâmide IN-ON-AT)",
                    xpReward = 50,
                    grammarTitle = "A Pirâmide das Preposições: IN, ON e AT",
                    grammarExplanationPt = "Pense em uma pirâmide invertida do mais GERAL para o mais ESPECÍFICO:\n• IN (Amplo/Fechado): Meses, anos, estações, partes do dia (in May, in 2026, in the morning) e espaços fechados/cidades/países (in Brazil, in the room, in a box).\n• ON (Médio/Superfície): Dias da semana, datas completas (on Monday, on July 4th), superfícies e ruas (on the table, on Paulista Avenue) e mídias (on TV, on the internet).\n• AT (Pontual/Exato): Horários exatos (at 8:00, at noon, at night) e endereços/pontos específicos (at 120 Main St, at home, at work, at the airport).",
                    grammarTable = listOf(
                        listOf("Preposição", "Tempo", "Lugar"),
                        listOf("IN (Geral)", "in 2026, in July, in summer, in the morning", "in Brazil, in São Paulo, in the bag"),
                        listOf("ON (Médio)", "on Monday, on May 10th, on my birthday", "on the desk, on the wall, on Main St"),
                        listOf("AT (Específico)", "at 7:30, at midnight, at night, at noon", "at home, at school, at 45 Oak St")
                    ),
                    portugueseComparisonPt = "Em português usamos 'em/no/na' para quase tudo ('no Brasil', 'na segunda', 'às 8h', 'em casa'). Em inglês cada caso escolhe uma preposição! Atenção especial à exceção: dizemos 'in the morning', 'in the afternoon', 'in the evening', mas para noite fechada é 'AT night'!",
                    vocabulary = listOf(
                        VocabItem("Midnight", "/ˈmɪdnaɪt/", "Meia-noite", "The train arrives at midnight.", "O trem chega à meia-noite."),
                        VocabItem("Weekend", "/ˈwiːkend/", "Fim de semana", "I relax on the weekend.", "Eu relaxo no fim de semana."),
                        VocabItem("Desk", "/desk/", "Escrivaninha", "My laptop is on the desk.", "Meu notebook está na escrivaninha."),
                        VocabItem("Evening", "/ˈiːvnɪŋ/", "Noitinha / Início da noite", "We study in the evening.", "Nós estudamos à noite."),
                        VocabItem("Corner", "/ˈkɔːrnər/", "Esquina / Canto", "Meet me at the corner.", "Encontre-me na esquina.")
                    ),
                    examples = listOf(
                        ExampleSentence("My birthday is in October, on October 12th.", "Meu aniversário é em outubro, no dia 12 de outubro.", "in October / on October 12th"),
                        ExampleSentence("She lives in Curitiba, on Batel Avenue.", "Ela mora em Curitiba, na Avenida Batel.", "in Curitiba / on Batel Ave"),
                        ExampleSentence("The keys are on the table, inside the bowl.", "As chaves estão sobre a mesa, dentro da tigela.", "on the table"),
                        ExampleSentence("Let's meet at the café at 5 p.m.", "Vamos nos encontrar no café às 17h.", "at the café / at 5 p.m."),
                        ExampleSentence("I prefer studying at night.", "Eu prefiro estudar à noite.", "at night")
                    ),
                    culturalPronunciationTipPt = "Para 'fim de semana', americanos dizem 'on the weekend' e britânicos preferem 'at the weekend'. Ambas estão certas!",
                    exercises = listOf(
                        Exercise(
                            id = "a1_u3_l2_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Escolha a sequência correta de preposições:",
                            prompt = "The meeting is ___ Monday ___ 9:30 a.m. ___ New York.",
                            options = listOf("on / at / in", "in / at / on", "at / on / in", "on / in / at"),
                            correctAnswer = "on / at / in",
                            explanationPt = "Dia da semana -> 'on Monday'. Horário exato -> 'at 9:30'. Cidade -> 'in New York'.",
                            grammarRuleRef = "Pirâmide IN / ON / AT"
                        ),
                        Exercise(
                            id = "a1_u3_l2_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Qual combinação está correta para partes do dia?",
                            prompt = "I work ___ the morning, and I sleep ___ night.",
                            options = listOf("in / at", "at / in", "on / at", "in / on"),
                            correctAnswer = "in / at",
                            explanationPt = "Partes do dia usam 'in' (in the morning/afternoon/evening), mas 'night' é exceção e usa 'at night'.",
                            grammarRuleRef = "Exceção: at night"
                        ),
                        Exercise(
                            id = "a1_u3_l2_e3",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'Meu celular está em cima da escrivaninha.'",
                            prompt = "Meu celular está em cima da escrivaninha.",
                            wordBankTokens = listOf("My", "phone", "is", "on", "the", "desk.", "in", "at"),
                            correctAnswer = "My phone is on the desk.",
                            explanationPt = "Superfícies (mesa, parede, chão) sempre usam 'on'.",
                            grammarRuleRef = "Superfície -> on"
                        ),
                        Exercise(
                            id = "a1_u3_l2_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça quando será o evento:",
                            prompt = "Quando acontece a viagem?",
                            audioText = "Our flight leaves on Friday at midnight.",
                            options = listOf(
                                "Na sexta-feira à meia-noite",
                                "No sábado ao meio-dia",
                                "Na sexta-feira de manhã",
                                "No domingo à noite"
                            ),
                            correctAnswer = "Na sexta-feira à meia-noite",
                            explanationPt = "'On Friday' = na sexta-feira; 'at midnight' = à meia-noite.",
                            grammarRuleRef = "ON + dia / AT + midnight"
                        ),
                        Exercise(
                            id = "a1_u3_l2_e5",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Conecte cada expressão à preposição correta:",
                            prompt = "Associe o contexto à preposição",
                            matchPairs = listOf(
                                MatchPair("___ 2026", "in"),
                                MatchPair("___ July 4th", "on"),
                                MatchPair("___ 8:00 a.m.", "at"),
                                MatchPair("___ TV / internet", "on")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Ano sozinho -> in. Data com dia -> on. Hora -> at. Mídia eletrônica -> on.",
                            grammarRuleRef = "Preposições de tempo e mídia"
                        ),
                        Exercise(
                            id = "a1_u3_l2_e6",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'Ela está em casa agora.'",
                            prompt = "Ela está em casa agora.",
                            wordBankTokens = listOf("She", "is", "at", "home", "now.", "in", "on"),
                            correctAnswer = "She is at home now.",
                            explanationPt = "'At home' e 'at work' são expressões fixas com 'at' (e sem artigo 'the').",
                            grammarRuleRef = "Expressões fixas: at home / at work"
                        ),
                        Exercise(
                            id = "a1_u3_l2_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Diga a frase em voz alta:",
                            prompt = "My birthday is in May, on May fifth.",
                            audioText = "My birthday is in May, on May fifth.",
                            correctAnswer = "My birthday is in May on May fifth",
                            explanationPt = "Mês sozinho usa 'in', data completa usa 'on'.",
                            grammarRuleRef = "In May vs On May 5th"
                        ),
                        Exercise(
                            id = "a1_u3_l2_e8",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Qual frase usa a preposição errada?",
                            prompt = "Encontre o erro:",
                            options = listOf(
                                "The picture is in the wall.",
                                "The picture is on the wall.",
                                "The books are in the backpack.",
                                "We live in Rio de Janeiro."
                            ),
                            correctAnswer = "The picture is in the wall.",
                            explanationPt = "Quadros ficam na superfície da parede, portanto 'on the wall' (não 'in the wall').",
                            grammarRuleRef = "ON para superfícies verticais (parede)"
                        )
                    )
                )
            )
        )
    )
}

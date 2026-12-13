package com.example.data

import com.example.model.CefrLevel
import com.example.model.CurriculumUnit
import com.example.model.ExampleSentence
import com.example.model.Exercise
import com.example.model.ExerciseType
import com.example.model.Lesson
import com.example.model.MatchPair
import com.example.model.VocabItem

object CurriculumC2 {
    val units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "c2_u1",
            cefrLevel = CefrLevel.C2,
            order = 1,
            titlePt = "Retórica, Estilística & Ironia",
            descriptionPt = "Figuras de retórica, understatement, ironia sutil e sarcasmo britânico/americano.",
            lessons = listOf(
                Lesson(
                    id = "c2_u1_l1",
                    cefrLevel = CefrLevel.C2,
                    unitId = "c2_u1",
                    unitTitle = "Retórica, Estilística & Ironia",
                    orderInUnit = 1,
                    title = "Retórica & Dispositivo Estilístico",
                    subtitle = "Tricolon, antítese, paralelismo e quiasmo em oratória",
                    xpReward = 90,
                    grammarTitle = "Estilística e Recursos Retóricos de Maestria",
                    grammarExplanationPt = "No nível C2, o domínio vai além da correção gramatical: você molda o ritmo, a simetria e o impacto persuasivo:\n• PARALELISMO & TRICOLON (Regra de Três): Agrupar três elementos com exatamente a mesma estrutura gramatical ('to listen deeply, to question boldly, and to act decisively').\n• ANTÍTESE: Contrastar ideias opostas em estrutura espelhada ('We must balance swift innovation with enduring trust').\n• FRONTING & INVERSION AVANÇADA: Trazer adjetivos/advérbios para a frente sem 'negative' apenas para cadência poética ou oratória: 'Crucial though this step may be...'\n• ANÁFORA: Repetição intencional no início de cláusulas sucessivas.",
                    grammarTable = listOf(
                        listOf("Recurso Retórico", "Definição", "Exemplo C2"),
                        listOf("Tricolon", "Série rítmica de 3 termos paralelos", "Clear in thought, concise in speech, resolute in action."),
                        listOf("Antítese", "Contraste espelhado", "Easy to promise; notoriously hard to sustain."),
                        listOf("Concessão com 'though/as'", "Adjetivo + though/as + sujeito + verbo", "Daunting though the task may seem, it is achievable."),
                        listOf("Litotes", "Afirmação via dupla negação sutil", "It is not uncommon (= é bastante comum).")
                    ),
                    portugueseComparisonPt = "A construção concessiva invertida 'Adjetivo + as/though + sujeito + may be' ('Brilliant though his argument was...' = Por mais brilhante que seu argumento fosse...) não tem equivalente direto palavra-por-palavra em português, onde usamos 'Por mais [adjetivo] que...'. Dominar esse giro estilístico coloca sua escrita no patamar literário e editorial.",
                    vocabulary = listOf(
                        VocabItem("Daunting", "/ˈdɔːntɪŋ/", "Desanimador / Intimidador", "Daunting though the challenge may appear, we'll prevail.", "Por mais intimidador que o desafio pareça, prevaleceremos."),
                        VocabItem("Cogent", "/ˈkoʊdʒənt/", "Convincente / Lógico e claro", "She presented a cogent, watertight case.", "Ela apresentou uma argumentação lógica e irrefutável."),
                        VocabItem("Eloquent", "/ˈeləkwənt/", "Eloquente", "His response was brief yet remarkably eloquent.", "Sua resposta foi breve, porém notavelmente eloquente."),
                        VocabItem("Juxtapose", "/ˌdʒʌkstəˈpoʊz/", "Justapor (para contraste)", "The essay juxtaposes ambition with fragility.", "O ensaio justapõe ambição e fragilidade."),
                        VocabItem("Notoriously", "/noʊˈtɔːriəsli/", "Sabidamente / Notoriamente (geralmente difícil)", "Legacy systems are notoriously hard to untangle.", "Sistemas legados são sabidamente difíceis de destrinchar.")
                    ),
                    examples = listOf(
                        ExampleSentence("Compelling though the hypothesis is, the evidence remains inconclusive.", "Por mais convincente que seja a hipótese, a evidência segue inconclusiva.", "Compelling though"),
                        ExampleSentence("It was a not insignificant achievement for a fledgling team.", "Foi uma conquista nada insignificante para uma equipe iniciante.", "not insignificant"),
                        ExampleSentence("We seek not merely to endure change, but to shape it.", "Buscamos não apenas suportar a mudança, mas moldá-la.", "not merely ... but"),
                        ExampleSentence("Clarity demands pruning excess, sharpening focus, and honoring truth.", "A clareza exige podar excessos, afiar o foco e honrar a verdade.", "pruning ... sharpening ... honoring"),
                        ExampleSentence("Strange as it may sound, the setback proved liberating.", "Por mais estranho que pareça, o revés mostrou-se libertador.", "Strange as it may sound")
                    ),
                    culturalPronunciationTipPt = "Na oratória em inglês, a cadência do tricolon (três partes) quase sempre coloca uma breve pausa rítmica antes do terceiro item, com queda tonal conclusiva na última palavra.",
                    exercises = listOf(
                        Exercise(
                            id = "c2_u1_l1_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Complete a estrutura concessiva estilística C2:",
                            prompt = "___ the deadline may seem, the team refuses to compromise on rigor.",
                            options = listOf("Tight though", "Though tight", "As tight", "Despite tight"),
                            correctAnswer = "Tight though",
                            explanationPt = "A inversão concessiva exige 'Adjetivo + though/as + sujeito + verbo': 'Tight though the deadline may seem'.",
                            grammarRuleRef = "Adjetivo + though + sujeito + verbo"
                        ),
                        Exercise(
                            id = "c2_u1_l1_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Identifique o recurso usado em 'not uncommon' (= bastante comum):",
                            prompt = "Such oversights are not uncommon in fast-paced environments.",
                            options = listOf("Litotes (atenuação por dupla negação)", "Oxímoro", "Hipérbole", "Anáfora"),
                            correctAnswer = "Litotes (atenuação por dupla negação)",
                            explanationPt = "Litotes atenua e sofistica uma afirmação usando a negação do oposto ('not uncommon', 'not insignificant').",
                            grammarRuleRef = "Retórica C2: Litotes"
                        ),
                        Exercise(
                            id = "c2_u1_l1_e3",
                            type = ExerciseType.ERROR_CORRECTION,
                            instructionPt = "Corrija a quebra de paralelismo no Tricolon:",
                            prompt = "Frase quebrada: 'Leadership requires listening actively, clear communication, and to decide fairly.'",
                            options = listOf(
                                "Leadership requires listening actively, communicating clearly, and deciding fairly.",
                                "Leadership requires listen actively, clear communication, and deciding fairly.",
                                "Leadership requires to listen actively, communicating clearly, and to decide fairly.",
                                "A frase está perfeitamente paralela"
                            ),
                            correctAnswer = "Leadership requires listening actively, communicating clearly, and deciding fairly.",
                            explanationPt = "Um tricolon elegante exige os três itens na mesma forma gramatical (aqui, gerúndio + advérbio).",
                            grammarRuleRef = "Paralelismo estrito"
                        ),
                        Exercise(
                            id = "c2_u1_l1_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça a frase estilística e interprete a concessão:",
                            prompt = "Qual é o sentido exato?",
                            audioText = "Cogent as her rebuttal was, the panel remained unconvinced.",
                            options = listOf(
                                "Por mais lógica e convincente que fosse a refutação dela, o painel não se convenceu",
                                "Porque a refutação foi fraca, o painel a rejeitou",
                                "O painel aceitou imediatamente a refutação",
                                "Ela não apresentou nenhuma refutação"
                            ),
                            correctAnswer = "Por mais lógica e convincente que fosse a refutação dela, o painel não se convenceu",
                            explanationPt = "'Cogent as her rebuttal was' = 'Although her rebuttal was very cogent'.",
                            grammarRuleRef = "Adjetivo + as + sujeito + be"
                        ),
                        Exercise(
                            id = "c2_u1_l1_e5",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Conecte cada termo estilístico ao seu conceito:",
                            prompt = "Estilística C2",
                            matchPairs = listOf(
                                MatchPair("Tricolon", "Três elementos paralelos"),
                                MatchPair("Litotes", "Dupla negação atenuada"),
                                MatchPair("Cogent", "Lógico e convincente"),
                                MatchPair("Daunting", "Intimidador / árduo")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Consciência retórica distingue leitores e oradores de proficiência C2.",
                            grammarRuleRef = "Terminologia estilística"
                        ),
                        Exercise(
                            id = "c2_u1_l1_e6",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene a concessão poética: 'Por mais estranho que pareça, funcionou.'",
                            prompt = "Por mais estranho que pareça, funcionou.",
                            wordBankTokens = listOf("Strange", "as", "it", "may", "seem,", "it", "worked.", "though"),
                            correctAnswer = "Strange as it may seem, it worked.",
                            explanationPt = "'Strange as it may seem' é uma expressão clássica de abertura estilística.",
                            grammarRuleRef = "Strange as it may seem"
                        ),
                        Exercise(
                            id = "c2_u1_l1_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Leia com ritmo pausado de oratória:",
                            prompt = "Daunting though the journey may be, every step counts.",
                            audioText = "Daunting though the journey may be, every step counts.",
                            correctAnswer = "Daunting though the journey may be every step counts",
                            explanationPt = "Mantenha a ênfase em 'Daunting' e a pausa após 'may be'.",
                            grammarRuleRef = "Oratória C2"
                        ),
                        Exercise(
                            id = "c2_u1_l1_e8",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte a antítese: 'Fácil de prometer, notoriamente difícil de cumprir.'",
                            prompt = "Fácil de prometer, notoriamente difícil de cumprir.",
                            wordBankTokens = listOf("Easy", "to", "promise;", "notoriously", "hard", "to", "deliver."),
                            correctAnswer = "Easy to promise; notoriously hard to deliver.",
                            explanationPt = "Estrutura espelhada concisa e memorável.",
                            grammarRuleRef = "Antítese concisa"
                        )
                    )
                ),
                Lesson(
                    id = "c2_u1_l2",
                    cefrLevel = CefrLevel.C2,
                    unitId = "c2_u1",
                    unitTitle = "Retórica, Estilística & Ironia",
                    orderInUnit = 2,
                    title = "Ironia, Sarcasmo & Understatement",
                    subtitle = "Decodificar o subtexto: 'Not ideal', 'Interesting choice', 'Damning with faint praise'",
                    xpReward = 90,
                    grammarTitle = "Pragmática C2: Understatement, Ironia e Subtexto Cultural",
                    grammarExplanationPt = "Grande parte da comunicação avançada em inglês (especialmente britânico e corporativo) funciona por SUBTEXTO e UNDERSTATEMENT (minimização intencional):\n• 'That's a bit suboptimal / not ideal' = Foi um desastre completo.\n• 'I hear what you're saying' (em tom seco) = Eu discordo totalmente, mas vamos seguir em frente.\n• 'With the greatest respect...' = Estou prestes a refutar você completamente.\n• 'Interesting choice' = Escolha questionável.\n• 'Tell me about it!' = Nem me fale! (concordância enfática irônica sobre algo difícil).\n• 'Thanks a bunch' (tom seco) = Sarcasmo quando alguém atrapalha.",
                    grammarTable = listOf(
                        listOf("O que o nativo diz", "Sentido literal", "Subtexto Real"),
                        listOf("It's not my cup of tea.", "Não é minha xícara de chá.", "Não gosto disso mesmo."),
                        listOf("That's a bold strategy.", "É uma estratégia ousada.", "Provavelmente vai dar errado."),
                        listOf("We'll bear that in mind.", "Vamos guardar isso em mente.", "Não vamos fazer isso."),
                        listOf("Could have gone better.", "Poderia ter ido melhor.", "Foi um fracasso total.")
                    ),
                    portugueseComparisonPt = "No Brasil costumamos usar hipérboles e calor explícito; na cultura anglo-saxã (sobretudo britânica), quanto mais educada e minimalista a frase ('I'm slightly concerned'), maior pode ser a gravidade do problema! Entender essa pragmática evita mal-entendidos sérios em negociações internacionais.",
                    vocabulary = listOf(
                        VocabItem("Understatement", "/ˈʌndərsteɪtmənt/", "Minimização irônica / Eufemismo", "'A slight delay' was the understatement of the year.", "'Um leve atraso' foi o eufemismo do ano."),
                        VocabItem("Tongue-in-cheek", "/ˌtʌŋ ɪn ˈtʃiːk/", "Irônico / Brincando com seriedade", "His praise was clearly tongue-in-cheek.", "O elogio dele era claramente irônico."),
                        VocabItem("Backhanded compliment", "/ˌbækˈhændɪd/", "Elogio com alfinetada", "'You look rested for once' is a backhanded compliment.", "'Você parece descansado pela primeira vez' é um elogio disfarçado de crítica."),
                        VocabItem("Facetious", "/fəˈsiːʃəs/", "Jocoso / Sarcástico fora de hora", "Stop being facetious during a serious review.", "Pare de fazer graça irônica durante uma revisão séria."),
                        VocabItem("Subtext", "/ˈsʌbtekst/", "Subtexto / Mensagem implícita", "At C2, you read the subtext effortlessly.", "No C2, você lê o subtexto sem esforço.")
                    ),
                    examples = listOf(
                        ExampleSentence("Calling a three-hour outage 'a minor hiccup' is quite an understatement.", "Chamar uma queda de três horas de 'um pequeno soluço' é um baita eufemismo.", "understatement"),
                        ExampleSentence("Her remark about the 'innovative' delay was purely tongue-in-cheek.", "O comentário dela sobre o atraso 'inovador' foi puramente irônico.", "tongue-in-cheek"),
                        ExampleSentence("A: 'Traffic was brutal today.' B: 'Tell me about it!'", "A: 'O trânsito estava brutal hoje.' B: 'Nem me fale!'", "Tell me about it"),
                        ExampleSentence("'With all due respect, the numbers simply don't add up.'", "'Com todo o respeito, os números simplesmente não fecham.'", "With all due respect"),
                        ExampleSentence("I wouldn't exactly call that a resounding success.", "Eu não chamaria isso exatamente de um sucesso estrondoso.", "wouldn't exactly")
                    ),
                    culturalPronunciationTipPt = "Na ironia e no sarcasmo em inglês, a ENTONAÇÃO faz 80% do trabalho: uma queda lenta e arrastada ('Oh, greeeeat...') sinaliza sarcasmo, enquanto um tom curto e alegre ('Oh, great!') indica entusiasmo genuíno.",
                    exercises = listOf(
                        Exercise(
                            id = "c2_u1_l2_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Decodifique o subtexto corporativo britânico: 'That's a very brave proposal.'",
                            prompt = "Em uma reunião tensa, o diretor diz isso em tom sério:",
                            options = listOf(
                                "Ele acha a proposta arriscada demais ou fadada ao fracasso",
                                "Ele aprova imediatamente e vai dobrar o orçamento",
                                "Ele quer promovê-lo ainda hoje",
                                "Ele não entendeu o idioma da apresentação"
                            ),
                            correctAnswer = "Ele acha a proposta arriscada demais ou fadada ao fracasso",
                            explanationPt = "Na pragmática britânica, 'brave' / 'courageous' sobre uma ideia frequentemente significa 'insana/arriscada demais'.",
                            grammarRuleRef = "Subtexto e Understatement"
                        ),
                        Exercise(
                            id = "c2_u1_l2_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Qual expressão significa 'de forma irônica / sem falar totalmente sério'?",
                            prompt = "The editorial offered a ___ critique of modern hustle culture.",
                            options = listOf("tongue-in-cheek", "watertight", "straightforward", "literal"),
                            correctAnswer = "tongue-in-cheek",
                            explanationPt = "'Tongue-in-cheek' descreve humor ou ironia sutil dita com cara séria.",
                            grammarRuleRef = "Idiom C2: Tongue-in-cheek"
                        ),
                        Exercise(
                            id = "c2_u1_l2_e3",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça o comentário e identifique a figura pragmática:",
                            prompt = "O que o falante quer dizer?",
                            audioText = "Saying the server crash was slightly inconvenient is the understatement of the decade.",
                            options = listOf(
                                "Minimizar a queda do servidor como 'leve inconveniente' foi um exagero ao contrário (foi grave)",
                                "A queda do servidor realmente não importou para ninguém",
                                "O servidor nunca caiu nesta década",
                                "Foi um problema técnico minúsculo de 2 segundos"
                            ),
                            correctAnswer = "Minimizar a queda do servidor como 'leve inconveniente' foi um exagero ao contrário (foi grave)",
                            explanationPt = "'The understatement of the decade' destaca com humor que a realidade foi muito pior que as palavras usadas.",
                            grammarRuleRef = "Understatement"
                        ),
                        Exercise(
                            id = "c2_u1_l2_e4",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Conecte cada expressão pragmática ao seu sentido real:",
                            prompt = "Pragmática C2",
                            matchPairs = listOf(
                                MatchPair("Tell me about it!", "Nem me fale! (concordo muito)"),
                                MatchPair("Backhanded compliment", "Elogio com alfinetada"),
                                MatchPair("Facetious", "Sarcástico fora de hora"),
                                MatchPair("Not my cup of tea", "Não faz meu estilo")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Entender nuances emocionais e humor nativo é essencial para proficiência total.",
                            grammarRuleRef = "Expressões idiomáticas de subtexto"
                        ),
                        Exercise(
                            id = "c2_u1_l2_e5",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene a resposta atenuada: 'Eu não chamaria exatamente isso de vitória.'",
                            prompt = "Eu não chamaria exatamente isso de vitória.",
                            wordBankTokens = listOf("I", "wouldn't", "exactly", "call", "that", "a", "victory.", "utterly"),
                            correctAnswer = "I wouldn't exactly call that a victory.",
                            explanationPt = "'I wouldn't exactly...' é um understatement polido e mordaz.",
                            grammarRuleRef = "Understatement com 'wouldn't exactly'"
                        ),
                        Exercise(
                            id = "c2_u1_l2_e6",
                            type = ExerciseType.ERROR_CORRECTION,
                            instructionPt = "Escolha a interpretação pragmática correta para 'With all due respect':",
                            prompt = "Quando alguém diz 'With all due respect, that assumption is flawed', o tom é:",
                            options = listOf(
                                "Educado na forma, mas firme e direto na discordância",
                                "De concordância submissa e entusiástica",
                                "De pedido de desculpas por um atraso pessoal",
                                "Puramente informal de gíria adolescente"
                            ),
                            correctAnswer = "Educado na forma, mas firme e direto na discordância",
                            explanationPt = "'With all due respect' funciona como escudo educado antes de uma crítica contundente.",
                            grammarRuleRef = "Marcadores pragmáticos de debate"
                        ),
                        Exercise(
                            id = "c2_u1_l2_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Fale com naturalidade:",
                            prompt = "That was the understatement of the year, to be honest.",
                            audioText = "That was the understatement of the year, to be honest.",
                            correctAnswer = "That was the understatement of the year to be honest",
                            explanationPt = "Ótima cadência conversacional C2.",
                            grammarRuleRef = "Fluência idiomática"
                        ),
                        Exercise(
                            id = "c2_u1_l2_e8",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'O comentário dele foi claramente irônico.'",
                            prompt = "O comentário dele foi claramente irônico.",
                            wordBankTokens = listOf("His", "remark", "was", "clearly", "tongue-in-cheek.", "bitterly"),
                            correctAnswer = "His remark was clearly tongue-in-cheek.",
                            explanationPt = "'Tongue-in-cheek' funciona como adjetivo predicativo após 'was'.",
                            grammarRuleRef = "Uso de tongue-in-cheek"
                        )
                    )
                )
            )
        ),
        CurriculumUnit(
            id = "c2_u2",
            cefrLevel = CefrLevel.C2,
            order = 2,
            titlePt = "Expressões Literárias & Regionais",
            descriptionPt = "Arcaísmos vivos, provérbios literários e variações EUA / Reino Unido / Austrália.",
            lessons = listOf(
                Lesson(
                    id = "c2_u2_l1",
                    cefrLevel = CefrLevel.C2,
                    unitId = "c2_u2",
                    unitTitle = "Expressões Literárias & Regionais",
                    orderInUnit = 1,
                    title = "Expressões Literárias & Variações Regionais",
                    subtitle = "Alusões clássicas e contrastes US / UK / Commonwealth",
                    xpReward = 95,
                    grammarTitle = "Léxico Literário, Jurídico e Variações Regionais",
                    grammarExplanationPt = "Um falante C2 transita sem atrito entre inglês literário/editorial e variedades regionais:\n• EXPRESSÕES LITERÁRIAS & CLÁSSICAS: 'Sword of Damocles' (perigo iminente), 'Pyrrhic victory' (vitória com custo devastador), 'Catch-22' (dilema sem saída), 'Swan song' (última grande obra/despedida), 'Herculean task'.\n• VARIAÇÕES REGIONAIS SUTIS:\n  - UK: 'fortnight' (14 dias), 'queue' (fila), 'cheers' (obrigado/saúde), 'bloody' (intensificador), 'table an issue' (COLOCAR em pauta!).\n  - US: 'table an issue' (ADIAR/tirar de pauta!! — sentido oposto!), 'raincheck' (deixar para outra hora), 'ballpark figure' (estimativa aproximada).",
                    grammarTable = listOf(
                        listOf("Expressão", "Origem / Região", "Significado Real"),
                        listOf("Pyrrhic victory", "Clássica / Literária", "Vitória que custa caro demais"),
                        listOf("Catch-22", "Literatura (Joseph Heller)", "Ciclo paradoxal sem saída"),
                        listOf("Fortnight", "Reino Unido / Austrália", "Duas semanas (14 dias)"),
                        listOf("Table a motion", "UK vs US (opostos!)", "UK: discutir agora | US: adiar")
                    ),
                    portugueseComparisonPt = "O choque 'Table a proposal' entre britânicos e americanos já causou confusões famosas em reuniões da ONU e empresas multinacionais! Em Londres, 'table' = colocar na mesa para debate imediato; em Nova York, 'table' = engavetar/adiar. No nível C2 você detecta essas armadilhas regionais na hora!",
                    vocabulary = listOf(
                        VocabItem("Pyrrhic victory", "/ˈpɪrɪk ˈvɪktəri/", "Vitória de Pirro (custo alto)", "Winning the bid at zero margin was a Pyrrhic victory.", "Vencer a licitação com margem zero foi uma vitória de Pirro."),
                        VocabItem("Catch-22", "/ˌkætʃ twentiˈtuː/", "Dilema paradoxal", "Needing experience to get your first job is a Catch-22.", "Precisar de experiência para o primeiro emprego é um Catch-22."),
                        VocabItem("Swan song", "/ˈswɑːn sɔːŋ/", "Canto do cisne / Despedida", "That album was the band's swan song.", "Aquele álbum foi o canto do cisne da banda."),
                        VocabItem("Fortnight", "/ˈfɔːrtnaɪt/", "Quinzena (UK)", "We'll reconvene in a fortnight.", "Voltaremos a nos reunir em quinze dias."),
                        VocabItem("Ballpark figure", "/ˈbɔːlpɑːrk ˈfɪɡjər/", "Valor aproximado (US)", "Give me a ballpark figure for the renovation.", "Me dê um valor aproximado para a reforma.")
                    ),
                    examples = listOf(
                        ExampleSentence("It's a classic Catch-22: you can't get credit without a credit history.", "É um clássico Catch-22: não se consegue crédito sem histórico de crédito.", "Catch-22"),
                        ExampleSentence("Let's take a raincheck on dinner; I'm swamped tonight.", "Vamos deixar o jantar para outra hora; estou atolado hoje à noite.", "raincheck"),
                        ExampleSentence("The novel served as the author's poignant swan song.", "O romance serviu como a comovente obra de despedida do autor.", "swan song"),
                        ExampleSentence("Could you give us a ballpark figure before Friday?", "Poderia nos dar uma estimativa aproximada antes de sexta?", "ballpark figure"),
                        ExampleSentence("We'll be staying in Edinburgh for a fortnight.", "Ficaremos em Edimburgo por duas semanas.", "fortnight")
                    ),
                    culturalPronunciationTipPt = "Na Austrália ('Aussie English'), diminutivos terminados em '-o' ou '-ie' são marca cultural até no trabalho: 'arvo' (afternoon), 'brekkie' (breakfast), 'smoko' (intervalo), 'no worries, mate'.",
                    exercises = listOf(
                        Exercise(
                            id = "c2_u2_l1_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "O que é uma 'Pyrrhic victory'?",
                            prompt = "Escolha a definição exata:",
                            options = listOf(
                                "Uma vitória obtida a um custo tão alto que equivale a uma derrota",
                                "Uma vitória fácil e sem esforço algum",
                                "Um empate técnico em competições esportivas",
                                "Uma conquista que dura apenas duas semanas"
                            ),
                            correctAnswer = "Uma vitória obtida a um custo tão alto que equivale a uma derrota",
                            explanationPt = "Refere-se ao rei Pirro de Épiro, cujas vitórias contra Roma dizimaram seu próprio exército.",
                            grammarRuleRef = "Alusão histórica/literária C2"
                        ),
                        Exercise(
                            id = "c2_u2_l1_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Qual é o significado americano de 'Let's table this topic for now'?",
                            prompt = "Em uma reunião em Nova York:",
                            options = listOf(
                                "Vamos suspender/adiar esse assunto por enquanto",
                                "Vamos debater esse assunto com urgência agora",
                                "Vamos colocar os gráficos em uma tabela",
                                "Vamos aprovar o tópico imediatamente"
                            ),
                            correctAnswer = "Vamos suspender/adiar esse assunto por enquanto",
                            explanationPt = "Nos EUA, 'table a topic' significa deixar de lado/adiar (o oposto do uso parlamentar britânico!).",
                            grammarRuleRef = "Diferença semântica US vs UK"
                        ),
                        Exercise(
                            id = "c2_u2_l1_e3",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Conecte cada expressão regional/literária ao sentido:",
                            prompt = "Léxico C2",
                            matchPairs = listOf(
                                MatchPair("Fortnight (UK)", "Duas semanas / Quinzena"),
                                MatchPair("Ballpark figure (US)", "Estimativa aproximada"),
                                MatchPair("Catch-22", "Paradoxo sem saída"),
                                MatchPair("Swan song", "Última obra / Despedida")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Excelente repertório intercultural e literário.",
                            grammarRuleRef = "Expressões C2"
                        ),
                        Exercise(
                            id = "c2_u2_l1_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça a resposta e identifique a expressão americana:",
                            prompt = "O que o falante propôs?",
                            audioText = "I'm completely swamped today — can I take a raincheck on lunch?",
                            options = listOf(
                                "Remarcar o almoço para outro dia porque está atolado hoje",
                                "Almoçar mesmo debaixo de chuva hoje",
                                "Pedir o reembolso do restaurante",
                                "Cancelar a amizade definitivamente"
                            ),
                            correctAnswer = "Remarcar o almoço para outro dia porque está atolado hoje",
                            explanationPt = "'Take a raincheck' = adiar um convite gentilmente prometendo remarcar.",
                            grammarRuleRef = "Idiom US: Raincheck"
                        ),
                        Exercise(
                            id = "c2_u2_l1_e5",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'Precisar de experiência para conseguir experiência é um Catch-22.'",
                            prompt = "Precisar de experiência para obter experiência é um Catch-22.",
                            wordBankTokens = listOf("Needing", "experience", "to", "gain", "experience", "is", "a", "classic", "Catch-22."),
                            correctAnswer = "Needing experience to gain experience is a classic Catch-22.",
                            explanationPt = "Gerúndio como sujeito ('Needing...') + expressão literária precisa.",
                            grammarRuleRef = "Uso de Catch-22"
                        ),
                        Exercise(
                            id = "c2_u2_l1_e6",
                            type = ExerciseType.ERROR_CORRECTION,
                            instructionPt = "Corrija o uso da preposição em 'swan song' / 'fortnight':",
                            prompt = "Frase errada: 'I will return within a fortnight days.'",
                            options = listOf(
                                "I will return in a fortnight (sem 'days').",
                                "I will return on a fortnight.",
                                "I will return at a fortnight days.",
                                "A frase está correta"
                            ),
                            correctAnswer = "I will return in a fortnight (sem 'days').",
                            explanationPt = "'Fortnight' já significa 'fourteen nights' (14 dias), portanto nunca leva 'days' depois.",
                            grammarRuleRef = "Precisão lexical: Fortnight"
                        ),
                        Exercise(
                            id = "c2_u2_l1_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Pratique em voz alta:",
                            prompt = "Could you give me a rough ballpark figure?",
                            audioText = "Could you give me a rough ballpark figure?",
                            correctAnswer = "Could you give me a rough ballpark figure",
                            explanationPt = "Pronúncia natural americana.",
                            grammarRuleRef = "Ballpark figure"
                        ),
                        Exercise(
                            id = "c2_u2_l1_e8",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'Esse concerto foi o canto do cisne do maestro.'",
                            prompt = "Esse concerto foi o canto do cisne do maestro.",
                            wordBankTokens = listOf("That", "concert", "was", "the", "conductor's", "swan", "song.", "pyrrhic"),
                            correctAnswer = "That concert was the conductor's swan song.",
                            explanationPt = "'Conductor' em inglês significa 'maestro' (ou cobrador/condutor), e 'swan song' marca a despedida.",
                            grammarRuleRef = "Swan song"
                        )
                    )
                ),
                Lesson(
                    id = "c2_u2_l2",
                    cefrLevel = CefrLevel.C2,
                    unitId = "c2_u2",
                    unitTitle = "Expressões Literárias & Regionais",
                    orderInUnit = 2,
                    title = "Sutilezas Semânticas & Falsos Sinônimos",
                    subtitle = "Disinterested vs Uninterested, historic vs historical, imply vs infer",
                    xpReward = 95,
                    grammarTitle = "Precisão Semântica Quase Nativa (Pares Confusos)",
                    grammarExplanationPt = "No topo do nível C2, dominamos distinções finas que até muitos nativos misturam, mas que definem excelência jornalística e acadêmica:\n• DISINTERESTED (imparcial / sem interesse financeiro ou pessoal) vs UNINTERESTED (entediado / sem interesse).\n• IMPLY (insinuar — quem fala/escreve implica) vs INFER (deduzir — quem ouve/lê infere).\n• HISTORIC (marcante, grandioso na história) vs HISTORICAL (relativo ao passado ou à disciplina de História).\n• COMPLEMENT (completar/harmonizar) vs COMPLIMENT (elogiar).\n• AFFECT (verbo: influenciar) vs EFFECT (substantivo: resultado; ou verbo formal: 'efetivar mudanças').",
                    grammarTable = listOf(
                        listOf("Par", "Termo A", "Termo B"),
                        listOf("Disinterested / Uninterested", "Imparcial / Neutro", "Entediado / Sem interesse"),
                        listOf("Imply / Infer", "Sugerir indiretamente (emissor)", "Deduzir / Concluir (receptor)"),
                        listOf("Historic / Historical", "Memorável / Histórico", "Referente ao passado / História"),
                        listOf("Compliment / Complement", "Elogio / Elogiar", "Complemento / Harmonizar")
                    ),
                    portugueseComparisonPt = "Em português, 'desinteressado' cobre tanto 'imparcial' quanto 'sem vontade', e 'histórico' cobre os dois sentidos! Em inglês, um juiz DEVE ser 'disinterested' (imparcial), mas jamais 'uninterested' (desatento ao caso)!",
                    vocabulary = listOf(
                        VocabItem("Disinterested", "/dɪsˈɪntrəstɪd/", "Imparcial / Isento", "We need a disinterested mediator for the dispute.", "Precisamos de um mediador imparcial para a disputa."),
                        VocabItem("Infer", "/ɪnˈfɜːr/", "Inferir / Deduzir", "From her tone, I inferred she was skeptical.", "Pelo tom dela, deduzi que estava cética."),
                        VocabItem("Imply", "/ɪmˈplaɪ/", "Insinuar / Dar a entender", "Are you implying that the data was skewed?", "Você está insinuando que os dados foram distorcidos?"),
                        VocabItem("Elicit", "/ɪˈlɪsɪt/", "Extrair / Provocar (resposta)", "The question elicited a candid reply.", "A pergunta extraiu uma resposta franca."),
                        VocabItem("Illicit", "/ɪˈlɪsɪt/", "Ilícito / Ilegal", "Authorities cracked down on illicit trade.", "As autoridades reprimiram o comércio ilícito.")
                    ),
                    examples = listOf(
                        ExampleSentence("A judge must remain completely disinterested, yet deeply engaged.", "Um juiz deve permanecer totalmente imparcial, porém profundamente atento.", "disinterested"),
                        ExampleSentence("Her silence seemed to imply consent, though I inferred hesitation.", "O silêncio dela parecia insinuar consentimento, embora eu tenha deduzido hesitação.", "imply / inferred"),
                        ExampleSentence("This vintage jacket complements your boots nicely.", "Esta jaqueta vintage harmoniza muito bem com suas botas.", "complements"),
                        ExampleSentence("Signing the treaty was a historic milestone documented in historical archives.", "Assinar o tratado foi um marco histórico documentado em arquivos históricos.", "historic / historical"),
                        ExampleSentence("The new director hopes to effect lasting structural reform.", "A nova diretora espera efetivar uma reforma estrutural duradoura.", "effect (verbo)")
                    ),
                    culturalPronunciationTipPt = "'Elicit' (extrair uma reação) e 'Illicit' (ilegal) têm pronúncia quase idêntica (/ɪˈlɪsɪt/), então o contexto sintático ('elicit a response' vs 'illicit funds') é tudo!",
                    exercises = listOf(
                        Exercise(
                            id = "c2_u2_l2_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Escolha o adjetivo correto para um árbitro imparcial:",
                            prompt = "Both parties agreed to appoint a ___ arbitrator with no stake in the outcome.",
                            options = listOf("disinterested", "uninterested", "historic", "facetious"),
                            correctAnswer = "disinterested",
                            explanationPt = "'Disinterested' significa livre de interesses pessoais/financeiros (imparcial), ao contrário de 'uninterested' (entediado).",
                            grammarRuleRef = "Disinterested vs Uninterested"
                        ),
                        Exercise(
                            id = "c2_u2_l2_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Diferencie o papel de quem fala vs quem escuta:",
                            prompt = "Your email ___ that the budget was cut; should I ___ that hiring is frozen?",
                            options = listOf("implies / infer", "infers / imply", "elicits / illicit", "affects / effect"),
                            correctAnswer = "implies / infer",
                            explanationPt = "O emissor (e-mail) 'implies' (insinua/sugere); o leitor 'infers' (deduz).",
                            grammarRuleRef = "Imply (emissor) vs Infer (receptor)"
                        ),
                        Exercise(
                            id = "c2_u2_l2_e3",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Conecte cada palavra sutil ao seu significado:",
                            prompt = "Pares C2",
                            matchPairs = listOf(
                                MatchPair("Complement", "Harmonizar / Completar"),
                                MatchPair("Compliment", "Elogiar"),
                                MatchPair("Elicit", "Extrair / Despertar"),
                                MatchPair("Illicit", "Ilegal / Proibido")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Pares homófonos ou quase homófonos que exigem precisão na escrita.",
                            grammarRuleRef = "Homófonos e quase-homófonos C2"
                        ),
                        Exercise(
                            id = "c2_u2_l2_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça a frase e escolha a grafia/sentido corretos:",
                            prompt = "O que o pesquisador conseguiu?",
                            audioText = "The survey was carefully worded to elicit honest feedback from participants.",
                            options = listOf(
                                "Extrair/provocar respostas sinceras (elicit)",
                                "Proibir respostas ilegais (illicit)",
                                "Elogiar os participantes (compliment)",
                                "Ignorar o retorno dos participantes"
                            ),
                            correctAnswer = "Extrair/provocar respostas sinceras (elicit)",
                            explanationPt = "'Elicit feedback' significa obter/despertar respostas genuínas.",
                            grammarRuleRef = "Elicit (verbo)"
                        ),
                        Exercise(
                            id = "c2_u2_l2_e5",
                            type = ExerciseType.ERROR_CORRECTION,
                            instructionPt = "Corrija a confusão lexical na frase:",
                            prompt = "Frase errada: 'I received a lovely complement on my presentation, and the wine complimented the meal.'",
                            options = listOf(
                                "Inverter: 'compliment' no elogio e 'complemented' na refeição",
                                "Usar 'compliment' nos dois casos",
                                "Usar 'complement' nos dois casos",
                                "A frase está correta"
                            ),
                            correctAnswer = "Inverter: 'compliment' no elogio e 'complemented' na refeição",
                            explanationPt = "Elogio = 'compliment' (com I); harmonizar/completar = 'complement' (com E).",
                            grammarRuleRef = "Compliment vs Complement"
                        ),
                        Exercise(
                            id = "c2_u2_l2_e6",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'Foi um momento histórico na ciência.'",
                            prompt = "Foi um momento histórico (memorável) na ciência.",
                            wordBankTokens = listOf("It", "was", "a", "historic", "moment", "in", "science.", "historical"),
                            correctAnswer = "It was a historic moment in science.",
                            explanationPt = "Marco memorável que entra para a história -> 'historic' ('historical' refere-se a documentos/períodos passados).",
                            grammarRuleRef = "Historic vs Historical"
                        ),
                        Exercise(
                            id = "c2_u2_l2_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Pratique em voz alta:",
                            prompt = "From her remarks, I inferred that she was disinterested.",
                            audioText = "From her remarks, I inferred that she was disinterested.",
                            correctAnswer = "From her remarks I inferred that she was disinterested",
                            explanationPt = "Pronúncia clara de 'inferred' e 'disinterested'.",
                            grammarRuleRef = "Dicção precisa C2"
                        ),
                        Exercise(
                            id = "c2_u2_l2_e8",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'O que exatamente você está insinuando?'",
                            prompt = "O que exatamente você está insinuando?",
                            wordBankTokens = listOf("What", "exactly", "are", "you", "implying?", "inferring?"),
                            correctAnswer = "What exactly are you implying?",
                            explanationPt = "Quem fala insinua ('implying'), quem ouve deduz ('inferring').",
                            grammarRuleRef = "Imply em perguntas"
                        )
                    )
                )
            )
        ),
        CurriculumUnit(
            id = "c2_u3",
            cefrLevel = CefrLevel.C2,
            order = 3,
            titlePt = "Maestria em Phrasal Verbs Obscuros",
            descriptionPt = "Phrasal verbs raros e idiomáticos (fathom out, gloss over, pan out, shore up, bog down).",
            lessons = listOf(
                Lesson(
                    id = "c2_u3_l1",
                    cefrLevel = CefrLevel.C2,
                    unitId = "c2_u3",
                    unitTitle = "Maestria em Phrasal Verbs Obscuros",
                    orderInUnit = 1,
                    title = "Phrasal Verbs Avançados Parte 1",
                    subtitle = "Gloss over, pan out, shore up e bog down",
                    xpReward = 100,
                    grammarTitle = "Phrasal Verbs Idiomáticos de Imprensa & Estratégia",
                    grammarExplanationPt = "Mesmo alunos C1 muitas vezes travam em editoriais do *The Economist* ou conversas nativas por causa de phrasal verbs figurativos menos óbvios:\n• GLOSS OVER: Passar por cima rapidamente para disfarçar um erro ou detalhe incômodo.\n• PAN OUT: Dar certo / desenrolar-se bem no fim ('Let's see how this pans out').\n• SHORE UP: Reforçar / escorar algo vulnerável (apoio, finanças, defesas).\n• BOG DOWN (be bogged down in): Atolar-se / ficar empacado em burocracia ou minúcias.\n• IRON OUT: Alisar / resolver os últimos pequenos problemas.",
                    grammarTable = listOf(
                        listOf("Phrasal Verb", "Metáfora Original", "Sentido Figurado C2"),
                        listOf("gloss over", "dar brilho superficial", "varrer erro para debaixo do tapete"),
                        listOf("pan out", "peneirar ouro na bateia", "render resultado / dar certo"),
                        listOf("shore up", "escorar muro/barco", "fortalecer ponto frágil"),
                        listOf("bog down", "atolar no pântano", "empacar em detalhes/burocracia"),
                        listOf("iron out", "passar roupa a ferro", "aparar arestas / resolver pendências")
                    ),
                    portugueseComparisonPt = "Perceba como quase todo phrasal verb obscuro nasceu de uma imagem física concreta! Ao visualizar 'passar ferro' (iron out = alisar rugas -> resolver últimos atritos) ou 'atolar no brejo' (bog down = empacar), você nunca mais esquece o sentido.",
                    vocabulary = listOf(
                        VocabItem("Gloss over", "/ɡlɔːs ˈoʊvər/", "Minimizar / Passar pano", "The report glossed over the budget overrun.", "O relatório passou por cima do estouro de orçamento."),
                        VocabItem("Pan out", "/pæn aʊt/", "Dar certo / Desenrolar-se", "If things pan out, we'll expand in Q4.", "Se as coisas derem certo, expandiremos no Q4."),
                        VocabItem("Shore up", "/ʃɔːr ʌp/", "Reforçar / Sustentar", "They raised funds to shore up reserves.", "Levantaram fundos para reforçar as reservas."),
                        VocabItem("Bogged down", "/bɑːɡd daʊn/", "Atolado / Empacado", "Don't get bogged down in trivialities.", "Não fique atolado em trivialidades."),
                        VocabItem("Iron out", "/ˈaɪərn aʊt/", "Aparar arestas / Resolver", "We just need to iron out a few clauses.", "Só precisamos aparar algumas cláusulas.")
                    ),
                    examples = listOf(
                        ExampleSentence("The spokesperson tried to gloss over the privacy breach.", "O porta-voz tentou minimizar a violação de privacidade.", "gloss over"),
                        ExampleSentence("We still don't know how the acquisition will pan out.", "Ainda não sabemos como a aquisição vai se desenrolar.", "pan out"),
                        ExampleSentence("The central bank intervened to shore up market confidence.", "O banco central interveio para reforçar a confiança do mercado.", "shore up"),
                        ExampleSentence("Negotiations got bogged down in procedural disputes.", "As negociações empacaram em disputas processuais.", "got bogged down"),
                        ExampleSentence("Both teams met to iron out the final integration bugs.", "Ambas as equipes se reuniram para resolver os últimos bugs de integração.", "iron out")
                    ),
                    culturalPronunciationTipPt = "'Iron' em 'iron out' NÃO se pronuncia /ˈaɪrən/! A pronúncia americana padrão é /ˈaɪərn/ ('ái-ârn') e a britânica é /ˈaɪən/ ('ái-ân'), praticamente sem som de 'r' depois do 'i'.",
                    exercises = listOf(
                        Exercise(
                            id = "c2_u3_l1_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Escolha o phrasal verb para 'escorar/fortalecer algo frágil':",
                            prompt = "The firm secured new credit lines to ___ its balance sheet.",
                            options = listOf("shore up", "gloss over", "bog down", "pan out"),
                            correctAnswer = "shore up",
                            explanationPt = "'Shore up' significa reforçar ou sustentar algo vulnerável (finanças, confiança, apoio).",
                            grammarRuleRef = "Shore up = reforçar"
                        ),
                        Exercise(
                            id = "c2_u3_l1_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "O que o autor fez se ele 'glossed over' os riscos?",
                            prompt = "Identifique a crítica:",
                            options = listOf(
                                "Tratou os riscos superficialmente para disfarçá-los",
                                "Detalhou cada risco em 20 páginas",
                                "Eliminou todos os riscos técnicos",
                                "Ficou preso nos riscos sem avançar"
                            ),
                            correctAnswer = "Tratou os riscos superficialmente para disfarçá-los",
                            explanationPt = "'Gloss over' significa encobrir ou passar rápido demais sobre um ponto negativo.",
                            grammarRuleRef = "Gloss over = minimizar/encobrir"
                        ),
                        Exercise(
                            id = "c2_u3_l1_e3",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Conecte cada phrasal verb C2 ao seu sentido:",
                            prompt = "Phrasal Verbs avançados",
                            matchPairs = listOf(
                                MatchPair("Pan out", "Desenrolar-se / dar certo"),
                                MatchPair("Iron out", "Resolver últimos detalhes"),
                                MatchPair("Bogged down", "Empacado em minúcias"),
                                MatchPair("Gloss over", "Disfarçar / passar por cima")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Cinco expressões recorrentes no jornalismo internacional e em negócios.",
                            grammarRuleRef = "Semântica C2"
                        ),
                        Exercise(
                            id = "c2_u3_l1_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça a atualização de projeto:",
                            prompt = "Qual é o estado atual do acordo?",
                            audioText = "The deal is essentially done; we just need to iron out two minor details.",
                            options = listOf(
                                "Quase fechado, faltando apenas acertar dois detalhes menores",
                                "Totalmente cancelado por divergência grave",
                                "Atolado em burocracia há meses",
                                "Os detalhes foram ocultados pela equipe"
                            ),
                            correctAnswer = "Quase fechado, faltando apenas acertar dois detalhes menores",
                            explanationPt = "'Iron out minor details' significa resolver as últimas pequenas pendências.",
                            grammarRuleRef = "Iron out"
                        ),
                        Exercise(
                            id = "c2_u3_l1_e5",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'Não vamos ficar atolados em detalhes triviais.'",
                            prompt = "Não vamos ficar atolados em detalhes triviais.",
                            wordBankTokens = listOf("Let's", "not", "get", "bogged", "down", "in", "trivial", "details."),
                            correctAnswer = "Let's not get bogged down in trivial details.",
                            explanationPt = "'Get bogged down in...' indica ficar preso/atrasado por excesso de detalhes.",
                            grammarRuleRef = "Get bogged down in"
                        ),
                        Exercise(
                            id = "c2_u3_l1_e6",
                            type = ExerciseType.ERROR_CORRECTION,
                            instructionPt = "Escolha a preposição correta após 'bogged down':",
                            prompt = "Frase: 'The committee was bogged ___ by endless amendments.'",
                            options = listOf("down", "up", "over", "out"),
                            correctAnswer = "down",
                            explanationPt = "O phrasal verb fixo é 'bogged down' (puxado para baixo no atoleiro).",
                            grammarRuleRef = "Partícula fixa: bog down"
                        ),
                        Exercise(
                            id = "c2_u3_l1_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Pratique a pronúncia de 'iron out' (/ˈaɪərn aʊt/):",
                            prompt = "We will iron out those issues tomorrow morning.",
                            audioText = "We will iron out those issues tomorrow morning.",
                            correctAnswer = "We will iron out those issues tomorrow morning",
                            explanationPt = "Atenção ao som de 'iron' sem /r/ após o 'i'.",
                            grammarRuleRef = "Pronúncia de Iron out"
                        ),
                        Exercise(
                            id = "c2_u3_l1_e8",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'Veremos como essa estratégia se desenrola.'",
                            prompt = "Veremos como essa estratégia se desenrola.",
                            wordBankTokens = listOf("We'll", "see", "how", "this", "strategy", "pans", "out.", "shores"),
                            correctAnswer = "We'll see how this strategy pans out.",
                            explanationPt = "'Pans out' concorda no singular com 'this strategy'.",
                            grammarRuleRef = "Pan out"
                        )
                    )
                ),
                Lesson(
                    id = "c2_u3_l2",
                    cefrLevel = CefrLevel.C2,
                    unitId = "c2_u3",
                    unitTitle = "Maestria em Phrasal Verbs Obscuros",
                    orderInUnit = 2,
                    title = "Phrasal Verbs Obscuros Parte 2 & Síntese",
                    subtitle = "Fathom out, ferret out, tide over, chalk up to e domínio total",
                    xpReward = 100,
                    grammarTitle = "Phrasal Verbs Raros de Altíssima Proficiência",
                    grammarExplanationPt = "Para fechar o currículo C2 com maestria quase nativa, domine estas joias expressivas:\n• FATHOM OUT: Decifrar / compreender algo muito misterioso ou complexo.\n• FERRET OUT: Desenterrar / investigar até achar informação escondida (como um furão!).\n• TIDE OVER: Ajudar alguém a atravessar um período temporário de aperto ('This loan will tide us over until Friday').\n• CHALK UP TO: Atribuir um erro ou resultado a uma causa ('Let's chalk it up to experience').\n• ZERO IN ON: Focar com precisão cirúrgica em um alvo ou problema.",
                    grammarTable = listOf(
                        listOf("Phrasal Verb", "Sentido Exato", "Exemplo"),
                        listOf("fathom out", "decifrar / entender a fundo", "I can't fathom out why it crashed."),
                        listOf("ferret out", "desenterrar info oculta", "Journalists ferreted out the memo."),
                        listOf("tide (sb) over", "quebrar o galho temporariamente", "Grab a snack to tide you over till dinner."),
                        listOf("chalk (sth) up to", "atribuir a (experiência/sorte)", "She chalked the slip-up up to fatigue."),
                        listOf("zero in on", "focar diretamente em", "Let's zero in on the core bottleneck.")
                    ),
                    portugueseComparisonPt = "Repare que 'tide over' leva a PESSOA no meio ('tide ME over', 'tide US over' = ajudar a aguentar até...), e 'chalk up to' significa literalmente 'anotar com giz na conta de...' ('chalk it up to experience' = colocar na conta da experiência / aprender com o erro).",
                    vocabulary = listOf(
                        VocabItem("Fathom out", "/ˈfæðəm aʊt/", "Decifrar / Compreender", "Experts struggled to fathom out the anomaly.", "Especialistas tiveram dificuldade para decifrar a anomalia."),
                        VocabItem("Ferret out", "/ˈferɪt aʊt/", "Descobrir investigando", "She ferreted out the missing clause.", "Ela desenterrou a cláusula faltante."),
                        VocabItem("Tide over", "/taɪd ˈoʊvər/", "Sustentar temporariamente", "Here's an apple to tide you over until lunch.", "Aqui está uma maçã para segurar a fome até o almoço."),
                        VocabItem("Chalk up to", "/tʃɔːk ʌp tuː/", "Atribuir a", "We can chalk that blunder up to exhaustion.", "Podemos atribuir aquele deslize à exaustão."),
                        VocabItem("Zero in on", "/ˈzɪroʊ ɪn ɑːn/", "Mirar / Focar exatamente em", "Let's zero in on the decisive factor.", "Vamos focar no fator decisivo.")
                    ),
                    examples = listOf(
                        ExampleSentence("For the life of me, I cannot fathom out his motives.", "Nem que me paguem consigo decifrar os motivos dele.", "fathom out"),
                        ExampleSentence("Investigative reporters managed to ferret out the buried records.", "Repórteres investigativos conseguiram desenterrar os registros ocultos.", "ferret out"),
                        ExampleSentence("This emergency fund will tide the startup over until Series A.", "Esse fundo emergencial sustentará a startup até a Série A.", "tide ... over"),
                        ExampleSentence("Don't dwell on the error — chalk it up to experience.", "Não fique remoendo o erro — coloque na conta da experiência.", "chalk it up to"),
                        ExampleSentence("The diagnostic tool quickly zeroed in on the memory leak.", "A ferramenta de diagnóstico mirou rapidamente no vazamento de memória.", "zeroed in on")
                    ),
                    culturalPronunciationTipPt = "Parabéns por chegar ao nível C2! Um segredo final de fluência nativa: o ritmo do inglês é 'stress-timed' (guiado pelas sílabas tônicas), enquanto o português é mais 'syllable-timed'. Reduzir vogais átonas com o som schwa (/ə/) em palavras funcionais ('to', 'for', 'of', 'that') é o que faz sua fala soar verdadeiramente orgânica!",
                    exercises = listOf(
                        Exercise(
                            id = "c2_u3_l2_e1",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Qual phrasal verb significa 'ajudar a aguentar temporariamente até algo chegar'?",
                            prompt = "Can I lend you $50 to ___ until payday?",
                            options = listOf("tide you over", "chalk you up", "ferret you out", "fathom you out"),
                            correctAnswer = "tide you over",
                            explanationPt = "'Tide someone over' significa ajudar temporariamente a atravessar uma falta de dinheiro, comida ou recurso.",
                            grammarRuleRef = "Tide (someone) over"
                        ),
                        Exercise(
                            id = "c2_u3_l2_e2",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            instructionPt = "Complete a expressão idiomática de aprendizado:",
                            prompt = "Everybody makes rookie mistakes; just ___ experience and move on.",
                            options = listOf("chalk it up to", "zero it in on", "tide it over", "gloss it over"),
                            correctAnswer = "chalk it up to",
                            explanationPt = "'Chalk it up to experience' significa encarar o erro como aprendizado.",
                            grammarRuleRef = "Chalk it up to experience"
                        ),
                        Exercise(
                            id = "c2_u3_l2_e3",
                            type = ExerciseType.MATCH_PAIRS,
                            instructionPt = "Conecte os phrasal verbs raros às definições:",
                            prompt = "Maestria C2",
                            matchPairs = listOf(
                                MatchPair("Fathom out", "Decifrar algo complexo"),
                                MatchPair("Ferret out", "Investigar até desenterrar"),
                                MatchPair("Zero in on", "Focar com precisão"),
                                MatchPair("Chalk up to", "Atribuir a uma causa")
                            ),
                            correctAnswer = "4/4",
                            explanationPt = "Repertório completo de nível C2!",
                            grammarRuleRef = "Phrasal verbs de maestria"
                        ),
                        Exercise(
                            id = "c2_u3_l2_e4",
                            type = ExerciseType.LISTENING,
                            instructionPt = "Ouça a frase e identifique o sentido:",
                            prompt = "O que o auditor conseguiu fazer?",
                            audioText = "After hours of digging, she finally ferreted out the root discrepancy.",
                            options = listOf(
                                "Investigou fundo até descobrir a discrepância oculta",
                                "Ignorou a discrepância por falta de tempo",
                                "Criou uma nova discrepância nos registros",
                                "Pediu mais prazo até o próximo mês"
                            ),
                            correctAnswer = "Investigou fundo até descobrir a discrepância oculta",
                            explanationPt = "'Ferret out' transmite busca persistente até achar algo escondido.",
                            grammarRuleRef = "Ferret out"
                        ),
                        Exercise(
                            id = "c2_u3_l2_e5",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Ordene: 'Vamos focar diretamente na causa principal.'",
                            prompt = "Vamos focar diretamente na causa principal.",
                            wordBankTokens = listOf("Let's", "zero", "in", "on", "the", "main", "cause.", "out"),
                            correctAnswer = "Let's zero in on the main cause.",
                            explanationPt = "'Zero in on' usa as duas partículas 'in' + 'on'.",
                            grammarRuleRef = "Zero in on"
                        ),
                        Exercise(
                            id = "c2_u3_l2_e6",
                            type = ExerciseType.ERROR_CORRECTION,
                            instructionPt = "Corrija a posição do pronome em 'tide over':",
                            prompt = "Frase errada: 'Have a sandwich to tide over you until dinner.'",
                            options = listOf(
                                "Have a sandwich to tide you over until dinner.",
                                "Have a sandwich to tide over to you until dinner.",
                                "Have a sandwich to tide up you until dinner.",
                                "A frase está correta"
                            ),
                            correctAnswer = "Have a sandwich to tide you over until dinner.",
                            explanationPt = "'Tide over' é separável e exige o pronome objeto ('you') no meio.",
                            grammarRuleRef = "Tide + pronome + over"
                        ),
                        Exercise(
                            id = "c2_u3_l2_e7",
                            type = ExerciseType.SPEAKING,
                            instructionPt = "Fale com ritmo fluido e natural:",
                            prompt = "I cannot fathom out why they overlooked that clue.",
                            audioText = "I cannot fathom out why they overlooked that clue.",
                            correctAnswer = "I cannot fathom out why they overlooked that clue",
                            explanationPt = "Domínio sonoro perfeito do 'th' em 'fathom' (/ˈfæðəm/).",
                            grammarRuleRef = "Pronúncia de Fathom"
                        ),
                        Exercise(
                            id = "c2_u3_l2_e8",
                            type = ExerciseType.WORD_BANK,
                            instructionPt = "Monte: 'Ela atribuiu o atraso ao trânsito intenso.'",
                            prompt = "Ela atribuiu o atraso ao trânsito intenso.",
                            wordBankTokens = listOf("She", "chalked", "the", "delay", "up", "to", "heavy", "traffic."),
                            correctAnswer = "She chalked the delay up to heavy traffic.",
                            explanationPt = "'Chalk [algo] up to [causa]' fecha nosso curso com precisão idiomática C2!",
                            grammarRuleRef = "Chalk X up to Y"
                        )
                    )
                )
            )
        )
    )
}

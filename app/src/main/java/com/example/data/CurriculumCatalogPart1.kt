package com.example.data

import com.example.model.CefrLevel
import com.example.model.LessonBlueprint
import com.example.model.ModuleBlueprint

internal object CurriculumCatalogPart1 {

    private data class ModuleSeed(
        val titlePt: String,
        val descriptionPt: String,
        val lessons: List<Pair<String, String>> // Pair(Title, GrammarFocusPt)
    )

    private fun buildLevelModules(
        level: CefrLevel,
        seeds: List<ModuleSeed>,
        preloadedIds: Map<Int, String>
    ): List<ModuleBlueprint> {
        val wordsPerLesson = (level.wordGoal / 200).coerceAtLeast(5)
        val remainder = level.wordGoal - (wordsPerLesson * 200)
        return seeds.mapIndexed { modIdx, seed ->
            val modNum = modIdx + 1
            val lessons = seed.lessons.mapIndexed { lIdx, (title, focus) ->
                val lInMod = lIdx + 1
                val lInLevel = (modIdx * 10) + lInMod
                val bonusWord = if (lInLevel <= remainder) 1 else 0
                val preId = preloadedIds[lInLevel]
                LessonBlueprint(
                    id = preId ?: "${level.code.lowercase()}_m${modNum}_l${lInMod}",
                    cefrLevel = level,
                    moduleNumber = modNum,
                    lessonNumberInModule = lInMod,
                    lessonNumberInLevel = lInLevel,
                    moduleTitlePt = seed.titlePt,
                    title = title,
                    grammarFocusPt = focus,
                    wordsRewardCount = wordsPerLesson + bonusWord,
                    preloadedLessonId = preId
                )
            }
            ModuleBlueprint(
                id = "${level.code.lowercase()}_mod_$modNum",
                cefrLevel = level,
                moduleNumber = modNum,
                titlePt = seed.titlePt,
                descriptionPt = seed.descriptionPt,
                lessons = lessons
            )
        }
    }

    val a1Modules: List<ModuleBlueprint> by lazy {
        buildLevelModules(
            level = CefrLevel.A1,
            preloadedIds = mapOf(
                1 to "a1_u1_l1",
                2 to "a1_u1_l2",
                3 to "a1_u2_l1",
                4 to "a1_u2_l2",
                5 to "a1_u3_l1",
                6 to "a1_u3_l2"
            ),
            seeds = listOf(
                ModuleSeed(
                    "Módulo 1: Primeiros Passos & Verbo To Be",
                    "Saudações, pronomes pessoais, Verbo To Be e frases essenciais de sobrevivência.",
                    listOf(
                        "Verbo To Be: Afirmativa e Identidade" to "Pronomes pessoais + am/is/are e contrações",
                        "Verbo To Be: Negativa e Perguntas" to "Am not / isn't / aren't e inversão interrogativa",
                        "Rotinas com Simple Present (I/You/We/They)" to "Verbos de rotina no presente e do/don't",
                        "Simple Present na 3ª Pessoa (He/She/It)" to "Regras de -s/-es/-ies e auxiliar does/doesn't",
                        "Artigos Definidos e Indefinidos (A/An/The)" to "Uso de a/an por som e omissão do the antes de nomes",
                        "Preposições de Tempo e Lugar (In/On/At)" to "In, on e at para horários, dias, meses e cidades",
                        "Alfabeto e Soletração em Inglês" to "Pronúncia das letras A–Z e soletração de nomes",
                        "Números de 0 a 100 e Idade" to "Cardinais, dezenas e 'I am X years old' (sem have)",
                        "Países, Nacionalidades e Idiomas" to "Where are you from? + adjetivos pátrios",
                        "Revisão Comunicativa: Apresentação Completa" to "Diálogo de apresentação pessoal e revisão do Módulo 1"
                    )
                ),
                ModuleSeed(
                    "Módulo 2: Sons do Inglês & Pronúncia Base",
                    "Vogais curtas e longas, o temido TH, R retroflexo e ritmo básico.",
                    listOf(
                        "Vogais Curtas vs. Longas (/ɪ/ vs /iː/)" to "Diferença entre ship/sheep e live/leave",
                        "O Som do TH Surdo e Sonoro (/θ/ e /ð/)" to "Think, three, this e that com posição da língua",
                        "O R Americano e H Aspirado" to "Diferença entre hat/rat e R retroflexo",
                        "Plurais Regulares e Irregulares" to "Regras de -s/-es/-ies e plurais man/men, child/children",
                        "Demonstrativos: This, That, These, Those" to "Distância física no singular e plural",
                        "Possessivos Básicos (My, Your, His, Her)" to "Adjetivos possessivos e concordância com o possuidor",
                        "Genitivo Saxão ('s): Posse no Inglês" to "Maria's book vs. the dog's name",
                        "Perguntas com What, Who e Where" to "Estrutura Wh- + to be para informações básicas",
                        "Entonação em Perguntas Sim/Não e Wh-" to "Subida e descida melódica natural",
                        "Prática Fonética: Lendo Placas e Avisos" to "Decodificação de sinais públicos comuns"
                    )
                ),
                ModuleSeed(
                    "Módulo 3: Família, Pessoas & Descrições",
                    "Membros da família, adjetivos físicos, personalidade e posse.",
                    listOf(
                        "Membros da Família Próxima" to "Parents, siblings, cousins e armadilhas com 'parents'",
                        "Estado Civil e Relacionamentos" to "Married, single, boyfriend/girlfriend e verbo to be",
                        "Aparência Física com Have/Has e To Be" to "Tall/short vs. have brown eyes",
                        "Traços de Personalidade Comuns" to "Friendly, funny, shy, hardworking e ordem do adjetivo",
                        "Adjetivos antes do Substantivo" to "Invariabilidade de gênero e número (a big house / two big houses)",
                        "Verbo Have (Ter) no Presente" to "Have/has e negativa com don't/doesn't have",
                        "Advérbios de Intensidade (Very, Really, So)" to "Ênfase em qualidades e sentimentos",
                        "Perguntando Como Alguém É (What is she like?)" to "Contraste What does she look like? vs. What is she like?",
                        "Apresentando Amigos e Colegas" to "This is my friend... + Nice to meet you",
                        "Projeto Oral: Descrevendo Minha Família" to "Texto coeso integrando posse, adjetivos e rotina"
                    )
                ),
                ModuleSeed(
                    "Módulo 4: Casa, Objetos & Localização",
                    "Cômodos da casa, móveis, There is/There are e preposições espaciais.",
                    listOf(
                        "Cômodos da Casa e Apartamento" to "Kitchen, bedroom, bathroom, living room",
                        "Móveis e Eletrodomésticos Essenciais" to "Sofa, fridge, stove, desk, wardrobe",
                        "There is / There are (Existência)" to "Substituindo o 'tem' impessoal do português",
                        "There isn't / Are there? e Some/Any" to "Frases afirmativas, negativas e perguntas com there be",
                        "Preposições Espaciais: Under, Next to, Behind" to "Localizando objetos pela casa",
                        "Between, In front of, Across from" to "Pontos de referência internos e externos",
                        "Objetos Pessoais e Materiais" to "Keys, wallet, glasses (sempre plural), backpack",
                        "Cores e Tamanhos em Objetos" to "Combinação natural de cor + objeto",
                        "Descrevendo seu Quarto ou Escritório" to "Construção de parágrafo espacial",
                        "Resolvendo Problemas Domésticos Simples" to "The wifi isn't working / Where is the key?"
                    )
                ),
                ModuleSeed(
                    "Módulo 5: Rotina Diária, Horas & Calendário",
                    "Dizer as horas, dias da semana, meses, estações e frequência.",
                    listOf(
                        "Que Horas São? (O'clock, Half past, Quarter)" to "Formas americana e britânica de dizer as horas",
                        "Dias da Semana e Fins de Semana" to "Monday to Sunday + preposição ON",
                        "Meses, Datas e Números Ordinais" to "1st, 2nd, 3rd e formato de datas em inglês",
                        "Partes do Dia e Saudações Temporais" to "In the morning/afternoon/evening vs. at night",
                        "Rotina Matinal: Acordar até Sair de Casa" to "Wake up, get up, brush my teeth, take a shower",
                        "Rotina de Trabalho e Estudos" to "Go to work, have lunch, finish work, study",
                        "Advérbios de Frequência (Always a Never)" to "Posição antes do verbo principal e depois do to be",
                        "Expressões com Every e Once/Twice" to "Every day, twice a week, How often...?",
                        "Perguntas de Rotina com Do/Does + Wh-" to "What time do you wake up?",
                        "Diálogo Completo: Combinando Horários" to "Let's meet at 3 p.m. on Tuesday"
                    )
                ),
                ModuleSeed(
                    "Módulo 6: Comida, Bebida & Restaurantes",
                    "Refeições, pedidos educados, gostos e cardápios.",
                    listOf(
                        "Café da Manhã e Padaria" to "Coffee, bread, toast, eggs, juice, milk",
                        "Almoço, Jantar e Pratos Principais" to "Rice, beans, chicken, beef, salad, soup",
                        "Frutas, Legumes e Sobremesas" to "Vocabulário alimentar e plurais comuns",
                        "Like, Love, Hate + Substantivos e -ing" to "I like coffee / I love cooking",
                        "Pedindo com Educação: I'd like / Can I have" to "Substituindo 'I want' por formas educadas",
                        "No Restaurante: Mesa, Cardápio e Conta" to "Table for two, the menu, the check/bill",
                        "Restrições Alimentares e Alergias" to "Vegetarian, no sugar, allergic to nuts",
                        "Sabores e Temperaturas dos Alimentos" to "Hot, cold, sweet, salty, spicy, delicious",
                        "No Café: Tamanhos e Adicionais" to "Small/medium/large, to stay or to go",
                        "Roleplay Integrado: Jantando Fora" to "Da recepção até o pagamento da gorjeta"
                    )
                ),
                ModuleSeed(
                    "Módulo 7: Compras, Dinheiro & Preços",
                    "Roupas, cores, números grandes, preços e tamanhos em lojas.",
                    listOf(
                        "Roupas e Acessórios do Dia a Dia" to "Shirt, pants, jeans, shoes, jacket, dress",
                        "Números de 100 a 10.000 e Moedas" to "Dollars, cents, pounds e leitura de preços",
                        "Quanto Custa? (How much is / are)" to "Singular vs. plural (How much are these shoes?)",
                        "Experimentando Roupas e Tamanhos" to "Small/medium/large, fitting room, try on",
                        "Pronome One/Ones para Evitar Repetição" to "The blue one / the black ones",
                        "Formas de Pagamento no Caixa" to "Cash, credit card, debit card, receipt",
                        "No Supermercado: Embalagens e Seções" to "A bottle of water, a box of cereal, aisle",
                        "Adjetivos de Compra: Cheap, Expensive, On sale" to "Comparando preços de forma simples",
                        "Trocando ou Devolvendo um Produto" to "Too big, too small, doesn't fit",
                        "Simulação em Loja de Departamentos" to "Atendimento completo do provador ao caixa"
                    )
                ),
                ModuleSeed(
                    "Módulo 8: Cidade, Transporte & Direções",
                    "Lugares urbanos, meios de transporte e imperativo para direções.",
                    listOf(
                        "Lugares da Cidade" to "Bank, pharmacy, hospital, supermarket, park, station",
                        "Meios de Transporte e Preposição By" to "By bus, by train, by subway vs. on foot",
                        "Pedindo Informações na Rua" to "Excuse me, how do I get to...? / Is there a... near here?",
                        "Imperativo para Dar Direções" to "Turn left, turn right, go straight ahead",
                        "Sinais de Trânsito e Cruzamentos" to "Traffic light, corner, block, crosswalk",
                        "No Ônibus e no Metrô: Bilhetes e Paradas" to "Ticket, next stop, transfer, get on/off",
                        "No Táxi e Carro de Aplicativo" to "Drop me off here, keep the change, address",
                        "Distância e Tempo de Deslocamento" to "How far is it? / It takes 10 minutes",
                        "Descrevendo seu Bairro" to "My neighborhood is quiet/busy and safe",
                        "Missão Urbana: Chegando ao Museu" to "Seguindo instruções passo a passo em áudio"
                    )
                ),
                ModuleSeed(
                    "Módulo 9: Tempo Livre, Esportes & Hobbies",
                    "Lazer, uso de Can para habilidades, música, cinema e lazer.",
                    listOf(
                        "Hobbies e Atividades de Fim de Semana" to "Read books, watch movies, hang out, play games",
                        "Esportes: Play vs. Go vs. Do" to "Play soccer, go swimming, do yoga",
                        "Modal Can (Habilidade e Possibilidade)" to "Can / Can't + verbo na forma base sem 'to'",
                        "Perguntando Habilidades (Can you...?)" to "Respostas curtas Yes, I can / No, I can't",
                        "Instrumentos Musicais e Gêneros" to "Play the guitar, rock, pop, jazz",
                        "Filmes, Séries e Entretenimento" to "Comedy, action, drama, subtitles, dubbed",
                        "Convidando Amigos para Sair" to "Do you want to...? / Let's go to...",
                        "Aceitando e Recusando Convites com Educação" to "Sure, sounds great! / I'm sorry, I can't",
                        "Redes Sociais e Tecnologia Básica" to "Post a photo, send a message, download an app",
                        "Entrevista: O Que Você Gosta de Fazer?" to "Combinando can, like + -ing e frequência"
                    )
                ),
                ModuleSeed(
                    "Módulo 10: Clima, Natureza & Estações",
                    "Previsão do tempo, temperaturas, paisagens e roupas adequadas.",
                    listOf(
                        "As Quatro Estações do Ano" to "Spring, summer, fall/autumn, winter",
                        "Condições Climáticas com It's" to "It's sunny, rainy, cloudy, windy, snowing",
                        "Temperatura: Cold, Cool, Warm, Hot" to "Conversão prática Fahrenheit vs. Celsius",
                        "O Que Vestir em Cada Clima" to "Wear a coat, bring an umbrella, sunglasses",
                        "Paisagens Naturais: Praia, Montanha, Floresta" to "Beach, ocean, mountain, river, lake",
                        "Animais Domésticos e Selvagens" to "Pet, dog, cat, bird, lion, bear",
                        "Falando Sobre o Clima (Small Talk)" to "Nice weather today, isn't it?",
                        "Previsão do Tempo para Amanhã" to "Tomorrow will be warm / It's going to rain",
                        "Atividades ao Ar Livre" to "Go hiking, go to the beach, have a picnic",
                        "Boletim Meteorológico Simplificado" to "Compreensão auditiva de previsões do tempo"
                    )
                ),
                ModuleSeed(
                    "Módulo 11: Trabalho, Profissões & Escola",
                    "Ocupações, local de trabalho, matérias escolares e rotina profissional.",
                    listOf(
                        "Profissões Comuns (Sempre com A/An)" to "I am a teacher / She is an engineer",
                        "Locais de Trabalho" to "In an office, at a hospital, at home, in a store",
                        "Ferramentas e Objetos de Escritório" to "Laptop, printer, notebook, pen, desk",
                        "Matérias Escolares e Faculdade" to "Math, history, science, business, engineering",
                        "Perguntando o Que Alguém Faz" to "What do you do? (sem confundir com 'What are you doing?')",
                        "Verbos de Ação no Trabalho" to "Write emails, attend meetings, answer calls",
                        "Colegas, Chefes e Clientes" to "Coworker, manager, client, team",
                        "Horário de Expediente e Pausas" to "From 9 to 5, lunch break, day off",
                        "Descrevendo seu Trabalho Ideal" to "Good salary, flexible hours, friendly team",
                        "Networking Inicial em Inglês" to "Apresentando carreira em 4 frases claras"
                    )
                ),
                ModuleSeed(
                    "Módulo 12: Ações Agora (Present Continuous)",
                    "O que está acontecendo neste exato momento e contraste com o presente simples.",
                    listOf(
                        "Estrutura do Present Continuous" to "Sujeito + am/is/are + verbo-ing",
                        "Regras Ortográficas do -ing" to "Make -> making, sit -> sitting, die -> dying",
                        "Negativa e Perguntas no Present Continuous" to "Isn't working / Are you studying?",
                        "Simple Present vs. Present Continuous" to "Hábito diário (every day) vs. agora (right now)",
                        "Verbos Estáticos que Não Usam -ing" to "Know, want, love, understand, need",
                        "Descrevendo Fotos e Cenas" to "In this photo, a man is walking...",
                        "Falando ao Telefone: O Que Você Está Fazendo?" to "I'm driving / I'm having dinner",
                        "Usando Present Continuous para Planos Próximos" to "I'm meeting Ana tonight",
                        "Roupas que Alguém Está Usando Agora" to "She is wearing a red dress",
                        "Narração ao Vivo de Uma Cena Urbana" to "Integrando there is/are e verbos com -ing"
                    )
                ),
                ModuleSeed(
                    "Módulo 13: Corpo Humano, Saúde & Farmácia",
                    "Partes do corpo, sintomas básicos e atendimento médico simples.",
                    listOf(
                        "Partes do Corpo (Cabeça ao Tronco)" to "Head, eyes, ears, nose, mouth, neck, back",
                        "Braços, Pernas, Mãos e Pés" to "Arm, hand, finger, leg, knee, foot/feet",
                        "Sintomas e Dores com Have" to "I have a headache / stomachache / fever",
                        "Verbo Hurt (Doer)" to "My back hurts / My feet hurt",
                        "Sentimentos e Estados Físicos" to "Tired, hungry, thirsty, sick, dizzy",
                        "Na Farmácia: Remédios Comuns" to "Painkiller, cough syrup, band-aid, prescription",
                        "Imperativo para Conselhos de Saúde" to "Drink water, get some rest, take this pill",
                        "Marcando uma Consulta Médica" to "Make an appointment, doctor's office, symptoms",
                        "Hábitos Saudáveis Básicos" to "Eat vegetables, sleep 8 hours, exercise",
                        "Simulação: Consulta de Emergência Básica" to "Explicando sintomas claramente em inglês"
                    )
                ),
                ModuleSeed(
                    "Módulo 14: Pronomes Objeto & Conectores Básicos",
                    "Me, you, him, her, us, them e ligando ideias com and, but, because, so.",
                    listOf(
                        "Pronomes Sujeito vs. Pronomes Objeto" to "I call him / He calls me (nunca 'Call he')",
                        "Usando Pronomes Após Preposições" to "For me, with her, to them, about us",
                        "Verbos com Dois Objetos (Give/Send/Tell)" to "Give me the book / Send it to me",
                        "Conector And e Too/Also" to "Adição de ideias de forma natural",
                        "Conector But para Contraste" to "I like tea, but I prefer coffee",
                        "Because (Porque) vs. So (Então)" to "Relação clara de causa e consequência",
                        "Or (Ou) para Alternativas e Negativas" to "Tea or coffee? / I don't like tea or coffee",
                        "First, Then, After that, Finally" to "Sequenciando histórias curtas",
                        "Pontuação e Ordem das Frases Curtas" to "Evitando o sujeito oculto do português ('It is good!')",
                        "Redação Guiada: Meu Dia Perfeito" to "Parágrafo conectado usando and, but, because, so"
                    )
                ),
                ModuleSeed(
                    "Módulo 15: Passado do Verbo To Be (Was / Were)",
                    "Falando de onde você estava, como era e eventos passados simples.",
                    listOf(
                        "Was e Were na Afirmativa" to "I/he/she/it was vs. you/we/they were",
                        "Wasn't e Weren't na Negativa" to "Contrações e erros comuns de tradução",
                        "Perguntas com Was/Were e Short Answers" to "Were you at home? Yes, I was",
                        "There was / There were (Havia / Tinha)" to "Passado impessoal em narrativas",
                        "Expressões de Tempo Passado" to "Yesterday, last night, last week, two days ago",
                        "Onde Você Nasceu? (Was Born)" to "I was born in Brazil (nunca 'I born')",
                        "Descrevendo Lugares no Passado" to "The hotel was clean, but the room was small",
                        "Como Estava o Clima e a Comida?" to "The food was amazing / It was sunny",
                        "Mini-Biografias de Pessoas Famosas" to "Reading simples com was/were",
                        "Conversa: Como Foi Seu Fim de Semana?" to "Diálogo completo com was/were"
                    )
                ),
                ModuleSeed(
                    "Módulo 16: Primeiros Passos no Simple Past",
                    "Verbos regulares (-ed), pronúncia do -ed e os 20 verbos irregulares vitais.",
                    listOf(
                        "Simple Past Regular (+ -ed)" to "Worked, played, studied, stopped",
                        "Os 3 Sons do -ed (/t/, /d/, /ɪd/)" to "Pronúncia correta sem adicionar sílaba extra",
                        "Auxiliar Did e Didn't (Fim do Sofrimento!)" to "Did you go? / I didn't see",
                        "Verbos Irregulares Essenciais Parte 1" to "Go-went, have-had, do-did, make-made, get-got",
                        "Verbos Irregulares Essenciais Parte 2" to "Eat-ate, drink-drank, see-saw, buy-bought, come-came",
                        "Perguntas Wh- no Passado" to "Where did you go? What did you buy?",
                        "Misturando Was/Were e Did" to "Por que 'Did you was?' está errado",
                        "Contando o Que Você Fez Ontem" to "Sequência cronológica de 5 ações",
                        "Ouvindo Histórias Curtas no Passado" to "Treino de Listening focado em verbos passados",
                        "Diálogo: Minhas Últimas Férias" to "Perguntando e respondendo sobre uma viagem"
                    )
                ),
                ModuleSeed(
                    "Módulo 17: Aeroporto, Hotel & Viagem A1",
                    "Sobrevivência internacional no embarque, imigração e check-in.",
                    listOf(
                        "No Aeroporto: Check-in e Bagagem" to "Boarding pass, suitcase, carry-on, gate",
                        "Passando pela Segurança e Raio-X" to "Take off your shoes, liquids, belt, laptop",
                        "Imigração: Perguntas Mais Comuns" to "Purpose of visit, how long, where are you staying",
                        "Check-in no Hotel" to "I have a reservation under..., key card, breakfast included",
                        "Resolvendo Problemas no Quarto" to "No hot water, noisy room, extra towel",
                        "Pedindo Ajuda com Wi-Fi e Mapa" to "What's the Wi-Fi password?",
                        "Check-out e Guarda-Volumes" to "Can I leave my bags here?",
                        "Fazendo Compras no Duty Free" to "Preços, presentes e embalagens",
                        "Emergências de Viagem: Perdi Meu Passaporte" to "Lost luggage, police report, embassy",
                        "Roleplay Completo: Chegando a Nova York" to "Imigração + táxi + recepção de hotel"
                    )
                ),
                ModuleSeed(
                    "Módulo 18: Contáveis, Incontáveis & Quantidade",
                    "A/an, some, any, much, many, a lot of e medidas de cozinha.",
                    listOf(
                        "Substantivos Contáveis vs. Incontáveis" to "Por que water, money, time e information não têm plural",
                        "Some vs. Any em Afirmativas e Perguntas" to "Exceção para ofertas/pedidos (Would you like some...?)",
                        "How many vs. How much" to "Perguntando quantidade de itens e líquidos/dinheiro",
                        "A lot of, Many e Much" to "Uso natural em afirmativas e negativas",
                        "Recipientes e Medidas" to "A cup of, a glass of, a slice of, a bottle of",
                        "No e None para Negativa Limpa" to "There is no milk left",
                        "Fazendo Lista de Compras em Inglês" to "Vocabulário de cozinha e quantidades",
                        "Falsos Contáveis para Brasileiros" to "Bread, news, advice, homework, luggage",
                        "Perguntando Ingredientes de um Prato" to "Does it have any nuts?",
                        "Diálogo: Preparando um Jantar com Amigos" to "Checando o que há na geladeira"
                    )
                ),
                ModuleSeed(
                    "Módulo 19: Futuros Imediatos & Pedidos Educados",
                    "Going to para planos próximos, Would like, May I e cortesias sociais.",
                    listOf(
                        "Planos Imediatos com Be Going To" to "I'm going to study tonight / Are you going to travel?",
                        "Going to (Vou) no Inglês Falado (Gonna)" to "Reconhecimento auditivo de 'gonna'",
                        "Pedidos Educados com Could e Would" to "Could you help me? / Would you like water?",
                        "Pedindo Permissão com Can I / May I" to "May I sit here? / Can I open the window?",
                        "Desculpas e Agradecimentos Naturais" to "Excuse me vs. Sorry / You're welcome / No problem",
                        "Promessas Rápidas com I'll" to "I'll call you later / I'll check",
                        "Fazendo Planos para o Próximo Fim de Semana" to "Perguntando planos e combinando passeios",
                        "E-mail e Mensagens Curtas Informais" to "Hi João, are you free on Friday?",
                        "Revisão Geral das Estruturas A1" to "To be, Simple Present, Continuous, Was/Were, Simple Past",
                        "Simulação Social Completa" to "Encontro com falante nativo do início ao fim"
                    )
                ),
                ModuleSeed(
                    "Módulo 20: Consolidação & Pré-Certificação A1",
                    "Revisão intensiva das 1.000 palavras A1 e simulado preparatório para o Exame Oficial.",
                    listOf(
                        "Check-up Gramatical A1: Presentes e Auxiliares" to "To Be, Do/Does e Present Continuous sem erros",
                        "Check-up Gramatical A1: Passado e Preposições" to "Was/Were, Did e In/On/At",
                        "Vocabulário A1: Casa, Família e Cidade" to "Revisão ativa de 250 termos essenciais",
                        "Vocabulário A1: Comida, Compras e Viagem" to "Revisão ativa de 250 termos de sobrevivência",
                        "Armadilhas Brasileiras A1 (Top 15 Erros)" to "Have age, omitir 'it', 'for' vs. 'to', falsos cognatos",
                        "Treino Intensivo de Listening A1" to "Diálogos rápidos e lentos de sobrevivência",
                        "Leitura de E-mails, Cartazes e Cardápios" to "Interpretação objetiva nível A1",
                        "Produção Escrita A1: Apresentação e Rotina" to "Escrevendo parágrafos claros de 50+ palavras",
                        "Simulado Oral: Entrevista Pessoal A1" to "Respondendo 6 perguntas clássicas de certificação",
                        "Simulado Final Preparatório A1 -> A2" to "Revisão geral antes do Exame Oficial de Bloqueio"
                    )
                )
            )
        )
    }

    val a2Modules: List<ModuleBlueprint> by lazy {
        buildLevelModules(
            level = CefrLevel.A2,
            preloadedIds = mapOf(
                1 to "a2_u1_l1",
                2 to "a2_u1_l2",
                3 to "a2_u2_l1",
                4 to "a2_u2_l2",
                5 to "a2_u3_l1",
                6 to "a2_u3_l2"
            ),
            seeds = listOf(
                ModuleSeed(
                    "Módulo 1: Passado Simples Completo & Futuro",
                    "Consolidação de verbos irregulares e contraste Will vs. Going to.",
                    listOf(
                        "Simple Past: Verbos Regulares e -ed" to "Revisão avançada de regras e pronúncia",
                        "Simple Past: Verbos Irregulares de Alta Frequência" to "Told, took, gave, thought, found, brought",
                        "Futuro com Going To vs. Will" to "Planos prévios vs. decisões instantâneas e promessas",
                        "Comparativos de Superioridade (-er / more)" to "Adjetivos curtos vs. longos e irregulares better/worse",
                        "Superlativos (-est / the most)" to "The biggest, the most interesting, the best",
                        "Modais Básicos: Can, Should e Must" to "Habilidade, conselho e obrigação sem 'to'",
                        "Perguntas Negativas e Respostas Curtas" to "Didn't you see it? / Don't you like it?",
                        "Expressões Temporais no Passado e Futuro" to "Last month, next year, in two weeks",
                        "Preposições de Movimento (To, Into, Out of, Through)" to "Direção e trajetória física",
                        "Narrando uma Viagem Inesquecível" to "Conectando passado, opinião e futuro"
                    )
                ),
                ModuleSeed(
                    "Módulo 2: Histórias no Passado & Memórias",
                    "Contando experiências de infância, eventos e biografias.",
                    listOf(
                        "Mais 20 Verbos Irregulares Vitais" to "Knew, left, felt, kept, met, spoke, wrote",
                        "Passado Contínuo: Introdução (Was/Were + -ing)" to "Ações em progresso no passado",
                        "When vs. While no Passado" to "Ação interrompida (I was cooking when you called)",
                        "Used to: Hábitos que Não Existem Mais" to "I used to play soccer (sem confundir com 'be used to')",
                        "Conectores de Sequência Narrativa" to "First, later, suddenly, eventually, in the end",
                        "Perguntas de Sujeito vs. Objeto no Passado" to "Who called you? vs. Who did you call?",
                        "Falando Sobre Sua Infância e Escola" to "When I was a kid...",
                        "Contando um Imprevisto ou Susto" to "Vocabulário de acidentes leves e surpresas",
                        "Lendo Biografias e Histórias Curtas" to "Estratégias de leitura A2",
                        "Diálogo: Um Dia Que Deu Tudo Errado" to "Narrativa fluida no passado"
                    )
                ),
                ModuleSeed(
                    "Módulo 3: Comparações Avançadas & Qualidades",
                    "As...as, less...than, too/enough e descrição detalhada.",
                    listOf(
                        "Igualdade: As + Adjetivo + As" to "As tall as / not as expensive as",
                        "Inferioridade: Less... Than" to "Less crowded than / less difficult",
                        "Comparativos com Substantivos (More/Fewer/Less)" to "Fewer cars vs. less traffic",
                        "Too vs. Very (Excesso Negativo vs. Intensidade)" to "Too hot to drink vs. very hot",
                        "Enough Antes de Substantivo e Depois de Adjetivo" to "Enough money vs. old enough",
                        "Comparando Cidades e Transportes" to "Safer, cheaper, noisier, more convenient",
                        "Adjetivos Terminados em -ed vs. -ing" to "Bored vs. boring, tired vs. tiring, interested vs. interesting",
                        "Ordem de 2 ou 3 Adjetivos (OSASCOMP Básico)" to "A nice small wooden table",
                        "Expressando Preferência com Prefer / Rather" to "I prefer tea to coffee / I'd rather stay",
                        "Debate Leve: Morar na Cidade ou no Interior?" to "Argumentos comparativos claros"
                    )
                ),
                ModuleSeed(
                    "Módulo 4: Futuro, Planos & Previsões",
                    "Will, going to, Present Continuous para agenda e might para incerteza.",
                    listOf(
                        "Present Continuous para Compromissos Marcados" to "I'm flying to Paris on Friday at 8",
                        "Will para Previsões e Opiniões (I think... will)" to "I think it will rain / Probably won't",
                        "Might e May para Possibilidades Futuras" to "I might stay home tonight",
                        "Shall We? para Sugestões Educadas" to "Shall we order pizza?",
                        "Time Clauses: When / Before / After + Presente com Sentido Futuro" to "When I arrive, I'll call you (nunca 'when I will arrive')",
                        "Primeira Condicional Introdutória (If + Present, Will)" to "If it rains, we'll stay inside",
                        "Planos de Carreira e Objetivos Pessoais" to "Hope to, plan to, would like to",
                        "Agendando Reuniões e Compromissos" to "Are you available on Thursday?",
                        "Previsões Tecnológicas Simples" to "In 2035, people will...",
                        "Roleplay: Organizando uma Festa Surpresa" to "Dividindo tarefas com will e going to"
                    )
                ),
                ModuleSeed(
                    "Módulo 5: Modais de Obrigação, Permissão & Conselho",
                    "Have to, must, mustn't, don't have to e can/could.",
                    listOf(
                        "Have to vs. Must no Presente" to "Obrigação externa vs. necessidade interna",
                        "Don't have to vs. Mustn't (A Grande Diferença!)" to "Desnecessário vs. estritamente proibido",
                        "Had to para Obrigação no Passado" to "I had to work late (must não tem passado)",
                        "Should e Shouldn't para Conselhos" to "You should see a doctor",
                        "Pedidos Polidos: Could you / Would you mind + -ing" to "Would you mind opening the door?",
                        "Regras em Museus, Aviões e Escritórios" to "You must wear a seatbelt / You aren't allowed to...",
                        "Dando Conselhos a um Amigo" to "If I were you (introdução) / Why don't you...?",
                        "Oferecendo Ajuda (Can I / Let me / I'll)" to "Can I give you a hand?",
                        "Verbos Modais em Perguntas Diretas" to "Do I have to print this?",
                        "Simulação: Guia de Regras de Trabalho Remoto" to "Aplicando obrigações e recomendações"
                    )
                ),
                ModuleSeed(
                    "Módulo 6: Saúde, Corpo & Bem-Estar A2",
                    "Consultas médicas, alimentação saudável, academia e estresse.",
                    listOf(
                        "Descrevendo Sintomas com Detalhes" to "Sore throat, runny nose, feel dizzy, allergic",
                        "Diálogo Completo no Médico e Dentista" to "How long have you felt this way?",
                        "Instruções de Receita Médica" to "Twice a day after meals, avoid alcohol",
                        "Academia, Musculação e Corrida" to "Work out, stretch, lift weights, warm up",
                        "Nutrição, Calorias e Dieta Equilibrada" to "Protein, carbs, low-fat, whole grain",
                        "Saúde Mental e Sono" to "Stressed out, insomnia, take a break, relax",
                        "Emergências e Primeiros Socorros" to "Call an ambulance, sprain an ankle, bruise",
                        "Hábitos vs. Vícios Comuns" to "Quit smoking, cut down on sugar",
                        "Leitura de Rótulos e Bulas" to "Serving size, expiration date, side effects",
                        "Roleplay: Atendimento na Clínica Médica" to "Explicando histórico recente e recebendo orientação"
                    )
                ),
                ModuleSeed(
                    "Módulo 7: Viagens, Reservas & Imprevistos",
                    "Hotéis, aluguel de carro, atrasos de voo e turismo.",
                    listOf(
                        "Reservando Passagens e Assentos" to "Round-trip, one-way, aisle vs. window seat",
                        "Atrasos, Cancelamentos e Conexões" to "Flight delayed, missed connection, rebook",
                        "Alugando um Carro no Exterior" to "Driver's license, full coverage, gas tank",
                        "Reclamando com Educação no Hotel" to "Air conditioning isn't working, change rooms",
                        "Passeios Turísticos e Ingressos" to "Guided tour, audio guide, discount, opening hours",
                        "Pedindo Recomendações a Moradores Locais" to "What's a good place for dinner around here?",
                        "Lendo Avaliações de Hotéis e Restaurantes" to "Pros e contras em reviews reais",
                        "Transporte Ferroviário e Ônibus Rodoviários" to "Platform, timetable, luggage rack",
                        "Fazendo Seguro Viagem e Câmbio" to "Exchange rate, commission, coverage",
                        "Roleplay: Resolvendo Bagagem Extraviada" to "Preenchendo formulário no balcão da companhia"
                    )
                ),
                ModuleSeed(
                    "Módulo 8: Trabalho, Carreira & Rotina Profissional",
                    "Currículo básico, reuniões simples, telefonemas e e-mails.",
                    listOf(
                        "Vocabulário de Carreira e Departamento" to "HR, sales, marketing, IT, customer service",
                        "Escrevendo um E-mail Profissional A2" to "Subject line, Dear..., Best regards",
                        "Atendendo Ligações no Escritório" to "May I ask who's calling? / Hold on, please",
                        "Marcando e Reagendando Reuniões" to "Reschedule, postpone, available time slot",
                        "Descrevendo Responsabilidades no Emprego" to "I'm responsible for / I deal with clients",
                        "Férias, Folgas e Atestados" to "Annual leave, sick day, out of office",
                        "Entrevista de Emprego Básica (Perguntas Clássicas)" to "Tell me about yourself / Strengths and weaknesses",
                        "Habilidades Profissionais e Idiomas" to "Teamwork, leadership, fluent, intermediate",
                        "Pequenas Conversas no Café da Empresa" to "How was your weekend? / Busy morning?",
                        "Simulação: Primeira Entrevista em Inglês" to "Respondendo sobre experiência e metas"
                    )
                ),
                ModuleSeed(
                    "Módulo 9: Compras, Serviços & Reclamações",
                    "Correios, banco, salão, consertos e garantia.",
                    listOf(
                        "No Banco: Abrindo Conta e Cartões" to "Checking account, savings, PIN, transfer",
                        "Nos Correios e Entregas" to "Parcel, tracking number, postage, fragile",
                        "Na Barbearia e Salão de Beleza" to "Trim, haircut, beard, dye, appointment",
                        "Consertos e Assistência Técnica" to "Screen is cracked, battery drains fast, warranty",
                        "Lojas Online: Carrinho, Frete e Reembolso" to "Free shipping, out of stock, refund",
                        "Comparando Produtos Eletrônicos" to "Lightweight, battery life, storage, screen",
                        "Reclamando de um Serviço com Firmeza e Educação" to "I'm not satisfied with... / Can I speak to the manager?",
                        "Descrevendo Padrões e Materiais" to "Cotton, leather, striped, plain, checked",
                        "Lendo Políticas de Troca" to "Within 30 days with receipt",
                        "Roleplay: Pedindo Reembolso de Compra Online" to "Explicando o defeito pelo chat/telefone"
                    )
                ),
                ModuleSeed(
                    "Módulo 10: Introdução ao Present Perfect",
                    "Experiências de vida com Ever/Never e ações recentes com Just/Already/Yet.",
                    listOf(
                        "Estrutura do Present Perfect (Have/Has + Particípio)" to "Particípios regulares e os primeiros irregulares",
                        "Experiências de Vida sem Data (Ever / Never)" to "Have you ever been to London? / I've never tried sushi",
                        "Been vs. Gone (Fui e Voltei vs. Foi e Ainda Está)" to "She's been to Rome vs. She's gone to Rome",
                        "Just, Already e Yet" to "Ações que acabaram de acontecer e perguntas com yet",
                        "For vs. Since (Duração vs. Ponto de Início)" to "For 3 years vs. since 2023",
                        "Present Perfect vs. Simple Past Básico" to "Quando digo 'quando' (yesterday), uso Simple Past",
                        "Conquistas Pessoais e Aprendizado" to "I've learned a lot / I've finished my course",
                        "Verbos Irregulares de 3ª Coluna (Top 25)" to "Seen, done, eaten, written, spoken, taken",
                        "Perguntando Novidades a um Amigo" to "What have you been up to? / Guess what!",
                        "Entrevista de Experiências" to "Combinando experiências de vida com detalhes no passado"
                    )
                ),
                ModuleSeed(
                    "Módulo 11: Padrões Verbais (Gerúndio vs. Infinitivo)",
                    "Quando usar -ing e quando usar to + verbo.",
                    listOf(
                        "Verbos Seguidos de -ing (Enjoy, Finish, Avoid)" to "I enjoy reading / Avoid driving fast",
                        "Verbos Seguidos de To + Verbo (Want, Decide, Hope)" to "Decided to move / Need to practice",
                        "Verbos Após Preposições (Sempre -ing!)" to "Good at cooking / Interested in learning",
                        "Verbo Like, Love, Hate (Ambos os Padrões)" to "Diferenças sutis de uso entre -ing e to",
                        "Stop + -ing vs. Stop + to" to "Parar um hábito vs. parar para fazer algo",
                        "Remember + -ing vs. Remember + to" to "Lembrar de uma memória vs. lembrar de uma tarefa",
                        "Need + -ing / Want to" to "Expressando necessidades cotidianas",
                        "Verbo Make vs. Let (Sem 'to'!)" to "Make me laugh / Let me go",
                        "Tell e Ask + Pessoa + To" to "He told me to wait (não 'told me wait')",
                        "Revisão Prática de Padrões Verbais" to "Corrigindo os erros mais comuns de brasileiros"
                    )
                ),
                ModuleSeed(
                    "Módulo 12: Pronomes Indefinidos & Quantificadores",
                    "Someone, anyone, nobody, everywhere, both, neither, all.",
                    listOf(
                        "Pessoa: Someone, Anyone, No one, Everyone" to "Uso com verbo sempre no singular",
                        "Coisa: Something, Anything, Nothing, Everything" to "Something new / Nothing wrong",
                        "Lugar: Somewhere, Anywhere, Nowhere, Everywhere" to "I looked everywhere!",
                        "Both, Either e Neither" to "Both of them / Neither is good / Either day works",
                        "All, Most, Some, None + Of" to "Most people vs. Most of the people",
                        "Another, Other e The Other" to "Singular vs. plural e específico vs. indefinido",
                        "Each vs. Every" to "Cada indivíduo vs. totalidade",
                        "Reflexivos Básicos (Myself, Yourself, Themselves)" to "By myself (sozinho) / Enjoy yourself",
                        "Evitando Dupla Negação no Inglês" to "I don't know anything vs. I know nothing",
                        "Diálogo: Organizando uma Viagem em Grupo" to "Decidindo destino e preferências de todos"
                    )
                ),
                ModuleSeed(
                    "Módulo 13: Orações Relativas Essenciais",
                    "Conectando frases com who, which, that e where.",
                    listOf(
                        "Who e That para Pessoas" to "The teacher who helped me",
                        "Which e That para Coisas e Lugares" to "The phone which I bought",
                        "Where para Lugares (Onde)" to "The café where we met",
                        "Quando Omitir Who/Which/That" to "The movie (that) I watched yesterday",
                        "Descrevendo Objetos Cujo Nome Você Esqueceu" to "It's a thing that you use to...",
                        "Definindo Profissões e Conceitos" to "A chef is someone who...",
                        "Whose para Posse em Frases Relativas" to "The girl whose brother lives in Canada",
                        "Combinando Duas Frases Curtas em Uma Fluida" to "Coesão natural na fala e escrita",
                        "Jogo de Adivinhação com Relative Clauses" to "Descrevendo lugares, pessoas e objetos",
                        "Leitura e Escrita de Resenhas Curtas" to "Avaliando livros, filmes e aplicativos"
                    )
                ),
                ModuleSeed(
                    "Módulo 14: Casa, Tecnologia & Vida Moderna",
                    "Internet, smartphones, eletrodomésticos e resolução de problemas.",
                    listOf(
                        "Smartphone, Aplicativos e Configurações" to "Notifications, update, password, battery, storage",
                        "Trabalhando com Computador e Arquivos" to "Folder, attachment, upload, backup, crash",
                        "Compras e Segurança Digital" to "Scam, two-factor authentication, phishing",
                        "Eletrodomésticos e Tarefas Domésticas" to "Do the laundry, wash the dishes, vacuum",
                        "Phrasal Verbs Domésticos e Tech" to "Turn on/off, plug in, log in/out, back up",
                        "Comparando Serviços de Streaming e Internet" to "Speed, plan, cancel subscription",
                        "Descrevendo Um Problema Técnico" to "It freezes every time I open...",
                        "Seguindo Tutoriais em Passo a Passo" to "First click on..., then scroll down...",
                        "Vantagens e Desvantagens da Tecnologia" to "Conectando prós e contras no nível A2",
                        "Roleplay: Suporte Técnico por Chat" to "Resolvendo erro de login e conexão"
                    )
                ),
                ModuleSeed(
                    "Módulo 15: Esportes, Cultura, Mídia & Lazer A2",
                    "Música, cinema, notícias simples e expressão de opinião.",
                    listOf(
                        "Opinando sobre Filmes e Séries" to "Plot, acting, soundtrack, ending, spoiler",
                        "Expressando Opinião (In my opinion, I think)" to "Concordando e discordando com educação",
                        "Músicas, Shows e Festivais" to "Live concert, lyrics, stage, crowd, ticket",
                        "Esportes, Campeonatos e Regras Simples" to "Score a goal, win vs. beat, tie/draw",
                        "Lendo Manchetes Simples de Notícias" to "Vocabulário de economia básica, cultura e esporte",
                        "Comparando Livros e Adaptações" to "The book was better than the movie",
                        "Fazer Planos Culturais em Cidade Nova" to "Exhibition, theater, comedy club",
                        "So / Neither para Concordar Rapidamente" to "So do I / Neither can I",
                        "Question Tags Básicas (Isn't it? / Don't you?)" to "Confirmando informações na conversa",
                        "Conversa: Recomende uma Série ou Livro" to "Resumo de enredo sem spoilers"
                    )
                ),
                ModuleSeed(
                    "Módulo 16: Phrasal Verbs Essenciais de Sobrevivência",
                    "Os 35 phrasal verbs mais usados na vida cotidiana.",
                    listOf(
                        "O Que É um Phrasal Verb e Como Funciona" to "Verbo + partícula mudando o sentido",
                        "Phrasal Verbs de Rotina (Wake up, Get up, Go out)" to "Uso natural na rotina diária",
                        "Phrasal Verbs de Roupas (Put on, Take off, Try on)" to "Posição do pronome: Put it on (nunca 'Put on it')",
                        "Phrasal Verbs de Viagem (Check in, Take off, Get back)" to "Aeroportos e deslocamentos",
                        "Phrasal Verbs com Look (Look for, Look at, Look after)" to "Procurar, olhar, cuidar de",
                        "Phrasal Verbs de Relacionamento (Get along, Break up)" to "Amizades e convivência",
                        "Phrasal Verbs de Tecnologia e Casa (Clean up, Throw away)" to "Organização e descarte",
                        "Give up, Keep on e Find out" to "Persistência e descobertas",
                        "Separáveis vs. Inseparáveis (Introdução Prática)" to "Turn the light off vs. Look after the kids",
                        "Desafio em Contexto: Substitua o Verbo Formal" to "Soando mais natural com phrasal verbs"
                    )
                ),
                ModuleSeed(
                    "Módulo 17: Voz Passiva Simples & Causas",
                    "Present Simple Passive e Past Simple Passive para fatos, produtos e notícias.",
                    listOf(
                        "Quando Usar a Voz Passiva" to "Foco na ação/objeto, não em quem fez",
                        "Present Simple Passive (Is/Are + Particípio)" to "Coffee is grown in Brazil",
                        "Past Simple Passive (Was/Were + Particípio)" to "The bridge was built in 1990",
                        "Usando By Apenas Quando Importa o Agente" to "Written by Machado de Assis",
                        "Invenções e Descobertas Famosas" to "Was invented, was discovered, was founded",
                        "Rótulos, Origem e Fabricação" to "Made in, designed in, recycled from",
                        "Voz Ativa vs. Voz Passiva em Notícias" to "Transformando frases ativas em passivas",
                        "Perguntas na Voz Passiva" to "Where is it made? When was it built?",
                        "Descrevendo um Monumento ou Ponto Turístico" to "História breve usando passiva",
                        "Mini-Apresentação: Um Produto Brasileiro no Mundo" to "Produção, exportação e reconhecimento"
                    )
                ),
                ModuleSeed(
                    "Módulo 18: Comunicação Escrita A2 (E-mails & Relatos)",
                    "Estrutura de textos práticos: convites, reclamações, avisos e relatos.",
                    listOf(
                        "Estrutura de E-mail Informal vs. Semiformal" to "Saudações, corpo, encerramento",
                        "Escrevendo Convites e Confirmações" to "Let me know if you can make it",
                        "Fazendo Pedidos de Informação por Escrito" to "Could you send me more details about...?",
                        "Pedindo Desculpas e Explicando Atrasos" to "I apologize for the delay...",
                        "Relatando Uma Experiência de Viagem (Review)" to "Organizando elogios e críticas",
                        "Conectores de Adição e Contraste na Escrita" to "Besides, however, although (básico)",
                        "Revisando Erros Comuns de Ortografia em Inglês" to "Receive, because, friend, separate, definitely",
                        "Preenchendo Formulários Oficiais em Inglês" to "First name, surname, zip code, signature",
                        "Resumindo Um Artigo Curto com Suas Palavras" to "Ideia principal + 2 detalhes",
                        "Oficina de Escrita: E-mail Completo de 80 Palavras" to "Preparação direta para o Bloco 4 do Exame A2"
                    )
                ),
                ModuleSeed(
                    "Módulo 19: Listening Acelerado & Inglês Real A2",
                    "Connected speech básico: gonna, wanna, gotta, contrações e sotaques.",
                    listOf(
                        "Connected Speech: Ligando Consoante com Vogal" to "Pick it up -> Pi-ki-tup",
                        "Reduções Faladas: Wanna, Gonna, Gotta" to "Reconhecendo no ouvido (e sabendo quando não escrever)",
                        "Contrações Negativas Difíceis no Ouvido" to "Can vs. Can't, Won't vs. Want",
                        "Inglês Americano vs. Britânico (Diferenças A2)" to "Lift/elevator, flat/apartment, pronúncia do T e R",
                        "Pedindo para Repetir ou Falar Mais Devagar" to "Sorry, I didn't catch that / Could you say that again?",
                        "Compreendendo Anúncios de Estação e Aeroporto" to "Gate changes, boarding now, last call",
                        "Diálogos de Atendimento ao Cliente" to "Captando números, preços e horários em velocidade natural",
                        "Podcasts e Histórias Curtas Nível A2" to "Compreensão global + detalhes específicos",
                        "Entonação Emocional (Surpresa, Dúvida, Empolgação)" to "Really?! No way! That's awesome!",
                        "Desafio Auditivo: 3 Cenas do Cotidiano" to "Teste completo de escuta sem legenda"
                    )
                ),
                ModuleSeed(
                    "Módulo 20: Consolidação & Pré-Certificação A2",
                    "Revisão das 2.000 palavras A2 e preparação final para o Exame Oficial A2 -> B1.",
                    listOf(
                        "Check-up A2: Tempos Passados e Present Perfect" to "Simple Past, Past Continuous e Present Perfect",
                        "Check-up A2: Futuros, Modais e Comparativos" to "Going to/Will, Have to/Must/Should e Superlativos",
                        "Check-up A2: Relative Clauses, Passiva e Padrões Verbais" to "Who/Which/That, -ing vs. to",
                        "Vocabulário A2: Trabalho, Saúde e Tecnologia" to "Revisão ativa das 2.000 palavras-chave",
                        "Vocabulário A2: Viagens, Compras e Phrasal Verbs" to "Colocações naturais e falsos cognatos",
                        "Armadilhas Brasileiras A2 (Top 15 Erros)" to "Make vs. do, say vs. tell, lend vs. borrow",
                        "Simulado de Leitura e Interpretação A2" to "Textos reais e diálogos de múltipla escolha",
                        "Simulado de Listening A2" to "Diálogos cotidianos com perguntas de detalhe",
                        "Simulado de Produção Escrita A2" to "Respondendo situações reais com coesão",
                        "Simulado Geral A2 -> B1" to "Última parada antes do Exame Oficial de Bloqueio A2"
                    )
                )
            )
        )
    }

    val b1Modules: List<ModuleBlueprint> by lazy {
        buildLevelModules(
            level = CefrLevel.B1,
            preloadedIds = mapOf(
                1 to "b1_u1_l1",
                2 to "b1_u1_l2",
                3 to "b1_u2_l1",
                4 to "b1_u2_l2",
                5 to "b1_u3_l1",
                6 to "b1_u3_l2"
            ),
            seeds = listOf(
                ModuleSeed(
                    "Módulo 1: Present Perfect, Condicionais & Voz Passiva",
                    "Independência comunicativa com os pilares essenciais do nível B1.",
                    listOf(
                        "Present Perfect vs. Simple Past em Profundidade" to "Tempo aberto vs. tempo fechado e marcadores temporais",
                        "Experiências, Conquistas e Mudanças Recentes" to "How long + Present Perfect e resultados no presente",
                        "1st e 2nd Conditionals (Real vs. Hipotético)" to "If + Present / Will vs. If + Past / Would",
                        "Voz Passiva em Múltiplos Tempos" to "Presente, passado, futuro e presente perfeito na passiva",
                        "Past Continuous em Narrativas Complexas" to "Ambientação de histórias e ações simultâneas",
                        "Relative Clauses Definidoras e Explicativas" to "Uso da vírgula em non-defining relative clauses (who/which)",
                        "Used to vs. Would para Hábitos Passados" to "Diferença entre estados passados e ações repetidas",
                        "Phrasal Verbs Essenciais para Conversação" to "Bring up, figure out, put off, run out of",
                        "Argumentação Básica: Giving Reasons and Examples" to "For instance, therefore, in addition",
                        "Resolvendo Problemas Complexos em Viagens" to "Negociação, alternativas e reclamações formais"
                    )
                ),
                ModuleSeed(
                    "Módulo 2: Present Perfect Continuous & Duração",
                    "Foco na continuidade da ação até agora (have been doing).",
                    listOf(
                        "Estrutura do Present Perfect Continuous" to "Have/has been + verbo-ing",
                        "Present Perfect Simple vs. Continuous" to "Resultado concluído (I've painted) vs. atividade/duração (I've been painting)",
                        "Evidências no Presente de Ações Recentes" to "You look tired — Have you been running?",
                        "For, Since e All day / Lately / Recently" to "Marcadores típicos de duração",
                        "Verbos Estáticos que Evitam o Continuous" to "I've known him for 10 years (não 'been knowing')",
                        "Live e Work: Quando Ambos São Aceitos" to "Nuance entre temporário e permanente",
                        "Perguntas com How Long em Todos os Tempos" to "Present, Past e Present Perfect",
                        "Falando Sobre Aprendizado e Projetos em Andamento" to "I've been working on...",
                        "Lendo Relatos Pessoais e Entrevistas" to "Identificando continuidade temporal",
                        "Diálogo: Atualizando um Velho Amigo" to "Trocando novidades dos últimos meses"
                    )
                ),
                ModuleSeed(
                    "Módulo 3: Past Perfect (O Passado do Passado)",
                    "Ordenando eventos anteriores no passado (had done).",
                    listOf(
                        "Conceito e Estrutura do Past Perfect" to "Had + particípio passado e contração 'd",
                        "Past Perfect vs. Simple Past na Linha do Tempo" to "When I arrived, the train had left",
                        "After, Before, By the time, Already, Never" to "Marcadores que disparam o Past Perfect",
                        "Explicando Causas no Passado com Because + Had" to "She was happy because she had passed",
                        "Past Perfect Continuous (Introdução B1)" to "Had been waiting for an hour before...",
                        "Narrando Fatos Históricos e Reviravoltas" to "Flashbacks claros dentro de histórias",
                        "Desejos e Arrependimentos Básicos com Wish" to "I wish I had more time (presente) vs. hadn't said (passado)",
                        "Evitando Uso Excessivo de Had" to "Quando Simple Past já deixa a ordem óbvia",
                        "Interpretando Crônicas e Notícias Investigativas" to "Reconstruindo a ordem real dos fatos",
                        "Oficina Narrativa: O Mistério da Reunião" to "Sequenciando 3 camadas de passado"
                    )
                ),
                ModuleSeed(
                    "Módulo 4: Condicionais & Situações Hipotéticas",
                    "Zero, First, Second Conditionals + Unless, As long as e In case.",
                    listOf(
                        "Zero Conditional para Verdades e Regras" to "If you heat water, it boils",
                        "First Conditional com Modais e Imperativo" to "If you finish early, you can go / call me",
                        "Second Conditional: Sonhos e Dilemas Éticos" to "If I were you (uso formal e coloquial)",
                        "Unless (= If not) e As long as (= Contanto que)" to "Condições restritivas naturais",
                        "In case vs. If (Prevenção vs. Condição)" to "Take a coat in case it gets cold",
                        "Even if e What if...? para Hipóteses" to "What if we miss the flight?",
                        "Supposing / Imagine para Cenários Criativos" to "Discutindo escolhas de vida",
                        "Erros Clássicos: Would Dentro da Cláusula If" to "Por que 'If I would have' está errado",
                        "Resolvendo Dilemas Cotidianos e Profissionais" to "Tomada de decisão em grupo",
                        "Roleplay: Negociando Condições de Um Contrato" to "Usando as long as, unless e if"
                    )
                ),
                ModuleSeed(
                    "Módulo 5: Modais de Dedução, Probabilidade & Hábito",
                    "Must, might, could, can't para deduzir fatos no presente.",
                    listOf(
                        "Dedução Lógica: Must be vs. Can't be" to "Certeza positiva vs. impossibilidade lógica",
                        "Possibilidade: May / Might / Could be" to "Graus de incerteza sobre o presente",
                        "Dedução Contínua (Must be working)" to "Inferindo o que alguém faz agora",
                        "Be able to vs. Can e Could" to "Habilidade no futuro (will be able to) e conquista pontual (managed to / was able to)",
                        "Managed to / Succeeded in para Superação" to "Diferença entre capacidade geral e êxito único",
                        "Be used to / Get used to + -ing" to "Estar acostumado / acostumar-se (com substantivo ou -ing!)",
                        "Contraste Completo: Used to / Be used to / Get used to" to "Dominando o trio que mais confunde brasileiros",
                        "Ought to e Had better para Conselhos Fortes" to "You'd better leave now or you'll miss it",
                        "Analisando Pistas e Cenários Misteriosos" to "Fazendo hipóteses em grupo",
                        "Diálogo: Adaptação a Um Novo País" to "Costumes estranhos e adaptação cultural"
                    )
                ),
                ModuleSeed(
                    "Módulo 6: Discurso Indireto (Reported Speech B1)",
                    "Reportando o que alguém disse, perguntou ou pediu.",
                    listOf(
                        "Mudança de Tempos Verbais (Backshifting)" to "Present -> Past, Will -> Would, Can -> Could",
                        "Say vs. Tell (A Regra de Ouro)" to "Said that vs. told someone that",
                        "Mudanças de Pronomes e Expressões de Tempo" to "Today -> that day, tomorrow -> the next day, here -> there",
                        "Reportando Perguntas Sim/Não (If / Whether)" to "He asked if I liked coffee (ordem afirmativa!)",
                        "Reportando Perguntas Wh- sem Auxiliar Do/Did" to "She asked where I lived",
                        "Reportando Pedidos e Ordens (Ask / Tell + to)" to "She told me not to worry",
                        "Verbos Introdutórios Mais Ricos (Explain, Promise, Warn)" to "Saindo do básico 'he said'",
                        "Quando Não Mudar o Tempo Verbal" to "Verdades gerais e afirmações ainda válidas",
                        "Lendo Entrevistas e Resumindo Declarações" to "Transformando discurso direto em indireto",
                        "Roleplay: Passando Um Recado do Cliente ao Chefe" to "Resumo preciso de uma ligação"
                    )
                ),
                ModuleSeed(
                    "Módulo 7: Voz Passiva Avançada & Causativo (Have Something Done)",
                    "Passiva com modais, contínuos e contratar serviços.",
                    listOf(
                        "Passiva no Present Continuous e Present Perfect" to "Is being repaired / Has been canceled",
                        "Passiva com Modais (Must be done / Can be seen)" to "Regras e instruções formais",
                        "Verbos com Dois Objetos na Passiva" to "I was given an opportunity",
                        "Have / Get Something Done (Serviços Terceirizados)" to "I had my hair cut / I'm getting my car fixed",
                        "Diferença Entre Fazer Sozinho e Mandar Fazer" to "I painted my house vs. I had my house painted",
                        "Get + Adjetivo / Particípio (Get married, Get lost)" to "Mudança de estado natural na fala",
                        "Notícias de Jornal e Comunicados Oficiais" to "Estilo objetivo e impessoal",
                        "Descrevendo Processos Industriais ou Culinários" to "Passo a passo na voz passiva",
                        "Passiva Impessoal Introdutória (It is said that...)" to "Crenças populares e rumores",
                        "Relatório Técnico Simples: Status do Projeto" to "O que foi feito e o que está sendo testado"
                    )
                ),
                ModuleSeed(
                    "Módulo 8: Relative Clauses & Conectores de Discurso",
                    "Non-defining clauses, preposition stranding e coesão B1.",
                    listOf(
                        "Defining vs. Non-Defining Relative Clauses" to "Informação essencial vs. extra entre vírgulas",
                        "Por Que 'That' Nunca Vai Depois de Vírgula" to "My sister, who lives in Rio, is coming",
                        "Which Referindo-se a Toda a Frase Anterior" to "He arrived late, which annoyed everyone",
                        "Preposições em Relative Clauses (Informal vs. Formal)" to "The person I talked to vs. to whom I spoke",
                        "Conectores de Contraste: Although, Even though, Despite, In spite of" to "Oração vs. substantivo/-ing!",
                        "Conectores de Propósito: To, In order to, So that" to "Expressando finalidade com clareza",
                        "Conectores de Resultado: So... that / Such... that" to "So tired that / Such a good movie that",
                        "Linking Words para Redação B1" to "Furthermore, however, on the other hand, as a result",
                        "Reescrevendo Textos Fragmentados com Coesão" to "Elevando o nível da escrita",
                        "Ensaio Curto B1: Vantagens do Trabalho Híbrido" to "Parágrafos bem amarrados"
                    )
                ),
                ModuleSeed(
                    "Módulo 9: Phrasal Verbs Essenciais B1 (Famílias)",
                    "Organizando 50 phrasal verbs indispensáveis por verbo-raiz.",
                    listOf(
                        "Família GET (Get over, Get along, Get rid of, Get by)" to "Superação, convivência e descarte",
                        "Família TAKE (Take over, Take up, Take after, Take off)" to "Assumir, começar hobby, parecer-se",
                        "Família PUT (Put off, Put up with, Put away)" to "Adiar, tolerar, guardar",
                        "Família TURN (Turn down, Turn up, Turn out)" to "Recusar, aparecer, acabar sendo",
                        "Família COME & GO (Come across, Come up with, Go through)" to "Encontrar por acaso, criar ideia, passar por",
                        "Família MAKE & DO (Make up, Do without, Make sense)" to "Inventar/fazer as pazes, viver sem",
                        "Família BRING & CARRY (Bring up, Carry on, Carry out)" to "Mencionar/criar filho, continuar, executar",
                        "Phrasal Verbs de 3 Palavras (Look forward to, Run out of)" to "Sempre inseparáveis + -ing após preposição",
                        "Phrasal Verbs no Trabalho e Reuniões" to "Follow up, wrap up, set up, call off",
                        "Desafio B1: História Completa em Inglês Idiomático" to "Substituindo termos engessados por phrasal verbs"
                    )
                ),
                ModuleSeed(
                    "Módulo 10: Viagens Independentes & Resolução de Crises",
                    "Lidando com imprevistos reais no exterior sem pânico.",
                    listOf(
                        "Emergência Médica e Seguro no Exterior" to "Hospital admission, claim, medical history",
                        "Acidente Leve com Carro Alugado" to "Scratch, dent, insurance policy, witness",
                        "Voo Cancelado e Direitos do Passageiro" to "Compensation, meal voucher, overnight stay",
                        "Problemas com Reserva de Apartamento (Airbnb)" to "Check-in instructions, refund request, cleanliness",
                        "Comunicação na Delegacia (Furto ou Perda)" to "Stolen wallet, report, serial number",
                        "Negociando Valores e Pacotes Turísticos" to "Group discount, included fees, cancellation policy",
                        "Diferenças Culturais e Etiqueta Internacional" to "Tipping, queues, personal space, punctuality",
                        "Reclamando por Escrito Após a Viagem" to "Formal complaint email estruturado",
                        "Entendendo Avisos de Emergência e Clima Severo" to "Evacuation, severe storm warning, shelter",
                        "Roleplay B1: Resolvendo Overbooking no Aeroporto" to "Argumentação firme e educada"
                    )
                ),
                ModuleSeed(
                    "Módulo 11: Mundo do Trabalho & Entrevistas B1",
                    "Competências profissionais, reuniões, apresentações e negociações simples.",
                    listOf(
                        "Descrevendo Trajetória Profissional (CV / LinkedIn)" to "Achievements, background, key responsibilities",
                        "Respondendo Perguntas Comportamentais (Método STAR)" to "Situation, Task, Action, Result",
                        "Participando de Reuniões em Inglês" to "I'd like to add, could you clarify?, let's move on",
                        "Discordando Profissionalmente sem Ser Rude" to "I see your point, however...",
                        "Prazos, Prioridades e Carga de Trabalho" to "Deadline, workload, urgent, behind schedule",
                        "Feedback Construtivo Entre Colegas" to "Strength, area for improvement, suggestion",
                        "Apresentando Gráficos e Tendências Simples" to "Increased steadily, dropped sharply, peak",
                        "Negociação Inicial de Salário e Benefícios" to "Expectations, compensation package, remote option",
                        "E-mails Formais vs. Semiformais no Trabalho" to "Follow-up, attachment, action items",
                        "Simulação: Entrevista Técnica/Comercial B1" to "Defendendo seus projetos em inglês"
                    )
                ),
                ModuleSeed(
                    "Módulo 12: Argumentação & Expressão de Opinião",
                    "Concordar, discordar, justificar pontos de vista e estruturar argumentos.",
                    listOf(
                        "Introduzindo Opiniões com Nuance" to "From my perspective, as far as I'm concerned, it seems to me",
                        "Concordância Parcial e Total" to "You have a point, I couldn't agree more",
                        "Discordância Diplomática" to "I'm afraid I don't quite agree with...",
                        "Justificando e Dando Exemplos Concretos" to "Due to the fact that, take for example...",
                        "Comparando Prós e Contras com Equilíbrio" to "On one hand... on the other hand...",
                        "Expressando Dúvida e Ceticismo" to "I doubt that, it's hard to say whether...",
                        "Generalizações Cuidadosas (Tend to / Generally)" to "Evitando afirmações absolutas",
                        "Resumindo e Concluindo uma Ideia" to "To sum up, all things considered",
                        "Debate Guiado: Inteligência Artificial no Trabalho" to "Construindo 3 argumentos sólidos",
                        "Escrita de Artigo de Opinião B1" to "Introdução, desenvolvimento e conclusão"
                    )
                ),
                ModuleSeed(
                    "Módulo 13: Formação de Palavras (Prefixos & Sufixos)",
                    "Multiplicando seu vocabulário de 2.000 para 3.500 palavras logicamente.",
                    listOf(
                        "Prefixos Negativos: Un-, In-, Im-, Ir-, Il-, Dis-" to "Uncomfortable, impatient, irregular, dishonest",
                        "Prefixos de Ação: Re-, Mis-, Over-, Under-" to "Misunderstand, overcook, underestimate",
                        "Sufixos de Substantivos (-tion, -ment, -ness, -ity)" to "Decision, improvement, happiness, responsibility",
                        "Sufixos de Adjetivos (-ful, -less, -able, -ous)" to "Careful/careless, reliable, dangerous",
                        "Sufixos de Advérbios (-ly) e Irregulares" to "Quickly vs. fast/hard/well (armadilha hardly!)",
                        "Palavras Compostas Comuns (Compound Nouns)" to "Feedback, deadline, lifestyle, breakthrough",
                        "Famílias de Palavras na Prática" to "Succeed (v) -> success (n) -> successful (adj) -> successfully (adv)",
                        "Falsos Cognatos Nível B1 (Top 20)" to "Pretend, intend, push, pull, actually, eventually",
                        "Colocações com Make vs. Do (Avançado B1)" to "Make a decision, do research, make progress",
                        "Expansão Lexical: Transformando Frases em Contexto" to "Usando a classe gramatical exata"
                    )
                ),
                ModuleSeed(
                    "Módulo 14: Tecnologia, Mídia & Sociedade Conectada",
                    "Privacidade, redes sociais, fake news, IA e tendências digitais.",
                    listOf(
                        "Redes Sociais, Algoritmos e Atenção" to "Feed, engagement, viral, screen time, echo chamber",
                        "Privacidade de Dados e Segurança" to "Data breach, cookies, privacy settings, consent",
                        "Identificando Notícias Falsas (Media Literacy)" to "Reliable source, fact-check, misleading headline",
                        "Trabalho Remoto e Nômades Digitais" to "Time zone, burnout, asynchronous, productivity",
                        "Educação Online e Aprendizado Contínuo" to "Self-paced, certification, webinar, upskilling",
                        "Comércio Eletrônico e Hábitos de Consumo" to "Subscription model, impulse buying, customer review",
                        "Impacto da Automação e IA no Cotidiano" to "Efficiency, replace, assist, ethical concerns",
                        "Compreendendo Vídeos e Podcasts de Tecnologia" to "Listening com termos reais do setor",
                        "Escrevendo Comentário Crítico Bem Fundamentado" to "Respondendo a um artigo online",
                        "Debate B1: Privacidade vs. Conveniência Digital" to "Defendendo posição com exemplos"
                    )
                ),
                ModuleSeed(
                    "Módulo 15: Meio Ambiente, Saúde Pública & Mundo",
                    "Sustentabilidade, mudanças climáticas, comunidade e cidadania.",
                    listOf(
                        "Mudanças Climáticas e Energia Limpa" to "Carbon footprint, renewable energy, global warming",
                        "Reciclagem, Consumo Consciente e Desperdício" to "Zero waste, single-use plastic, recycle, donate",
                        "Problemas Urbanos: Trânsito, Moradia e Poluição" to "Public transport, affordable housing, air quality",
                        "Causa e Efeito em Textos Informativos" to "Lead to, result in, caused by, as a consequence",
                        "Voluntariado e Projetos Sociais" to "Non-profit, raise funds, community outreach",
                        "Alimentação Sustentável e Saúde Global" to "Organic, plant-based, processed food, obesity",
                        "Sugerindo Soluções Práticas com Modais" to "Governments should invest in / Citizens could...",
                        "Lendo Infográficos e Dados Estatísticos" to "A third of, the majority of, sharp rise",
                        "Carta ao Editor / Petição Comunitária" to "Solicitando melhorias locais por escrito",
                        "Apresentação Oral: Um Problema e Duas Soluções" to "Estrutura clara de problema-solução"
                    )
                ),
                ModuleSeed(
                    "Módulo 16: Emoções, Relações Humanas & Psicologia",
                    "Sentimentos complexos, conflitos, empatia e comunicação não violenta.",
                    listOf(
                        "Nuances de Emoções Positivas e Negativas" to "Thrilled, relieved, overwhelmed, frustrated, anxious",
                        "Expressando Empatia e Apoio Genuíno" to "I can imagine how you feel / Hang in there",
                        "Descrevendo Personalidades com Precisão" to "Stubborn, empathetic, outgoing, reliable, moody",
                        "Lidando com Conflitos e Mal-Entendidos" to "Clarify, clear the air, hold a grudge, apologize",
                        "Diferenças Geracionais e Culturais" to "Generation gap, values, upbringing, mindset",
                        "Gerunds como Sujeito da Frase" to "Talking openly helps resolve conflicts",
                        "Adjetivo + Preposição Correta" to "Proud of, afraid of, keen on, fed up with, worried about",
                        "Verbo + Preposição Correta" to "Depend on, apologize for, insist on, focus on",
                        "Conselhos Psicológicos em Podcasts" to "Compreensão auditiva de entrevistas",
                        "Roleplay: Resolvendo Um Conflito Entre Colegas" to "Comunicação assertiva e respeitosa"
                    )
                ),
                ModuleSeed(
                    "Módulo 17: Narrativa Avançada, Cinema & Cultura",
                    "Resenhas, metáforas simples, humor cotidiano e storytelling.",
                    listOf(
                        "Estrutura de Uma Boa História (Storytelling)" to "Hook, setting, conflict, climax, resolution",
                        "Usando Tempos Verbais em Harmonia na Narrativa" to "Past Simple + Past Continuous + Past Perfect",
                        "Advérbios de Modo e Atitude na Narrativa" to "Unfortunately, surprisingly, nervously, suddenly",
                        "Vocabulário de Cinema, Literatura e Arte" to "Masterpiece, plot twist, protagonist, cast, genre",
                        "Expressões Idiomáticas Frequentes em Filmes" to "Piece of cake, break a leg, under the weather, on the same page",
                        "Descrevendo Cenas Engraçadas ou Emocionantes" to "Burst out laughing, moved to tears",
                        "Crítica Cultural: O Que Funcionou e O Que Falhou" to "Overrated, underrated, predictable, gripping",
                        "Comparando Culturas e Tradições" to "Cuisine, hospitality, national holidays",
                        "Escrevendo Uma Resenha Completa (120 Palavras)" to "Filme, série ou livro favorito",
                        "Contação de História em 3 Turnos" to "Narrando evento real com suspense"
                    )
                ),
                ModuleSeed(
                    "Módulo 18: Listening Natural, Sotaques & Coloquialismos B1",
                    "Compreendendo nativos em velocidade real sem legenda.",
                    listOf(
                        "Elisão e Assimilação na Fala Rápida" to "Didn't you -> didncha / Going to -> gonna",
                        "Marcadores Discursivos na Fala (Fillers Naturais)" to "You know, I mean, actually, basically, kind of",
                        "Entendendo o Sotaque Britânico Padrão e Regional" to "Vogais longas e ausência de R final",
                        "Entendendo o Sotaque Australiano e Canadense" to "Principais características auditivas",
                        "Conversas com Ruído ou Sobrepostas" to "Focando em palavras de conteúdo tônico",
                        "Detectando Sarcasmo e Humor Leve pela Entonação" to "Tom de voz invertendo o sentido literal",
                        "Entendendo Instruções Rápidas em Vídeos" to "Acompanhando tutoriais sem pausar",
                        "Notando Quando Nativos Mudam de Assunto" to "Speaking of which, by the way, anyway",
                        "Shadowing Prático: Imitando o Ritmo Nativo" to "Treino de cadência e stress silábico",
                        "Desafio Auditivo B1: Entrevista Completa" to "Compreensão global e inferência"
                    )
                ),
                ModuleSeed(
                    "Módulo 19: Precisão Gramatical & Eliminação de Erros B1",
                    "Blindando as áreas onde falantes de português mais perdem pontos em exames.",
                    listOf(
                        "Have vs. There be / Stay vs. Be" to "Eliminando o 'have' impessoal e 'I stayed sad'",
                        "Make vs. Do / Say vs. Tell / Speak vs. Talk" to "Escolhas lexicais exatas",
                        "Watch vs. Look vs. See / Listen vs. Hear" to "Percepção passiva vs. atenção ativa",
                        "Preposições Traiçoeiras (For/Since/During/By/Until)" to "By Friday vs. until Friday",
                        "Ordem de Advérbios na Frase" to "Modo -> Lugar -> Tempo",
                        "Concordância com Collective Nouns e Quantificadores" to "Everyone is / Police are / News is",
                        "Omissão Indevida de Sujeito e Artigos" to "It is important / He is a doctor",
                        "Falsos Amigos Gramaticais (Suggest, Recommend, Explain)" to "Explain to me (nunca 'explain me')",
                        "Bateria de Correção de Erros Estilo Cambridge B1" to "Identificando e corrigindo frases reais",
                        "Revisão Integrada de Escrita Formal e Informal" to "Ajustando registro e vocabulário"
                    )
                ),
                ModuleSeed(
                    "Módulo 20: Consolidação & Pré-Certificação B1",
                    "Revisão das 3.500 palavras B1 e preparação para o Exame Oficial B1 -> B2.",
                    listOf(
                        "Check-up B1: Todos os Tempos Verbais" to "Present, Past, Future, Perfect Simple e Continuous",
                        "Check-up B1: Condicionais, Passiva e Reported Speech" to "Estruturas complexas sob pressão",
                        "Check-up B1: Modais de Dedução, Used to e Relativas" to "Precisão em frases subordinadas",
                        "Vocabulário B1: Carreira, Tecnologia e Sociedade" to "Revisão ativa de colocações e sufixos",
                        "Vocabulário B1: Phrasal Verbs e Preposições Fixas" to "50 phrasal verbs de alto rendimento",
                        "Estratégias de Leitura Longa B1 (Skimming & Scanning)" to "Interpretação de textos de 300+ palavras",
                        "Simulado de Compreensão Auditiva B1" to "Entrevistas, anúncios e diálogos",
                        "Simulado de Produção Escrita B1 (E-mail + Opinião)" to "Organização em parágrafos com conectores",
                        "Simulado Oral: Defesa de Ponto de Vista B1" to "Respondendo com autonomia e fluidez",
                        "Simulado Final Preparatório B1 -> B2" to "Prontidão completa para o Exame Oficial B1"
                    )
                )
            )
        )
    }
}

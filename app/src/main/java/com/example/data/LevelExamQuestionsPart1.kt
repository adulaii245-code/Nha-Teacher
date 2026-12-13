package com.example.data

import com.example.model.ExamBlockType
import com.example.model.ExamQuestion

internal object LevelExamQuestionsPart1 {

    val a1Exam: List<ExamQuestion> by lazy {
        listOf(
            // Bloco 1: Gramática e Estrutura (8 questões)
            ExamQuestion(
                id = "a1_ex_g1",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Complete com a forma correta do verbo To Be e o artigo correto:",
                contextEn = "My sister ___ ___ architect in São Paulo.",
                options = listOf("is / an", "are / a", "is / a", "has / an"),
                correctIndex = 0,
                relatedModuleNumber = 1
            ),
            ExamQuestion(
                id = "a1_ex_g2",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Escolha a forma negativa correta no Simple Present (3ª pessoa):",
                contextEn = "Lucas ___ coffee in the morning.",
                options = listOf("doesn't drink", "don't drink", "doesn't drinks", "isn't drink"),
                correctIndex = 0,
                relatedModuleNumber = 1
            ),
            ExamQuestion(
                id = "a1_ex_g3",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Complete com as preposições exatas de tempo e lugar:",
                contextEn = "We have English class ___ Mondays ___ 7:30 p.m. ___ downtown.",
                options = listOf("on / at / in", "in / at / on", "at / on / in", "on / in / at"),
                correctIndex = 0,
                relatedModuleNumber = 5
            ),
            ExamQuestion(
                id = "a1_ex_g4",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Como dizer 'Há dois quartos grandes no apartamento' em inglês?",
                contextEn = "___ two big bedrooms in the apartment.",
                options = listOf("There are", "Have", "There is", "They have"),
                correctIndex = 0,
                relatedModuleNumber = 4
            ),
            ExamQuestion(
                id = "a1_ex_g5",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Complete no Present Continuous (ação acontecendo agora):",
                contextEn = "Listen! The baby ___ right now.",
                options = listOf("is sleeping", "sleeps", "are sleeping", "sleep"),
                correctIndex = 0,
                relatedModuleNumber = 12
            ),
            ExamQuestion(
                id = "a1_ex_g6",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Complete com o pronome objeto e o conector corretos:",
                contextEn = "I want to invite Ana, ___ I don't know ___ phone number.",
                options = listOf("but / her", "so / she", "but / hers", "because / her"),
                correctIndex = 0,
                relatedModuleNumber = 14
            ),
            ExamQuestion(
                id = "a1_ex_g7",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Complete no Simple Past:",
                contextEn = "Where ___ you go yesterday? I ___ stay at home.",
                options = listOf("did / didn't", "were / wasn't", "did / wasn't", "do / didn't"),
                correctIndex = 0,
                relatedModuleNumber = 16
            ),
            ExamQuestion(
                id = "a1_ex_g8",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Escolha a pergunta correta para saber o preço de dois sapatos e quantidade de água:",
                contextEn = "___ are these shoes, and ___ water do we have?",
                options = listOf("How much / how much", "How many / how many", "How much / how many", "How many / how much"),
                correctIndex = 0,
                relatedModuleNumber = 18
            ),

            // Bloco 2: Interpretação de Texto e Diálogos (6 questões)
            ExamQuestion(
                id = "a1_ex_r1",
                block = ExamBlockType.READING,
                promptPt = "Leia o e-mail e responda: Que horas eles vão se encontrar?",
                contextEn = "Hi Carla! I finish work at 5:00 p.m. today. Let's meet at the café near the subway at 5:30 p.m. See you soon, Bruno.",
                options = listOf("Às 17h30", "Às 17h00", "Às 18h00", "Ao meio-dia"),
                correctIndex = 0,
                relatedModuleNumber = 5
            ),
            ExamQuestion(
                id = "a1_ex_r2",
                block = ExamBlockType.READING,
                promptPt = "Leia o aviso da loja e marque a informação verdadeira:",
                contextEn = "FRESH BAKERY — Open Tuesday to Sunday from 6:30 a.m. to 7:00 p.m. Closed on Mondays. Cash and cards accepted.",
                options = listOf(
                    "A padaria fecha às segundas-feiras.",
                    "A padaria abre todos os dias da semana.",
                    "Ela só aceita dinheiro em espécie.",
                    "Ela fecha às 6h30 da manhã."
                ),
                correctIndex = 0,
                relatedModuleNumber = 7
            ),
            ExamQuestion(
                id = "a1_ex_r3",
                block = ExamBlockType.READING,
                promptPt = "Leia o cartão de embarque e identifique o portão e o horário de saída:",
                contextEn = "FLIGHT TP402 | GATE B14 | BOARDING 09:15 | DEPARTURE 09:55 | SEAT 12A",
                options = listOf(
                    "Portão B14, saída às 09h55",
                    "Portão 12A, saída às 09h15",
                    "Portão B14, saída às 09h15",
                    "Portão TP402, saída às 12h00"
                ),
                correctIndex = 0,
                relatedModuleNumber = 17
            ),
            ExamQuestion(
                id = "a1_ex_r4",
                block = ExamBlockType.READING,
                promptPt = "Leia o diálogo no restaurante: O que a cliente pediu?",
                contextEn = "Waiter: Are you ready to order?\nGuest: Yes, I'd like the grilled chicken with salad, no onions, please. And a sparkling water.",
                options = listOf(
                    "Frango grelhado com salada sem cebola e água com gás",
                    "Carne assada com cebola e suco",
                    "Frango frito e refrigerante",
                    "Apenas água sem gás e sobremesa"
                ),
                correctIndex = 0,
                relatedModuleNumber = 6
            ),
            ExamQuestion(
                id = "a1_ex_r5",
                block = ExamBlockType.READING,
                promptPt = "Leia a descrição de rotina: O que Marcos faz depois do trabalho?",
                contextEn = "Marcos wakes up at 6:30 a.m. He works from 8:00 a.m. to 5:00 p.m. After work, he usually goes to the gym and cooks dinner at 7:30 p.m.",
                options = listOf(
                    "Vai à academia e cozinha o jantar",
                    "Acorda às 8h00 da manhã",
                    "Trabalha até às 19h30",
                    "Janta fora todos os dias"
                ),
                correctIndex = 0,
                relatedModuleNumber = 5
            ),
            ExamQuestion(
                id = "a1_ex_r6",
                block = ExamBlockType.READING,
                promptPt = "Leia a mensagem de hotel: Qual é o problema no quarto?",
                contextEn = "Dear Front Desk, my room 305 is very noisy because of the street, and the Wi-Fi isn't working. Could I change to a quiet room?",
                options = listOf(
                    "O quarto é barulhento e o Wi-Fi não funciona",
                    "Falta água quente no banheiro",
                    "A chave do quarto quebrou",
                    "O café da manhã atrasou"
                ),
                correctIndex = 0,
                relatedModuleNumber = 17
            ),

            // Bloco 3: Compreensão Auditiva / Listening (6 questões)
            ExamQuestion(
                id = "a1_ex_l1",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça a apresentação e escolha a informação correta:",
                audioText = "Hello! My name is Sarah, I am twenty-eight years old, and I am a nurse from Canada.",
                options = listOf(
                    "Ela tem 28 anos, é enfermeira e é do Canadá.",
                    "Ela tem 20 anos, é professora e é do Brasil.",
                    "Ela tem 38 anos, é médica e é dos EUA.",
                    "Ela tem 28 anos e mora em Londres."
                ),
                correctIndex = 0,
                relatedModuleNumber = 11
            ),
            ExamQuestion(
                id = "a1_ex_l2",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça a instrução na rua e escolha o caminho correto:",
                audioText = "Go straight ahead for two blocks, then turn left at the traffic light. The pharmacy is next to the bank.",
                options = listOf(
                    "Siga reto por dois quarteirões e vire à esquerda no semáforo.",
                    "Vire à direita imediatamente e atravesse a ponte.",
                    "Siga reto por cinco quarteirões e entre à direita.",
                    "A farmácia fica atrás do supermercado."
                ),
                correctIndex = 0,
                relatedModuleNumber = 8
            ),
            ExamQuestion(
                id = "a1_ex_l3",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça o preço e o pedido na loja:",
                audioText = "Excuse me, how much are these blue jeans? They are forty-five dollars, and they are on sale today.",
                options = listOf(
                    "A calça jeans azul custa 45 dólares e está em promoção.",
                    "A jaqueta azul custa 55 dólares.",
                    "A calça custa 35 dólares à vista.",
                    "Os sapatos custam 45 reais."
                ),
                correctIndex = 0,
                relatedModuleNumber = 7
            ),
            ExamQuestion(
                id = "a1_ex_l4",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça sobre a saúde da pessoa:",
                audioText = "I feel very tired today and I have a terrible headache, so I am going to stay home and rest.",
                options = listOf(
                    "Está cansada, com dor de cabeça e vai descansar em casa.",
                    "Está com febre e vai trabalhar no hospital.",
                    "Vai correr no parque porque está animada.",
                    "Está com dor de estômago e vai viajar."
                ),
                correctIndex = 0,
                relatedModuleNumber = 13
            ),
            ExamQuestion(
                id = "a1_ex_l5",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça o relato sobre ontem:",
                audioText = "Yesterday evening I went to the supermarket, bought some fruit and bread, and watched a movie with my brother.",
                options = listOf(
                    "Foi ao mercado, comprou frutas e pão e assistiu a um filme com o irmão.",
                    "Jantou fora no restaurante italiano com os pais.",
                    "Ficou no trabalho até tarde sem jantar.",
                    "Comprou roupas novas no shopping ontem de manhã."
                ),
                correctIndex = 0,
                relatedModuleNumber = 16
            ),
            ExamQuestion(
                id = "a1_ex_l6",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça o plano de fim de semana:",
                audioText = "It's going to be sunny and warm this Saturday, so we are going to have a picnic at the park at eleven a.m.",
                options = listOf(
                    "Vai fazer sol neste sábado e eles farão um piquenique às 11h.",
                    "Vai chover no domingo e ficarão em casa.",
                    "Eles vão viajar de avião às 11h da noite.",
                    "Está nevando e vão esquiar na montanha."
                ),
                correctIndex = 0,
                relatedModuleNumber = 10
            ),

            // Bloco 4: Produção Escrita / Comunicação Livre (5 desafios avaliados pela IA)
            ExamQuestion(
                id = "a1_ex_w1",
                block = ExamBlockType.WRITING,
                promptPt = "Apresente-se em inglês (nome, idade usando 'I am', país/cidade de origem e sua profissão ou ocupação).",
                rubricPt = "Nível A1: Deve usar corretamente Verbo To Be para nome/idade/origem e profissão com artigo (a/an). Aceite 2 a 4 frases simples.",
                relatedModuleNumber = 1
            ),
            ExamQuestion(
                id = "a1_ex_w2",
                block = ExamBlockType.WRITING,
                promptPt = "Descreva sua rotina diária em 3 frases em inglês usando horários e pelo menos um advérbio de frequência (always, usually, never).",
                rubricPt = "Nível A1: Uso correto de Simple Present, preposição de hora 'at' e advérbio de frequência.",
                relatedModuleNumber = 5
            ),
            ExamQuestion(
                id = "a1_ex_w3",
                block = ExamBlockType.WRITING,
                promptPt = "Imagine que você está em um café nos EUA. Escreva um pedido educado com bebida, comida e pergunte quanto custa.",
                rubricPt = "Nível A1: Uso educado ('I'd like' / 'Can I have') e pergunta de preço ('How much is/are...').",
                relatedModuleNumber = 6
            ),
            ExamQuestion(
                id = "a1_ex_w4",
                block = ExamBlockType.WRITING,
                promptPt = "Conte em inglês 2 coisas que você fez ontem (Simple Past) e 1 coisa que você NÃO fez.",
                rubricPt = "Nível A1: Uso compreensível de verbos no passado (regulares/irregulares) e negativa com 'didn't + verbo base'.",
                relatedModuleNumber = 16
            ),
            ExamQuestion(
                id = "a1_ex_w5",
                block = ExamBlockType.WRITING,
                promptPt = "Escreva uma mensagem curta (2-3 frases) para um amigo combinando o que vocês vão fazer neste fim de semana (use 'going to').",
                rubricPt = "Nível A1: Uso de 'be going to' para planos futuros e vocabulário básico de lazer.",
                relatedModuleNumber = 19
            )
        )
    }

    val a2Exam: List<ExamQuestion> by lazy {
        listOf(
            // Bloco 1: Gramática (8)
            ExamQuestion(
                id = "a2_ex_g1",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Complete com Simple Past (afirmativa e negativa):",
                contextEn = "We ___ to the museum yesterday, but we ___ enough time to see everything.",
                options = listOf("went / didn't have", "goed / didn't had", "went / hadn't", "go / didn't have"),
                correctIndex = 0,
                relatedModuleNumber = 1
            ),
            ExamQuestion(
                id = "a2_ex_g2",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Contraste Past Continuous e Simple Past:",
                contextEn = "While I ___ dinner, my friend ___ at the door.",
                options = listOf("was cooking / knocked", "cooked / was knocking", "was cook / knocked", "am cooking / knocked"),
                correctIndex = 0,
                relatedModuleNumber = 2
            ),
            ExamQuestion(
                id = "a2_ex_g3",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Escolha o comparativo e superlativo corretos:",
                contextEn = "This route is ___ than the highway, and it's ___ option in the city.",
                options = listOf("safer / the fastest", "more safe / the most fast", "safer / faster", "the safest / faster"),
                correctIndex = 0,
                relatedModuleNumber = 3
            ),
            ExamQuestion(
                id = "a2_ex_g4",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Diferencie 'don't have to' de 'mustn't':",
                contextEn = "Entry is free today, so you ___ pay, but you ___ touch the paintings.",
                options = listOf("don't have to / mustn't", "mustn't / don't have to", "don't must / shouldn't to", "haven't to / mustn't"),
                correctIndex = 0,
                relatedModuleNumber = 5
            ),
            ExamQuestion(
                id = "a2_ex_g5",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Complete com o Present Perfect correto:",
                contextEn = "Have you ___ tried Thai food? Yes, I ___ it twice.",
                options = listOf("ever / have eaten", "never / ate", "ever / has eaten", "already / eat"),
                correctIndex = 0,
                relatedModuleNumber = 10
            ),
            ExamQuestion(
                id = "a2_ex_g6",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Escolha gerúndio (-ing) ou infinitivo (to):",
                contextEn = "She is really good at ___ languages and decided ___ abroad.",
                options = listOf("learning / to study", "learn / studying", "to learn / to study", "learning / studying"),
                correctIndex = 0,
                relatedModuleNumber = 11
            ),
            ExamQuestion(
                id = "a2_ex_g7",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Complete a oração relativa e a voz passiva:",
                contextEn = "The smartphone ___ I bought ___ in Vietnam.",
                options = listOf("that / was made", "who / is make", "which / made", "where / was made"),
                correctIndex = 0,
                relatedModuleNumber = 13
            ),
            ExamQuestion(
                id = "a2_ex_g8",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Complete com o phrasal verb separável corretamente:",
                contextEn = "Your jacket is dirty. Please ___ before coming inside.",
                options = listOf("take it off", "take off it", "put off it", "turn off it"),
                correctIndex = 0,
                relatedModuleNumber = 16
            ),

            // Bloco 2: Reading (6)
            ExamQuestion(
                id = "a2_ex_r1",
                block = ExamBlockType.READING,
                promptPt = "Leia o comunicado da empresa e responda:",
                contextEn = "Hi Team, due to the system upgrade this Friday, everyone should back up their files before 4:00 p.m. You don't have to come to the office tomorrow morning; we'll work remotely.",
                options = listOf(
                    "Fazer backup até 16h de sexta e trabalhar remotamente na manhã seguinte.",
                    "Ir ao escritório obrigatoriamente às 4h da manhã.",
                    "Desligar os computadores na quinta-feira.",
                    "Não há atualização de sistema nesta semana."
                ),
                correctIndex = 0,
                relatedModuleNumber = 8
            ),
            ExamQuestion(
                id = "a2_ex_r2",
                block = ExamBlockType.READING,
                promptPt = "Leia a avaliação do hotel: Qual foi o ponto negativo?",
                contextEn = "Stayed 3 nights. The staff were extremely friendly and the breakfast was delicious. However, the room wasn't big enough for three suitcases and the elevator was out of order.",
                options = listOf(
                    "Quarto pequeno para três malas e elevador quebrado.",
                    "Equipe mal-educada e café ruim.",
                    "Localização muito longe do centro.",
                    "O preço cobrado foi errado."
                ),
                correctIndex = 0,
                relatedModuleNumber = 7
            ),
            ExamQuestion(
                id = "a2_ex_r3",
                block = ExamBlockType.READING,
                promptPt = "Leia a receita médica e responda:",
                contextEn = "Take one tablet every 8 hours with food. Do not drive if you feel dizzy. If symptoms don't improve after 4 days, contact your doctor.",
                options = listOf(
                    "Tomar 1 comprimido a cada 8h com comida e evitar dirigir se sentir tontura.",
                    "Tomar 4 comprimidos em jejum de manhã.",
                    "Continuar tomando por 1 mês mesmo sem sintomas.",
                    "Dirigir normalmente após o remédio."
                ),
                correctIndex = 0,
                relatedModuleNumber = 6
            ),
            ExamQuestion(
                id = "a2_ex_r4",
                block = ExamBlockType.READING,
                promptPt = "Leia o e-mail de compra online: O que o cliente quer?",
                contextEn = "Hello Support, I ordered a wireless keyboard on May 10, but when the parcel arrived yesterday, one key was broken. Since it is still under warranty, I'd like a replacement or a full refund.",
                options = listOf(
                    "Troca do teclado com defeito ou reembolso integral pela garantia.",
                    "Comprar um segundo teclado com desconto.",
                    "Cancelar o pedido antes do envio.",
                    "Mudar o endereço de entrega."
                ),
                correctIndex = 0,
                relatedModuleNumber = 9
            ),
            ExamQuestion(
                id = "a2_ex_r5",
                block = ExamBlockType.READING,
                promptPt = "Leia a biografia curta: O que mudou na vida de Elena?",
                contextEn = "Elena used to live in a small town and work at a bank. Two years ago she moved to Lisbon, learned coding, and now she enjoys working as a mobile developer.",
                options = listOf(
                    "Ela morava no interior e trabalhava em banco; hoje é desenvolvedora em Lisboa.",
                    "Ela sempre morou em Lisboa e trabalha em banco até hoje.",
                    "Ela não gosta de programar.",
                    "Ela se mudou para Lisboa há dez anos."
                ),
                correctIndex = 0,
                relatedModuleNumber = 2
            ),
            ExamQuestion(
                id = "a2_ex_r6",
                block = ExamBlockType.READING,
                promptPt = "Leia o convite: Quando e o que levar?",
                contextEn = "Hey guys! We're having a barbecue at my place this Sunday at 1:00 p.m. You don't need to bring meat—I've already bought everything. Just bring something cold to drink!",
                options = listOf(
                    "Domingo às 13h; levar apenas alguma bebida gelada.",
                    "Sábado à noite; levar carne e carvão.",
                    "Domingo às 13h; o anfitrião ainda não comprou nada.",
                    "Sexta-feira no parque."
                ),
                correctIndex = 0,
                relatedModuleNumber = 18
            ),

            // Bloco 3: Listening (6)
            ExamQuestion(
                id = "a2_ex_l1",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça o anúncio no aeroporto e escolha a alternativa correta:",
                audioText = "Attention passengers on flight two-oh-eight to Toronto. Your flight has been delayed by forty minutes due to heavy rain, and the gate has changed from A4 to C9.",
                options = listOf(
                    "Voo atrasou 40 minutos por chuva forte e mudou para o portão C9.",
                    "Voo foi cancelado definitivamente por neve.",
                    "Embarque antecipado no portão A4.",
                    "Bagagens devem ser retiradas no portão C9."
                ),
                correctIndex = 0,
                relatedModuleNumber = 7
            ),
            ExamQuestion(
                id = "a2_ex_l2",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça o diálogo no médico:",
                audioText = "Doctor, I've had a sore throat and a mild fever since Monday. Should I take antibiotics? Not yet—you should rest, drink warm tea, and take this syrup twice a day.",
                options = listOf(
                    "Está com dor de garganta e febre leve desde segunda; deve descansar e tomar xarope 2x ao dia.",
                    "Deve tomar antibióticos imediatamente por 10 dias.",
                    "Está com dor nas costas desde ontem.",
                    "O médico recomendou ir para a academia."
                ),
                correctIndex = 0,
                relatedModuleNumber = 6
            ),
            ExamQuestion(
                id = "a2_ex_l3",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça a conversa sobre planos:",
                audioText = "I was going to visit my cousin tonight, but she's working late, so I think I'll stay home and finish watching that documentary.",
                options = listOf(
                    "Ia visitar a prima, mas ela vai trabalhar até tarde; então vai ficar em casa vendo documentário.",
                    "Vai sair para jantar com a prima às 20h.",
                    "Vai trabalhar até tarde hoje à noite.",
                    "Já terminou de assistir ao documentário ontem."
                ),
                correctIndex = 0,
                relatedModuleNumber = 4
            ),
            ExamQuestion(
                id = "a2_ex_l4",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça a ligação telefônica de trabalho:",
                audioText = "Good morning, Tech Solutions. I'm sorry, Mr. Oliveira is in a meeting right now. Would you like to leave a message or reschedule for tomorrow morning?",
                options = listOf(
                    "Sr. Oliveira está em reunião; perguntou se quer deixar recado ou reagendar para amanhã de manhã.",
                    "Sr. Oliveira está de férias na próxima semana.",
                    "A empresa está fechada hoje.",
                    "Ela transferiu a ligação imediatamente."
                ),
                correctIndex = 0,
                relatedModuleNumber = 8
            ),
            ExamQuestion(
                id = "a2_ex_l5",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça o relato de experiência:",
                audioText = "Have you ever been to Edinburgh? Yes, I went there last autumn! The castle was built centuries ago, and the city is much quieter than London.",
                options = listOf(
                    "Já visitou Edimburgo no último outono e achou a cidade bem mais calma que Londres.",
                    "Nunca foi ao Reino Unido, mas quer ir a Londres.",
                    "Achou Edimburgo mais barulhenta que Londres.",
                    "Morou em Edimburgo durante dez anos."
                ),
                correctIndex = 0,
                relatedModuleNumber = 17
            ),
            ExamQuestion(
                id = "a2_ex_l6",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça o problema técnico:",
                audioText = "Every time I try to upload the attachment, the app freezes. I've already restarted my phone, but nothing happened.",
                options = listOf(
                    "O aplicativo trava ao enviar anexo, mesmo após reiniciar o celular.",
                    "A bateria acabou durante a ligação.",
                    "Esqueceu a senha do Wi-Fi.",
                    "O envio foi concluído com sucesso."
                ),
                correctIndex = 0,
                relatedModuleNumber = 14
            ),

            // Bloco 4: Writing (5)
            ExamQuestion(
                id = "a2_ex_w1",
                block = ExamBlockType.WRITING,
                promptPt = "Conte em inglês uma memória de viagem ou fim de semana passado usando Simple Past e pelo menos 1 frase com Past Continuous ('was/were + -ing').",
                rubricPt = "Nível A2: Uso correto de Simple Past + Past Continuous ('when/while') com coerência temporal.",
                relatedModuleNumber = 2
            ),
            ExamQuestion(
                id = "a2_ex_w2",
                block = ExamBlockType.WRITING,
                promptPt = "Compare duas cidades ou dois meios de transporte em inglês usando comparativos ('more... than', '-er') e pelo menos um superlativo ('the best/most...').",
                rubricPt = "Nível A2: Comparativos e superlativos formados corretamente sem 'more + -er'.",
                relatedModuleNumber = 3
            ),
            ExamQuestion(
                id = "a2_ex_w3",
                block = ExamBlockType.WRITING,
                promptPt = "Dê 3 conselhos de saúde ou produtividade para um amigo estressado usando 'should', 'shouldn't' e 'don't have to'.",
                rubricPt = "Nível A2: Emprego correto dos modais sem 'to' após modal e distinção correta de necessidade.",
                relatedModuleNumber = 5
            ),
            ExamQuestion(
                id = "a2_ex_w4",
                block = ExamBlockType.WRITING,
                promptPt = "Escreva um e-mail curto (50+ palavras) para um hotel pedindo informações sobre check-in antecipado e relatando um pedido especial.",
                rubricPt = "Nível A2: Estrutura de e-mail educada, uso de 'Could you...', vocabulário de viagem claro.",
                relatedModuleNumber = 18
            ),
            ExamQuestion(
                id = "a2_ex_w5",
                block = ExamBlockType.WRITING,
                promptPt = "Fale sobre 2 experiências que você já teve ('I have...') e 1 que nunca teve ('I have never...') explicando por que gostaria ou não.",
                rubricPt = "Nível A2: Uso correto de Present Perfect (have/has + particípio) com 'ever/never' e justificativa.",
                relatedModuleNumber = 10
            )
        )
    }

    val b1Exam: List<ExamQuestion> by lazy {
        listOf(
            // Bloco 1: Gramática (8)
            ExamQuestion(
                id = "b1_ex_g1",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Contraste Present Perfect Simple, Continuous e Simple Past:",
                contextEn = "I ___ in Madrid since 2021, and I ___ a new course last month.",
                options = listOf(
                    "have been living / started",
                    "live / have started",
                    "lived / started",
                    "have been living / have started"
                ),
                correctIndex = 0,
                relatedModuleNumber = 2
            ),
            ExamQuestion(
                id = "b1_ex_g2",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Ordene os dois eventos no passado com Past Perfect:",
                contextEn = "When we got to the station, the train ___ ten minutes earlier.",
                options = listOf("had already left", "has already left", "already left was", "was leaving"),
                correctIndex = 0,
                relatedModuleNumber = 3
            ),
            ExamQuestion(
                id = "b1_ex_g3",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Complete a 2nd Conditional e escolha o conector condicional:",
                contextEn = "If I ___ more time, I would help you—___ you prefer to finish it alone.",
                options = listOf("had / unless", "would have / if", "had / in case", "have / unless"),
                correctIndex = 0,
                relatedModuleNumber = 4
            ),
            ExamQuestion(
                id = "b1_ex_g4",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Escolha a forma exata de 'used to' / 'be used to' / 'get used to':",
                contextEn = "It was strange at first, but now I'm ___ early every day.",
                options = listOf("used to waking up", "used to wake up", "use to waking up", "getting use to wake up"),
                correctIndex = 0,
                relatedModuleNumber = 5
            ),
            ExamQuestion(
                id = "b1_ex_g5",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Transforme corretamente para Reported Speech:",
                contextEn = "\"Where did you buy that coat?\" -> She asked me where ___.",
                options = listOf(
                    "I had bought that coat",
                    "did I buy that coat",
                    "had I bought that coat",
                    "I buy that coat"
                ),
                correctIndex = 0,
                relatedModuleNumber = 6
            ),
            ExamQuestion(
                id = "b1_ex_g6",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Aplique o causativo 'have something done' e a passiva:",
                contextEn = "My laptop screen cracked, so I ___ yesterday while the software ___.",
                options = listOf(
                    "had it repaired / was being updated",
                    "repaired it myself / updated",
                    "had repaired it / was updating",
                    "got it repair / has been updated"
                ),
                correctIndex = 0,
                relatedModuleNumber = 7
            ),
            ExamQuestion(
                id = "b1_ex_g7",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Escolha o conector correto entre cláusula e substantivo:",
                contextEn = "___ the heavy rain, the outdoor concert went ahead, ___ surprised everyone.",
                options = listOf("Despite / which", "Although / that", "Despite / that", "In spite / what"),
                correctIndex = 0,
                relatedModuleNumber = 8
            ),
            ExamQuestion(
                id = "b1_ex_g8",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Complete com a regência e o phrasal verb corretos:",
                contextEn = "I'm really looking forward to ___ you! Please don't ___ the meeting again.",
                options = listOf("seeing / put off", "see / put away", "seeing / take after", "see / bring up"),
                correctIndex = 0,
                relatedModuleNumber = 9
            ),

            // Bloco 2: Reading (6)
            ExamQuestion(
                id = "b1_ex_r1",
                block = ExamBlockType.READING,
                promptPt = "Leia o artigo sobre trabalho híbrido e identifique a conclusão principal:",
                contextEn = "While remote work saves commuting time and boosts individual focus, several surveys show that junior employees learn slower without spontaneous office interactions. Consequently, many firms are adopting a three-day office policy rather than full-remote setups.",
                options = listOf(
                    "Muitas empresas adotaram modelos híbridos para equilibrar foco individual e mentoria presencial.",
                    "O trabalho remoto reduziu totalmente a produtividade de todos os funcionários.",
                    "Nenhuma empresa permite mais trabalho de casa.",
                    "Funcionários juniores preferem trabalhar 100% isolados."
                ),
                correctIndex = 0,
                relatedModuleNumber = 14
            ),
            ExamQuestion(
                id = "b1_ex_r2",
                block = ExamBlockType.READING,
                promptPt = "Leia o relato de viagem: Por que o autor recomendou comprar seguro?",
                contextEn = "I used to skip travel insurance to save money. However, when my connecting flight was canceled in Frankfurt and my luggage went missing for three days, the policy covered my hotel and clothes. Without it, I would have spent hundreds of euros.",
                options = listOf(
                    "Porque o seguro reembolsou hotel e roupas quando seu voo foi cancelado e a mala extraviou.",
                    "Porque o seguro garantiu upgrade para a primeira classe.",
                    "Porque ele nunca teve imprevistos em viagens.",
                    "Porque a companhia aérea recusou qualquer passagem nova."
                ),
                correctIndex = 0,
                relatedModuleNumber = 10
            ),
            ExamQuestion(
                id = "b1_ex_r3",
                block = ExamBlockType.READING,
                promptPt = "Leia o e-mail corporativo: O que Marina sugere?",
                contextEn = "Hi David, thanks for sending the draft. I see your point about launching early, yet our QA team found two security bugs that haven't been fixed. Could we push the release to Tuesday so we don't risk customer trust?",
                options = listOf(
                    "Adiar o lançamento para terça-feira até corrigirem dois bugs de segurança.",
                    "Lançar imediatamente mesmo com os bugs.",
                    "Cancelar o projeto por falta de orçamento.",
                    "Substituir toda a equipe de QA."
                ),
                correctIndex = 0,
                relatedModuleNumber = 11
            ),
            ExamQuestion(
                id = "b1_ex_r4",
                block = ExamBlockType.READING,
                promptPt = "Leia a resenha do livro: Qual foi a opinião crítica?",
                contextEn = "Although the opening chapters feel somewhat predictable, the second half delivers a gripping twist that forces readers to question the narrator's motives. It's definitely worth reading.",
                options = listOf(
                    "Começa previsível, mas a segunda metade tem uma reviravolta envolvente.",
                    "O livro inteiro é entediante e não vale a pena.",
                    "Os primeiros capítulos são melhores que o final.",
                    "O enredo não possui reviravoltas."
                ),
                correctIndex = 0,
                relatedModuleNumber = 17
            ),
            ExamQuestion(
                id = "b1_ex_r5",
                block = ExamBlockType.READING,
                promptPt = "Leia a nota sobre sustentabilidade: O que significa 'single-use' no texto?",
                contextEn = "Supermarkets in the region have started charging for plastic bags. In addition, local cafés offer discounts to customers who bring reusable cups instead of relying on single-use containers.",
                options = listOf(
                    "Descartáveis de uso único.",
                    "Recipientes de vidro vitalícios.",
                    "Copos gratuitos oferecidos pela prefeitura.",
                    "Embalagens exclusivas para café gelado."
                ),
                correctIndex = 0,
                relatedModuleNumber = 15
            ),
            ExamQuestion(
                id = "b1_ex_r6",
                block = ExamBlockType.READING,
                promptPt = "Leia sobre psicologia no trabalho: Qual conselho é dado?",
                contextEn = "Instead of holding a grudge after a tense meeting, try clearing the air privately within 24 hours. Most workplace friction stems from misunderstood expectations rather than bad intentions.",
                options = listOf(
                    "Conversar em particular logo para esclarecer mal-entendidos em vez de guardar rancor.",
                    "Ignorar colegas por semanas após discussões.",
                    "Levar toda discordância diretamente à imprensa.",
                    "Mudar de emprego a cada conflito."
                ),
                correctIndex = 0,
                relatedModuleNumber = 16
            ),

            // Bloco 3: Listening (6)
            ExamQuestion(
                id = "b1_ex_l1",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça a entrevista e identifique o que a candidata destaca:",
                audioText = "I've been managing remote product teams for four years. One challenge I overcame was aligning three time zones by introducing clear written updates, which cut meeting hours by thirty percent.",
                options = listOf(
                    "Gerencia times remotos há 4 anos e reduziu reuniões em 30% com atualizações escritas.",
                    "Prefere reuniões diárias de 3 horas em todos os fusos.",
                    "Nunca trabalhou com equipes remotas antes.",
                    "Aumentou o número de reuniões em 30%."
                ),
                correctIndex = 0,
                relatedModuleNumber = 11
            ),
            ExamQuestion(
                id = "b1_ex_l2",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça o diálogo sobre um problema de viagem:",
                audioText = "I'm afraid your hotel room isn't ready yet because the previous guests checked out late. However, you can leave your luggage with us and enjoy complimentary coffee while it's being cleaned.",
                options = listOf(
                    "O quarto ainda está sendo limpo; ofereceram guarda-volumes e café cortesia.",
                    "A reserva foi cancelada por falta de pagamento.",
                    "O hotel cobra extra para guardar malas.",
                    "Os hóspedes anteriores ainda vão ficar mais duas noites."
                ),
                correctIndex = 0,
                relatedModuleNumber = 10
            ),
            ExamQuestion(
                id = "b1_ex_l3",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça a dedução entre amigos:",
                audioText = "The lights are off and Tom's car isn't in the driveway, so he can't be at home. He might have gone to the gym, or maybe he's still stuck in traffic.",
                options = listOf(
                    "Tom certamente não está em casa; pode ter ido à academia ou estar preso no trânsito.",
                    "Tom definitivamente está dormindo lá dentro.",
                    "O carro do Tom quebrou na garagem.",
                    "Tom viajou para outro país ontem."
                ),
                correctIndex = 0,
                relatedModuleNumber = 5
            ),
            ExamQuestion(
                id = "b1_ex_l4",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça a notícia sobre tecnologia:",
                audioText = "According to a new report, consumers are becoming increasingly concerned about data privacy. As a result, several tech startups are redesigning their apps so that personal files are stored locally rather than uploaded to remote servers.",
                options = listOf(
                    "Startups estão redesenhando apps para guardar dados localmente por preocupação com privacidade.",
                    "Consumidores querem enviar todos os arquivos para servidores públicos.",
                    "Startups proibiram o uso de celulares.",
                    "A privacidade digital deixou de ser relevante."
                ),
                correctIndex = 0,
                relatedModuleNumber = 14
            ),
            ExamQuestion(
                id = "b1_ex_l5",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça sobre hábitos passados e atuais:",
                audioText = "When I first moved to London, I couldn't get used to the dark winter afternoons, and I used to miss Brazilian beaches every single day. Now I actually enjoy cozy cafés on rainy evenings.",
                options = listOf(
                    "No início não se acostumava ao inverno e sentia falta das praias, mas hoje curte cafés em noites chuvosas.",
                    "Ainda odeia o clima de Londres e voltou ao Brasil.",
                    "Sempre amou tardes escuras de inverno desde o primeiro dia.",
                    "Nunca morou fora do Brasil."
                ),
                correctIndex = 0,
                relatedModuleNumber = 5
            ),
            ExamQuestion(
                id = "b1_ex_l6",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça o recado reportado:",
                audioText = "Hey, Carla called while you were out. She told me to remind you that the budget proposal must be approved by Friday afternoon, and she asked if you could send her the final figures tonight.",
                options = listOf(
                    "Carla lembrou que o orçamento precisa ser aprovado até sexta à tarde e pediu os números hoje à noite.",
                    "Carla cancelou a proposta de orçamento.",
                    "Carla disse que não precisa de aprovação antes do próximo mês.",
                    "Carla pediu para ligar para ela na segunda."
                ),
                correctIndex = 0,
                relatedModuleNumber = 6
            ),

            // Bloco 4: Writing (5)
            ExamQuestion(
                id = "b1_ex_w1",
                block = ExamBlockType.WRITING,
                promptPt = "Escreva um parágrafo (60+ palavras) contando uma mudança importante na sua vida nos últimos 3 anos, contrastando Present Perfect e Simple Past.",
                rubricPt = "Nível B1: Contraste correto entre ações com data definida (Simple Past) e duração/experiência contínua (Present Perfect / Continuous).",
                relatedModuleNumber = 1
            ),
            ExamQuestion(
                id = "b1_ex_w2",
                block = ExamBlockType.WRITING,
                promptPt = "Responda ao dilema: 'If you could change one thing about how cities work today, what would you change and why?' (Use 2nd Conditional + conectores).",
                rubricPt = "Nível B1: Estrutura correta de 2nd Conditional ('If + Past, would + base') e justificativa coerente com conectores.",
                relatedModuleNumber = 4
            ),
            ExamQuestion(
                id = "b1_ex_w3",
                block = ExamBlockType.WRITING,
                promptPt = "Escreva uma reclamação formal curta (60+ palavras) para uma companhia aérea após um atraso de 6 horas que fez você perder um compromisso.",
                rubricPt = "Nível B1: Registro educado e firme, relato claro no passado (incluindo voz passiva ou Past Perfect se aplicável) e pedido objetivo.",
                relatedModuleNumber = 10
            ),
            ExamQuestion(
                id = "b1_ex_w4",
                block = ExamBlockType.WRITING,
                promptPt = "Dê sua opinião sobre trabalho remoto vs. presencial (70+ palavras), usando pelo menos dois conectores de contraste/adição (although, despite, however, furthermore).",
                rubricPt = "Nível B1: Argumentação equilibrada, uso correto de conectores sem erros graves de pontuação/estrutura.",
                relatedModuleNumber = 12
            ),
            ExamQuestion(
                id = "b1_ex_w5",
                block = ExamBlockType.WRITING,
                promptPt = "Descreva uma experiência de aprendizado difícil usando pelo menos 2 phrasal verbs (ex: give up, figure out, keep on, get used to) com sentido correto.",
                rubricPt = "Nível B1: Uso natural e gramaticalmente correto dos phrasal verbs escolhidos.",
                relatedModuleNumber = 9
            )
        )
    }
}

package com.example.data

import com.example.model.CefrLevel
import com.example.model.LessonBlueprint
import com.example.model.ModuleBlueprint

internal object CurriculumCatalogPart2 {

    private data class ModuleSeed(
        val titlePt: String,
        val descriptionPt: String,
        val lessons: List<Pair<String, String>>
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

    val b2Modules: List<ModuleBlueprint> by lazy {
        buildLevelModules(
            level = CefrLevel.B2,
            preloadedIds = mapOf(
                1 to "b2_u1_l1",
                2 to "b2_u1_l2",
                3 to "b2_u2_l1",
                4 to "b2_u2_l2",
                5 to "b2_u3_l1",
                6 to "b2_u3_l2"
            ),
            seeds = listOf(
                ModuleSeed(
                    "Módulo 1: Fluência Estrutural B2 & Condicionais Mistas",
                    "3rd Conditional, Mixed Conditionals, Modais Perfeitos e Inglês Corporativo.",
                    listOf(
                        "3rd Conditional: Hipóteses Irreais no Passado" to "If + Past Perfect, would have + particípio",
                        "Mixed Conditionals: Passado Afetando o Presente" to "If I had studied medicine, I would be a doctor now",
                        "Modais Perfeitos: Should Have, Might Have, Could Have" to "Arrependimento, possibilidade e crítica no passado",
                        "Dedução Passada: Must Have vs. Can't Have" to "Certeza lógica sobre eventos passados",
                        "Reported Speech Avançado com Reporting Verbs" to "Accuse of, apologize for, insist on, deny + -ing",
                        "Expressões Idiomáticas de Alta Frequência" to "Bite the bullet, cut corners, hit the nail on the head",
                        "Present Perfect Continuous vs. Past Perfect Continuous" to "Continuidade até agora vs. antes de um marco passado",
                        "Inglês Corporativo: Alinhamento Estratégico" to "Stakeholder, deliverable, bottleneck, pivot",
                        "Debates Estruturados: Concession & Refutation" to "Granted that..., nevertheless...",
                        "Roleplay Executivo: Negociando Prazos Críticos" to "Justificando atrasos e propondo alternativas"
                    )
                ),
                ModuleSeed(
                    "Módulo 2: Future Continuous & Future Perfect",
                    "Precisão temporal ao projetar metas, entregas e previsões complexas.",
                    listOf(
                        "Future Continuous (Will be + -ing)" to "Ações em andamento em ponto específico do futuro",
                        "Future Perfect (Will have + particípio)" to "Ações já concluídas antes de um prazo futuro",
                        "Future Perfect Continuous (Will have been + -ing)" to "Duração acumulada até uma data futura",
                        "By the time / By next month / Within a year" to "Marcadores exatos para futuros perfeitos",
                        "Be about to / Be due to / Be bound to" to "Imediação, agenda oficial e alta probabilidade",
                        "Be supposed to vs. Be expected to" to "Expectativas sociais e profissionais",
                        "Futuro no Passado (Was going to / Would)" to "Planos frustrados ou previsões vistas do passado",
                        "Projetando Metas de Carreira em 5 Anos" to "Aplicando Future Perfect em entrevistas",
                        "Cronogramas e Roadmaps de Projeto" to "Apresentando entregas trimestrais",
                        "Simulação: Reunião de Planejamento Anual" to "Combinando todas as formas de futuro B2"
                    )
                ),
                ModuleSeed(
                    "Módulo 3: Wish, If Only & Estruturas de Arrependimento",
                    "Desejos no presente, passado, irritação e preferência hipotética.",
                    listOf(
                        "Wish / If only + Past Simple (Presente Irreal)" to "I wish I spoke French fluently",
                        "Wish / If only + Past Perfect (Passado Irreal)" to "I wish I hadn't missed that flight",
                        "Wish + Would para Irritação e Mudança de Comportamento" to "I wish you would stop interrupting me",
                        "It's high time / It's about time + Past Simple" to "Já passou da hora de agir",
                        "Would rather + Sujeito + Past Simple" to "I'd rather you didn't tell anyone",
                        "Suppose / What if + Past Perfect" to "E se tivéssemos escolhido outro caminho?",
                        "Avaliando Decisões Históricas e Empresariais" to "Contrafactuais analíticos",
                        "Expressando Empatia com Erros Alheios" to "Anyone could have made that mistake",
                        "Lendo Crônicas Sobre Escolhas de Vida" to "Nuances emocionais de regret e relief",
                        "Roleplay: Retrospectiva de Projeto (Post-Mortem)" to "Analisando o que poderia ter sido diferente"
                    )
                ),
                ModuleSeed(
                    "Módulo 4: Particípio Presente & Passado (Participle Clauses)",
                    "Reduzindo orações longas para escrever e falar com concisão nativa.",
                    listOf(
                        "Reduced Relative Clauses (-ing e -ed)" to "The man talking to Ana / The report written by Pedro",
                        "Participle Clauses de Tempo e Causa" to "Having finished the report, she went home",
                        "Starting with -ed (Voz Passiva Concisa)" to "Built in 1920, the theater still attracts crowds",
                        "Having been + Particípio (Anterioridade Passiva)" to "Having been warned twice, he became cautious",
                        "Dangling Participles (Erro Que Nativos Notam)" to "Garantindo o mesmo sujeito nas duas orações",
                        "Preposições + Particípio (On arriving, After leaving)" to "Transições elegantes em textos B2",
                        "Descrevendo Imagens, Gráficos e Relatórios" to "Condensando dados sem verbos repetitivos",
                        "Transformando Orações Longas em Frases Executivas" to "Edição de estilo para e-mails e artigos",
                        "Lendo Artigos da The Economist / BBC (Adaptados B2)" to "Reconhecendo particípios em jornalismo",
                        "Oficina de Reescrita Concisa B2" to "Reduzindo um texto em 30% mantendo 100% do sentido"
                    )
                ),
                ModuleSeed(
                    "Módulo 5: Voz Passiva Impessoal & Estruturas Avançadas",
                    "Reporting passive, need + -ing e passiva com infinitivo perfeito.",
                    listOf(
                        "It is believed / claimed / alleged that..." to "Distanciamento jornalístico e acadêmico",
                        "Sujeito + is said to / is thought to have..." to "She is believed to have left the country",
                        "Need + -ing / Need to be + Particípio" to "The software needs updating",
                        "Get + Past Participle em Contextos Informais" to "Got promoted, got stuck, got fired, got robbed",
                        "Causativos: Have / Get / Make / Let / Force" to "Controle de agência e permissão",
                        "Voz Passiva com Phrasal Verbs (Keep the Particle!)" to "The meeting was called off / He was laughed at",
                        "Evitando Passiva Artificial Quando a Ativa É Melhor" to "Clareza comunicativa em negócios",
                        "Redigindo Comunicados de Imprensa e Notas Oficiais" to "Tom objetivo e neutro",
                        "Analisando Fatos vs. Rumores em Notícias" to "Marcadores de evidência indireta",
                        "Simulação: Briefing de Crise Corporativa" to "Explicando medidas tomadas e investigações"
                    )
                ),
                ModuleSeed(
                    "Módulo 6: Gerúndio vs. Infinitivo (Mudança de Sentido B2)",
                    "Regret, try, forget, mean, go on e infinitivos perfeitos.",
                    listOf(
                        "Try + -ing vs. Try + to" to "Experimentar método vs. fazer esforço difícil",
                        "Regret + -ing vs. Regret + to" to "Arrepender-se do passado vs. lamentar dar má notícia",
                        "Forget / Remember + -ing vs. to" to "Memória passada vs. dever futuro",
                        "Mean + -ing vs. Mean + to" to "Implicar consequência vs. ter intenção",
                        "Go on + -ing vs. Go on + to" to "Continuar o mesmo vs. passar para nova etapa",
                        "Verbos de Percepção (See/Hear + Objeto + Base vs. -ing)" to "Ação completa vs. ação em andamento",
                        "Infinitivo Contínuo e Perfeito (To be doing / To have done)" to "She seems to have forgotten",
                        "Gerúndio Perfeito e Passivo (Having done / Being asked)" to "I appreciate being invited",
                        "Substantivos e Adjetivos + Infinitivo ou Preposição" to "Reluctance to, capability of + -ing",
                        "Bateria de Precisão Verbal B2" to "Escolhendo o padrão exato em 12 contextos reais"
                    )
                ),
                ModuleSeed(
                    "Módulo 7: Inglês Corporativo, Liderança & Negócios",
                    "Reuniões estratégicas, gestão de projetos, KPIs e negociação.",
                    listOf(
                        "Vocabulário de Finanças Corporativas e KPIs" to "ROI, revenue, margin, forecast, break-even",
                        "Gestão Ágil, Produtos e Tecnologia" to "Sprint, backlog, milestone, scope creep, deployment",
                        "Conduzindo Reuniões de Alto Impacto" to "Setting the agenda, keeping on track, wrapping up",
                        "Negociação: Concessões e Condições (Win-Win)" to "We'd be willing to... provided that you...",
                        "Feedback Difícil e Gestão de Desempenho" to "Constructive criticism, alignment, accountability",
                        "E-mails Executivos: Direto ao Ponto (BLUF)" to "Bottom Line Up Front e tom diplomático",
                        "Pitch de Vendas e Proposta de Valor" to "Pain point, value proposition, differentiation",
                        "Liderança Cross-Cultural em Times Globais" to "Comunicação direta vs. indireta",
                        "Apresentando Resultados Trimestrais (QBR)" to "Drivers of growth, headwinds, next steps",
                        "Roleplay B2: Renegociando Escopo e Orçamento" to "Defendendo ROI sem perder o cliente"
                    )
                ),
                ModuleSeed(
                    "Módulo 8: Debates, Persuasão & Pensamento Crítico",
                    "Estruturando ensaios, falácias lógicas, nuance e contra-argumentos.",
                    listOf(
                        "Marcadores de Contraste Avançados (Whereas, Albeit, Notwithstanding)" to "Uso preciso em fala e escrita",
                        "Concessão Estratégica (While I acknowledge that...)" to "Fortalecendo seu argumento ao prever objeções",
                        "Causa e Consequência Sofisticadas (Stem from, Give rise to)" to "Verbos causais elegantes",
                        "Hedging: Evitando Generalizações Absolutas" to "Arguably, tends to, to a certain extent",
                        "Identificando Vieses e Falácias em Textos" to "Cherry-picking, straw man, false dilemma",
                        "Conectores de Enfatização e Clareza (Indeed, Notably, In fact)" to "Destacando pontos decisivos",
                        "Comparando Modelos Econômicos e Educacionais" to "Análise comparativa equilibrada",
                        "Escrevendo Ensaios Dissertativos B2 (For & Against)" to "Tese, argumentos, refutação e síntese",
                        "Respondendo Perguntas Hostis em Q&A" to "Mantendo calma e reformulando a premissa",
                        "Debate B2: Regulação da Inteligência Artificial" to "Argumentação de 3 turnos em alto nível"
                    )
                ),
                ModuleSeed(
                    "Módulo 9: Expressões Idiomáticas & Linguagem Figurada B2",
                    "Idioms usados diariamente em reuniões, filmes e imprensa.",
                    listOf(
                        "Idioms de Negócios e Decisão" to "Ballpark figure, touch base, think outside the box, back to the drawing board",
                        "Idioms de Esforço e Superação" to "Go the extra mile, get the hang of, burn the midnight oil",
                        "Idioms de Comunicação e Clareza" to "Beat around the bush, get straight to the point, read between the lines",
                        "Idioms de Risco e Incerteza" to "Up in the air, on thin ice, cross that bridge when we come to it",
                        "Metáforas de Tempo e Dinheiro" to "Time flies, cost an arm and a leg, pay off",
                        "Metáforas Esportivas no Inglês Corporativo" to "Level playing field, drop the ball, move the goalposts",
                        "Binômios Fixos (Binomials)" to "Pros and cons, trial and error, sooner or later, give and take",
                        "Símiles Naturais (As clear as crystal, Sleep like a log)" to "Comparações expressivas",
                        "Quando Usar e Quando Evitar Idioms" to "Adequação de registro em reuniões internacionais",
                        "Roleplay Idiomático: Almoço com Parceiros" to "Conversa fluida com expressões naturais"
                    )
                ),
                ModuleSeed(
                    "Módulo 10: Phrasal Verbs Complexos & 3-Part Phrasals B2",
                    "Dominando phrasal verbs abstratos e de múltiplas interpretações.",
                    listOf(
                        "Phrasal Verbs com Múltiplos Sentidos (Take off, Make up, Work out)" to "Contexto decidindo o significado",
                        "3-Part Phrasals Essenciais (Come up against, Put up with, Live up to)" to "Uso natural em argumentação",
                        "Get away with, Get down to, Get round to" to "Impunidade, foco e procrastinação",
                        "Fall through, Pull off, Stand out, Back down" to "Sucesso, fracasso e negociação",
                        "Substantivos Derivados de Phrasal Verbs" to "Breakthrough, setback, outcome, turnover, startup",
                        "Adjetivos Derivados de Phrasal Verbs" to "Outspoken, worn-out, rundown, laid-back",
                        "Phrasal Verbs em Economia e Política" to "Clamp down on, phase out, bail out, scale back",
                        "Phrasal Verbs de Relacionamento e Confiança" to "Let down, drift apart, open up, fall out",
                        "Substituindo Phrasal Verbs por Verbos Latinos Formais" to "Put off vs. postpone / Find out vs. ascertain",
                        "Desafio Lexical B2: Duplo Registro (Coloquial vs. Formal)" to "Alternando com precisão"
                    )
                ),
                ModuleSeed(
                    "Módulo 11: Collocations de Alto Rendimento B2",
                    "Combinações naturais que separam quem traduz do português de quem pensa em inglês.",
                    listOf(
                        "Collocations com Advérbio + Adjetivo" to "Deeply concerned, bitterly disappointed, highly unlikely",
                        "Collocations com Verbo + Substantivo (Beyond Make/Do)" to "Pose a threat, raise awareness, bridge the gap",
                        "Collocations de Pesquisa e Dados" to "Conduct a survey, yield results, draw a conclusion",
                        "Collocations de Problema e Solução" to "Tackle an issue, alleviate poverty, mitigate risk",
                        "Collocations de Sucesso e Fracasso" to "Achieve a milestone, suffer a setback, exceed expectations",
                        "Collocations de Tempo e Mudança" to "Undergo a transformation, stand the test of time",
                        "Collocations Fortes vs. Fracas" to "Por que 'heavy rain' soa nativo e 'strong rain' não",
                        "Corrigindo Interferências Lexicais do Português" to "Take a decision -> make a decision / Do a party -> throw a party",
                        "Enriquecendo Textos com Collocations Naturais" to "Substituindo adjetivos genéricos ('good/bad/big')",
                        "Redação Analítica B2 Usando 10 Collocations-Alvo" to "Precisão estilística imediata"
                    )
                ),
                ModuleSeed(
                    "Módulo 12: Ciência, Inovação, Economia & Atualidades",
                    "Vocabulário temático avançado para compreender notícias e documentários.",
                    listOf(
                        "Economia, Inflação e Mercado Global" to "Interest rates, supply chain, recession, purchasing power",
                        "Ciência, Método Científico e Evidência" to "Hypothesis, peer-reviewed, correlation vs. causation",
                        "Biotecnologia, Saúde e Ética" to "Clinical trial, genetics, breakthrough, regulation",
                        "Energia, Transição Verde e Geopolítica" to "Grid, emissions, subsidy, energy independence",
                        "Mercado de Trabalho do Futuro" to "Reskilling, gig economy, automation, talent shortage",
                        "Urbanismo e Cidades Inteligentes" to "Infrastructure, congestion, gentrification, sustainability",
                        "Lendo Reportagens Investigativas (Inference)" to "Entendendo o que está implícito nas entrelinhas",
                        "Escrevendo Relatórios Executivos de Tendências" to "Síntese de dados e recomendações",
                        "Listening: Palestras Estilo TED Talks (B2)" to "Acompanhando raciocínios longos e exemplos",
                        "Apresentação: Analisando Uma Tendência Global" to "Estrutura persuasiva com dados"
                    )
                ),
                ModuleSeed(
                    "Módulo 13: Coesão, Referência & Conectores Discursivos",
                    "Substituição, elipse e organização lógica de parágrafos.",
                    listOf(
                        "Referência Pronominal Clara (This, That, Such, The Former/Latter)" to "Evitando ambiguidades em textos longos",
                        "Substituição com Do, So, One, Neither" to "If so, if not, I hope so, I don't think so",
                        "Elipse Natural na Fala e Escrita" to "She wanted to leave, and (she) did",
                        "Conectores de Sequência e Reformulação" to "In other words, that is to say, to put it mildly",
                        "Conectores de Exemplificação e Ênfase" to "Namely, particularly, above all",
                        "Paralelismo Gramatical (Parallel Structure)" to "Simetria em listas e comparações",
                        "Transição Suave Entre Parágrafos (Topic Sentences)" to "Guiando o leitor sem saltos bruscos",
                        "Pontuação Avançada: Ponto e Vírgula e Travessões" to "Uso elegante de semicolon e em-dash",
                        "Editando Redações B2 para Clareza Máxima" to "Eliminando redundâncias e frases soltas",
                        "Oficina de Ensaio B2 (200 Palavras)" to "Coesão e coerência impecáveis"
                    )
                ),
                ModuleSeed(
                    "Módulo 14: Ênfase, Fronting & Introdução às Inversões",
                    "Destacando informações importantes na frase com estilo.",
                    listOf(
                        "Auxiliar Do/Does/Did Enfático na Afirmativa" to "I DO appreciate your help / She DID call",
                        "Cleft Sentences com It (It was X who/that...)" to "It was Pedro who solved the bug",
                        "Cleft Sentences com What (What I need is...)" to "What matters most is consistency",
                        "Fronting para Efeito Dramático ou Contraste" to "Smart he may be, but careful he isn't",
                        "Introdução à Inversão Negativa (Never have I...)" to "Never have I seen such dedication",
                        "Not only... but also (Com e Sem Inversão)" to "Not only did they finish early, they also...",
                        "So / Such no Início da Frase" to "Such was the demand that servers crashed",
                        "Ênfase na Fala com Entonação Contrastiva" to "Stress mudando o foco da pergunta",
                        "Aplicando Ênfase em Discursos e Vendas" to "Tornando mensagens memoráveis",
                        "Roleplay: Defesa de Projeto com Cleft Sentences" to "Destacando responsáveis e prioridades"
                    )
                ),
                ModuleSeed(
                    "Módulo 15: Preposições Complexas & Regência Avançada",
                    "Dominando preposições após adjetivos, substantivos e verbos B2.",
                    listOf(
                        "Substantivos + Preposições Fixas" to "Demand for, solution to, attitude towards, impact on",
                        "Adjetivos + Preposições Difíceis" to "Capable of, accustomed to, aware of, liable for",
                        "Verbos + Preposições com Mudança de Sentido" to "Consist of vs. consist in / Agree with vs. agree on",
                        "Preposições Compostas Formais" to "In accordance with, on behalf of, with regard to, prior to",
                        "In time vs. On time / At the end vs. In the end" to "Pares clássicos que decidem notas",
                        "Made of vs. Made from vs. Made out of" to "Transformação física vs. química",
                        "Between vs. Among / Like vs. As" to "Precisão estrutural B2",
                        "By + Meios / With + Instrumento / For + Propósito" to "Diferenças finas em contexto",
                        "Preposição + Which / Whom em Textos Formais" to "The basis on which we decide",
                        "Desafio de Regência B2 (20 Lacunas Reais)" to "Zero erros preposicionais"
                    )
                ),
                ModuleSeed(
                    "Módulo 16: Pronúncia, Ritmo, Entonação & Connected Speech B2",
                    "Eliminando sotaque que atrapalha compreensão e dominando stress de palavras.",
                    listOf(
                        "Word Stress em Palavras Longas e Mudança Classe" to "PREsent (n) vs. preSENT (v) / PHOtograph vs. phoTOgraphy",
                        "O Schwa (/ə/) e Sílabas Átonas" to "O segredo nº 1 do ritmo inglês natural",
                        "Flap T Americano e Glottal Stop" to "Water, better, mountain, button",
                        "Sibilantes e Finais Consonantais (Past -ed e Plurais)" to "Evitando vogal fantasma ('worked-i')",
                        "Weak Forms de Auxiliares e Preposições" to "Can /kən/, to /tə/, of /əv/, have /əv/",
                        "Intrusive /r/, /j/ e /w/ na Ligação de Vogais" to "Go_away / See_it",
                        "Entonação para Soar Educado vs. Ríspido" to "Evitando parecer seco sem querer",
                        "Marcadores de Pausa e Ritmo em Apresentações" to "Chunking (pausas por blocos de sentido)",
                        "Shadowing de Entrevista Executiva" to "Imitando prosódia e velocidade nativa",
                        "Autoavaliação Oral: Lendo e Falando com Clareza B2" to "Pronúncia testada com feedback"
                    )
                ),
                ModuleSeed(
                    "Módulo 17: Compreensão Auditiva Profunda & Inferência",
                    "Captando intenções, sarcasmo, pressupostos e múltiplos falantes.",
                    listOf(
                        "Identificando Acordo e Desacordo Sutil em Debates" to "Expressões indiretas de discordância",
                        "Captando Ironia e Understatement Britânico" to "That's not ideal (= desastre total)",
                        "Acompanhando Palestras Acadêmicas e Anotações" to "Sinais de estrutura: Turning now to...",
                        "Distinguindo Fato, Opinião e Especulação no Áudio" to "Modais e advérbios epistêmicos",
                        "Lidando com Sotaques Regionais (Escocês, Irlandês, Sul EUA)" to "Adaptação auditiva ampla",
                        "Entendendo Diálogos Rápidos com Interrupções" to "Acompanhando troca de turnos",
                        "Inferindo Vocabulário Desconhecido Pelo Contexto Auditivo" to "Sem travar ao ouvir palavra nova",
                        "Listening de Noticiários de Rádio e Economia" to "Densidade alta de informação",
                        "Resumo Oral Após Ouvir Uma Única Vez" to "Retenção e síntese imediata",
                        "Simulado Auditivo Completo Nível B2" to "6 faixas de compreensão complexa"
                    )
                ),
                ModuleSeed(
                    "Módulo 18: Leitura Crítica & Escrita de Gêneros B2",
                    "Essays, reports, proposals, formal letters e reviews.",
                    listOf(
                        "Gênero 1: Argumentative Essay (Tese e Antítese)" to "Estrutura de 4 parágrafos de nível internacional",
                        "Gênero 2: Business Report (Relatório com Subtítulos)" to "Findings, analysis, recommendations",
                        "Gênero 3: Formal Proposal (Proposta de Projeto)" to "Justificando orçamento e impacto",
                        "Gênero 4: Letter of Complaint / Application" to "Registro formal impecável sem gírias",
                        "Gênero 5: Critical Article & Review" to "Engajando o leitor com voz autoral",
                        "Parafraseando sem Plagiar nem Distorcer" to "Trocando estrutura sintática e léxico",
                        "Identificando Tom do Autor (Objetivo, Crítico, Irônico)" to "Análise de escolhas lexicais",
                        "Leitura Rápida de Contratos e Termos Corporativos" to "Cláusulas de responsabilidade e rescisão",
                        "Revisão e Autocorreção de Rascunhos (Checklist B2)" to "Concordância, artigos, pontuação e registro",
                        "Oficina Prática: Produção Escrita Cronometrada B2" to "Treino direto para o Bloco 4 do Exame B2"
                    )
                ),
                ModuleSeed(
                    "Módulo 19: Blindagem Contra Erros Brasileiros B2",
                    "Erros sutis que travam alunos intermediários antes do C1.",
                    listOf(
                        "Artigo The em Substantivos Abstratos e Gerais" to "Life is short / Society needs (sem 'the'!)",
                        "Advérbios no Meio da Frase vs. Fim" to "I really like it (nunca 'I like very much it')",
                        "Falsos Amigos Executivos (Actual, Eventually, Comprehensive, Support)" to "Precisão lexical corporativa",
                        "Substantivos Incontáveis B2 (Equipment, Research, Feedback, Evidence)" to "Zero plural nesses termos!",
                        "Subjuntivo vs. Infinitivo Após Suggest, Recommend, Demand" to "I suggest that he go / suggest going",
                        "Relative Clauses sem Pronome Redundante" to "The man I met (nunca 'the man who I met him')",
                        "Diferença Entre Raise vs. Rise / Lie vs. Lay" to "Verbos transitivos vs. intransitivos",
                        "Uso Correto de Unless, Provided that, Even though vs. Even if" to "Condição vs. concessão real",
                        "Correção de 15 Frases Reais de Brasileiros B2" to "Diagnóstico cirúrgico",
                        "Polimento Estilístico: De Correto para Natural" to "Soando fluido sem esforço para o ouvinte"
                    )
                ),
                ModuleSeed(
                    "Módulo 20: Consolidação & Pré-Certificação B2",
                    "Revisão das 6.000 palavras B2 e simulado para o Exame Oficial B2 -> C1.",
                    listOf(
                        "Check-up B2: Condicionais Mistas e Modais Perfeitos" to "3rd, Mixed, Should/Must/Can't have",
                        "Check-up B2: Participle Clauses, Cleft Sentences e Passiva" to "Síntese e ênfase avançada",
                        "Check-up B2: Gerúndio/Infinitivo e Preposições Complexas" to "Regência sem falhas",
                        "Vocabulário B2: Negócios, Ciência e Collocations" to "Revisão ativa rumo às 6.000 palavras",
                        "Vocabulário B2: Idioms e Phrasal Verbs de 3 Partes" to "Uso natural e seguro",
                        "Simulado de Gramática e Uso da Língua B2" to "Lacunas abertas e transformação de frases",
                        "Simulado de Leitura Analítica B2" to "Textos densos e inferência",
                        "Simulado de Listening B2 (Sem Legenda)" to "Palestras e reuniões rápidas",
                        "Simulado de Escrita Livre B2 (5 Desafios)" to "Clareza, vocabulário B2 e zero erros graves",
                        "Simulado Geral B2 -> C1" to "Preparação definitiva para o Exame Oficial B2"
                    )
                )
            )
        )
    }

    val c1Modules: List<ModuleBlueprint> by lazy {
        buildLevelModules(
            level = CefrLevel.C1,
            preloadedIds = mapOf(
                1 to "c1_u1_l1",
                2 to "c1_u1_l2",
                3 to "c1_u2_l1",
                4 to "c1_u2_l2",
                5 to "c1_u3_l1",
                6 to "c1_u3_l2"
            ),
            seeds = listOf(
                ModuleSeed(
                    "Módulo 1: Inversões, Subjuntivo & Cleft Sentences",
                    "Domínio sintático avançado para discurso acadêmico e executivo.",
                    listOf(
                        "Inversão Negativa e Restritiva Completa" to "Seldom, rarely, never, not only, little, nowhere",
                        "Subjunctive Mood Mandativo e Fórmulas Fixas" to "Demand that he resign / Be that as it may",
                        "Cleft Sentences e Pseudo-Clefts Avançadas" to "All I want, The reason why, It wasn't until...",
                        "Inversões Condicionais Formais (Were, Had, Should)" to "Were we to accept / Had they known / Should you need",
                        "Nuances de Registro Formal vs. Coloquial" to "Alternando vocabulário latino e germânico com precisão",
                        "Collocations Acadêmicas e Executivas C1" to "Wield influence, spearhead an initiative, dispel a myth",
                        "No sooner... than / Hardly... when / Scarcely... when" to "Sucessão imediata com inversão",
                        "Only after / Only when / Only by + Inversão na Principal" to "Posição exata da inversão (na 2ª oração!)",
                        "Ironia, Subtexto e Linguagem Diplomática" to "Lendo intenções veladas em negociações",
                        "Roleplay C1: Conselho Administrativo (Board Meeting)" to "Defendendo reestruturação estratégica"
                    )
                ),
                ModuleSeed(
                    "Módulo 2: Condicionais Invertidas & Contrafactuais Avançados",
                    "Supressão elegante do 'if' e marcadores condicionais sofisticados.",
                    listOf(
                        "Should you / Were I / Had we (Sem 'If')" to "Registro jurídico, diplomático e executivo",
                        "But for / Were it not for / Had it not been for" to "Sem a ajuda de / Não fosse por...",
                        "If it weren't for vs. If it hadn't been for" to "Contrafactuais presentes vs. passados",
                        "Provided (that), On condition that, Assuming (that)" to "Cláusulas contratuais e hipóteses formais",
                        "Suppose / Supposing / Granted that" to "Explorando cenários estratégicos",
                        "Whether or not / Even if / Regardless of whether" to "Invariabilidade de resultado",
                        "If + Should (Improvável Cortês) e If + Happen to" to "If you should happen to meet him...",
                        "Condicionais Implícitas sem Cláusula If" to "Otherwise, without your support, a few minutes later and...",
                        "Analisando Cenários Econômicos e Riscos" to "Modelagem condicional em relatórios",
                        "Oficina de Redação Jurídico-Executiva C1" to "Precisão condicional sem ambiguidade"
                    )
                ),
                ModuleSeed(
                    "Módulo 3: Modais Avançados & Epistemologia (Certeza vs. Especulação)",
                    "Subtle modal nuances: will/would para hábitos, may well, might as well.",
                    listOf(
                        "May well / Might well (Alta Probabilidade)" to "This policy may well reshape the market",
                        "Might as well / May as well (Falta de Opção Melhor)" to "We might as well start now",
                        "Would para Hábito Passado e Teimosia" to "My laptop wouldn't turn on / He would say that",
                        "Will para Comportamento Característico e Suposição" to "That'll be the courier at the door",
                        "Needn't have done vs. Didn't need to do" to "Fez sem precisar vs. nem precisou fazer",
                        "Could have / Might have para Crítica Velada" to "You could have told me earlier!",
                        "Can't have / Couldn't have vs. Must not have" to "Diferenças sutis de dedução e proibição",
                        "Shall em Contratos e Perguntas Formais" to "The tenant shall maintain... / Shall we proceed?",
                        "Semimodais: Dare, Used to, Be bound to, Be apt to" to "Nuances de propensão e ousadia",
                        "Debate C1: Avaliando Decisões sob Incerteza" to "Aplicando hedging modal exato"
                    )
                ),
                ModuleSeed(
                    "Módulo 4: Subjuntivo, Concessão & Fórmulas Arcaicas Vivas",
                    "As/though invertidos, whatever/whoever e subjuntivo vivo no inglês moderno.",
                    listOf(
                        "Adjetivo / Advérbio + As / Though + Sujeito + Verbo" to "Difficult as it may seem / Hard though he tried",
                        "No matter how / However + Adjetivo" to "However compelling the argument may be...",
                        "Whatever / Whoever / Whichever / Wherever" to "Concessões universais elegantes",
                        "Subjuntivo com It is imperative/vital/essential that..." to "Sem -s na 3ª pessoa e negativa com 'not + base'",
                        "Lest + Sujeito + (Should) + Base Form" to "Para evitar que (registro literário/formal)",
                        "Fórmulas Subjuntivas Vivas" to "Suffice it to say, far be it from me, come what may",
                        "As it were, So to speak, If you will" to "Metalinguagem e atenuação retórica",
                        "Should + Infinitivo em Orações de Reação" to "It is odd that she should say that",
                        "Analisando Discursos Políticos e Editoriais" to "Identificando concessões estilísticas",
                        "Simulação: Discurso de Abertura de Conferência" to "Retórica formal e fluidez C1"
                    )
                ),
                ModuleSeed(
                    "Módulo 5: Sintaxe Complexa, Apposição & Nominalização",
                    "Escrevendo em nível acadêmico/executivo com densidade informacional limpa.",
                    listOf(
                        "Nominalização: Transformando Verbos em Substantivos Abstratos" to "De 'They decided to cut costs' para 'The decision to cut costs'",
                        "Aposto Explicativo e Frases Nominais Longas" to "Compactando contexto sem poluir a oração principal",
                        "Estruturas com Preposição + Wh- / Preposição + -ing" to "By virtue of which, notwithstanding the fact that",
                        "Inversion com So + Adjetivo e Such + Substantivo" to "So severe was the drought that...",
                        "Preposing de Frases Preposicionais de Lugar" to "On the table lay a sealed envelope (sem 'do/did'!)",
                        "Here / There + Verbo de Movimento com Inversão" to "Here comes the train vs. Here it comes",
                        "Evitando Nominalização Excessiva (Estilo Zombie Nouns)" to "Equilíbrio entre rigor acadêmico e clareza",
                        "Conectando Ideias Complexas com Participial Absolutes" to "Weather permitting, All things considered",
                        "Desconstruindo Parágrafos de Artigos Científicos" to "Mapeando sujeito principal em frases de 40 palavras",
                        "Oficina de Síntese Executiva (Abstract de 150 Palavras)" to "Densidade e elegância C1"
                    )
                ),
                ModuleSeed(
                    "Módulo 6: Nuances de Registro, Tom & Adequação Pragmática",
                    "Formal, acadêmico, corporativo diplomático, neutro e coloquial.",
                    listOf(
                        "Escala de Formalidade: Do Slang ao Jurídico" to "5 maneiras de dizer a mesma ideia por contexto",
                        "Verbos Germânicos (Phrasal) vs. Verbos Latinos (Formais)" to "Put up with vs. tolerate / Look into vs. investigate",
                        "Polidez Negativa e Atenuação Executiva (Softeners)" to "Would it be at all possible...? / I wonder if we might...",
                        "Dando Más Notícias com Tato e Clareza" to "Regrettably, due to unforeseen circumstances...",
                        "Humor Seco, Ironia e Sarcasmo Elegante" to "Lendo entrelinhas em e-mails e reuniões",
                        "Eufemismos Corporativos (Corporate Speak Decoded)" to "Rightsizing, let go, bandwidth, circle back",
                        "Adaptação de Registro na Fala Espontânea" to "Mudando o tom ao falar com CEO vs. colega",
                        "Reescrevendo Textos Informais para Registro Acadêmico" to "Removendo contrações, gírias e primeira pessoa",
                        "Reescrevendo Textos Rígidos para Conversação Natural" to "Trazendo calor e fluidez humana",
                        "Roleplay: Mediação de Conflito Entre Áreas" to "Linguagem diplomática sob tensão"
                    )
                ),
                ModuleSeed(
                    "Módulo 7: Collocations Avançadas C1 (Rumo às 9.000 Palavras)",
                    "Vocabulário preciso para argumentação, ciência, cultura e liderança.",
                    listOf(
                        "Collocations de Causalidade e Impacto" to "Exert influence, trigger a backlash, foster innovation",
                        "Collocations de Debate e Evidência" to "Substantiate a claim, refute an allegation, mount a defense",
                        "Collocations de Crise e Recuperação" to "Weather the storm, curb inflation, avert disaster",
                        "Collocations de Comportamento e Psicologia" to "Harbor resentment, exhibit resilience, succumb to pressure",
                        "Advérbios Intensificadores Restritos" to "Utterly ridiculous, fiercely competitive, diametrically opposed",
                        "Metáforas Lexicais Cristalizadas" to "A double-edged sword, a watershed moment, tip of the iceberg",
                        "Sinônimos com Nuances Irreconciliáveis" to "Frugal vs. stingy / Assertive vs. aggressive / Famous vs. notorious",
                        "Adjetivos Raros de Alta Precisão" to "Ubiquitous, ephemeral, pragmatic, unprecedented, nuanced",
                        "Substantivos Abstratos de Alto Nível" to "Paradigm, discrepancy, complacency, catalyst, ambiguity",
                        "Laboratório Lexical C1: Substitua Termos Genéricos" to "Trocando 'very good/important/bad' por precisão C1"
                    )
                ),
                ModuleSeed(
                    "Módulo 8: Inglês Executivo, Estratégia & Governança",
                    "M&A, conselhos, negociações complexas, compliance e liderança.",
                    listOf(
                        "Estratégia Competitiva e Mercado" to "Competitive moat, market share, scalability, disruption",
                        "Governança, Risco e Compliance" to "Fiduciary duty, regulatory scrutiny, conflict of interest",
                        "Fusões, Aquisições e Investimentos (M&A / VC)" to "Due diligence, valuation, equity, synergy, term sheet",
                        "Gestão de Crise e Relações Públicas" to "Damage control, transparency, accountability, statement",
                        "Negociação Avançada: Âncoras e Concessões Condicionais" to "Conditional offers, walk-away point, deadlock",
                        "Defendendo Orçamentos e Cortes Difíceis" to "Trade-offs, opportunity cost, resource allocation",
                        "Feedback para Executivos Sêniores (Managing Up)" to "Framing risks constructively",
                        "Entrevistas de Liderança (VP / Director Level)" to "Visão de longo prazo e influência sem autoridade",
                        "Lendo Relatórios Anuais e Cartas aos Acionistas" to "Análise de discurso corporativo",
                        "Simulação C1: Comitê de Crise Executiva" to "Decisão estratégica em tempo real"
                    )
                ),
                ModuleSeed(
                    "Módulo 9: Inglês Acadêmico, Pesquisa & Argumentação Científica",
                    "Papers, metodologia, revisão crítica e apresentações universitárias.",
                    listOf(
                        "Estrutura de Artigos Científicos (IMRaD)" to "Abstract, literature review, methodology, discussion",
                        "Citando e Contrastando Autores com Precisão" to "Smith contends that..., whereas Lee posits...",
                        "Linguagem de Metodologia, Amostra e Limitações" to "Confounding variables, sample bias, statistical significance",
                        "Hedging Científico (Evitando Dogmatismo)" to "The findings suggest, appears to indicate, warrants further study",
                        "Interpretando Gráficos Complexos e Correlações" to "Outlier, plateau, exponential, divergence",
                        "Escrevendo Sínteses Críticas (Literature Synthesis)" to "Comparando múltiplas fontes em um parágrafo",
                        "Defendendo uma Tese em Banca Oral (Q&A Acadêmico)" to "Lidando com objeções metodológicas",
                        "Ética Acadêmica, Citação e Plágio" to "Paraphrase, attribution, primary vs. secondary source",
                        "Compreendendo Aulas Universitárias Densas" to "Note-taking eficiente e acompanhamento de digressões",
                        "Oficina: Redigindo Resumo Crítico C1" to "Rigor lexical e coesão acadêmica"
                    )
                ),
                ModuleSeed(
                    "Módulo 10: Ironia, Subtexto & Inteligência Cultural",
                    "Compreendendo o não dito no mundo anglófono.",
                    listOf(
                        "O Código de Polidez Britânico vs. Diretividade Americana" to "'With all due respect' e 'Interesting' decodificados",
                        "Understatement e Litotes" to "Not half bad, somewhat disappointing, rather unfortunate",
                        "Sarcasmo pela Descrepância de Registro" to "Usando palavras pomposas para ironizar algo banal",
                        "Leitura de Colunas Satíricas e Cartuns Políticos" to "Alvo da crítica, exagero e ironia",
                        "Alusões Históricas, Mitológicas e Pop Comuns" to "Achilles' heel, Pandora's box, Catch-22, Orwellian",
                        "Detectando Evasividade em Entrevistas Políticas" to "Pivoting, non-denial denials, passive obfuscation",
                        "Humor Corporativo e Icebreakers Inteligentes" to "Quando e como usar humor em reuniões globais",
                        "Empatia Intercultural em Negociações Asiáticas/Europeias/EUA" to "Silêncio, ritmo e hierarquia",
                        "Analisando Subtexto em Diálogos Dramáticos" to "O que os personagens querem vs. o que dizem",
                        "Roleplay: Navegando Crítica Indireta com Elegância" to "Lendo e respondendo ao subtexto"
                    )
                ),
                ModuleSeed(
                    "Módulo 11: Discursos Rápidos & Compreensão Auditiva C1",
                    "Acompanhando podcasts não roteirizados, debates acalorados e múltiplos sotaques.",
                    listOf(
                        "Decodificando Fala Espontânea Ultrarrápida" to "Falsas partidas, auto-correções e elisões extremas",
                        "Debates em Painel com 3+ Falantes" to "Rastreando quem concorda com quem",
                        "Compreendendo Sotaques Menos Familiares (Escócia, Irlanda, Índia, Nigéria)" to "Padrões rítmicos e vocálicos",
                        "Podcasts de Economia, Ciência e Filosofia" to "Retendo argumentos complexos sem apoio visual",
                        "Identificando Mudanças Sutis de Opinião Durante a Fala" to "To be fair, having said that, come to think of it...",
                        "Reconhecendo Expressões Regionais pelo Contexto Auditivo" to "Inferência instantânea sem pausar",
                        "Anotação Simultânea de Palestras de 5+ Minutos" to "Símbolos, palavras-chave e estrutura lógica",
                        "Shadowing de Oradores Profissionais" to "Ritmo, pausas dramáticas e ênfase prosódica",
                        "Compreendendo Humor Stand-up e Referências Rápidas" to "Timing e trocadilhos simples",
                        "Simulado Auditivo C1 (6 Faixas Não Adaptadas)" to "Precisão total em velocidade nativa"
                    )
                ),
                ModuleSeed(
                    "Módulo 12: Coesão Estilística, Pontuação & Edição Profissional",
                    "Escrevendo como um editor sênior da imprensa internacional.",
                    listOf(
                        "Ordem Informação Antiga -> Informação Nova" to "Fluxo natural que torna textos fáceis de ler",
                        "Uso Magistral de Travessões (—), Dois-Pontos (:) e Ponto e Vírgula (;)" to "Ritmo e clareza sintática",
                        "Eliminando Clichês, Palavras Vazias e Pleonasmos" to "Concision editing em textos de 300 palavras",
                        "Variedade Rítmica de Frases (Curtas + Complexas)" to "Impacto e cadência na prosa",
                        "Evitando Ambiguidades de Pronomes e Modificadores" to "Squinting e misplaced modifiers",
                        "Pontuação de Advérbios Conjuntivos (However, Therefore)" to "Vírgula vs. ponto e vírgula (evitando comma splice!)",
                        "Hifenização de Adjetivos Compostos" to "Well-known author vs. author who is well known",
                        "Comparando Estilo Jornalístico (FT / NYT / Guardian)" to "Voz ativa, verbos fortes e leads envolventes",
                        "Edição Cirúrgica de Texto B2 para Padrão C1" to "Transformação lexical e sintática passo a passo",
                        "Oficina Editorial: Artigo Analítico de 250 Palavras" to "Clareza, força e zero vícios"
                    )
                ),
                ModuleSeed(
                    "Módulo 13: Phrasal Verbs Raros & Idioms Avançados C1",
                    "Expressões que nativos cultos usam naturalmente em contextos variados.",
                    listOf(
                        "Phrasal Verbs de Análise e Debate" to "Zero in on, boil down to, gloss over, hinge on",
                        "Phrasal Verbs de Processo e Mudança" to "Phase in, iron out, taper off, branch out",
                        "Phrasal Verbs de Conflito e Resistência" to "Push back against, crack down on, ward off, cave in",
                        "Idioms Literários e Jornalísticos" to "A foregone conclusion, fly in the face of, beg the question",
                        "Idioms de Complexidade e Ambivalência" to "A double-edged sword, open a can of worms, blurred lines",
                        "Idioms de Estratégia e Timing" to "Strike while the iron is hot, bide one's time, play hardball",
                        "Expressões Latinas Integradas ao Inglês Culto" to "De facto, status quo, ad hoc, per se, bona fide",
                        "Prepositional Phrases Expressivas" to "At odds with, in the wake of, on the brink of, at stake",
                        "Diferenças Sutis Entre Idioms Semelhantes" to "Bite off more than you can chew vs. spread yourself too thin",
                        "Roleplay C1: Entrevista de Imprensa (Media Training)" to "Respondendo com elegância e precisão idiomática"
                    )
                ),
                ModuleSeed(
                    "Módulo 14: Direito, Política, Ética & Filosofia Contemporânea",
                    "Vocabulário abstrato para debates profundos e leitura crítica.",
                    listOf(
                        "Direito Constitucional, Contratos e Litígios" to "Jurisdiction, precedent, liability, breach, injunction",
                        "Sistemas Políticos, Políticas Públicas e Eleições" to "Bipartisan, constituency, mandate, grassroots, filibuster",
                        "Ética da Tecnologia, Privacidade e IA" to "Algorithmic bias, autonomy, accountability, surveillance",
                        "Filosofia Moral e Dilemas Sociais" to "Utilitarianism, moral agency, equity vs. equality",
                        "Economia Comportamental e Tomada de Decisão" to "Cognitive bias, sunk cost fallacy, nudge, incentive",
                        "Geopolítica, Diplomacia e Tratados" to "Sovereignty, sanctions, multilateral, deterrence",
                        "Analisando Argumentos Jurídicos e Filosóficos" to "Premissas implícitas e contraexemplos",
                        "Escrevendo Ensaio Crítico Sobre Dilema Ético" to "Estrutura rigorosa com múltiplos prismas",
                        "Debatendo Políticas Públicas Sem Falácias" to "Equilibrando dados, valores e custo de oportunidade",
                        "Simulação: Mesa-Redonda Sobre Ética Digital" to "Intervenções precisas em nível C1"
                    )
                ),
                ModuleSeed(
                    "Módulo 15: Fluência Oral Executiva & Oratória C1",
                    "Apresentações convincentes, storytelling executivo e improviso articulado.",
                    listOf(
                        "Abertura Magnética de Apresentações" to "Hooks, perguntas retóricas e framing inicial",
                        "Signposting Avançado (Guiando a Audiência)" to "To put this in perspective, Let's pivot to...",
                        "Três Partes Retóricas (Rule of Three) e Anáfora" to "Ritmo persuasivo em discursos",
                        "Ganhando Tempo de Forma Elegante no Improviso" to "That's a nuanced question / Let me frame it this way...",
                        "Respondendo Perguntas Fora do Escopo sem Perder Autoridade" to "Pivoting e transparência estratégica",
                        "Entonação de Autoridade vs. Entonação Colaborativa" to "Controle de pitch, pausas e velocidade",
                        "Storytelling com Dados (Data Storytelling)" to "Transformando números em narrativa humana",
                        "Evitando Muletas Verbais Excessivas ('Uh, Like, Basically')" to "Substituindo por pausas silenciosas seguras",
                        "Auto-Correção Discreta Sem Quebrar a Fluência" to "Or rather..., What I mean by that is...",
                        "Simulação de Keynote de 3 Minutos (Com Q&A)" to "Oratória segura em inglês C1"
                    )
                ),
                ModuleSeed(
                    "Módulo 16: Tradução Avançada & Armadilhas Bilíngues C1",
                    "Superando os últimos vestígios de interferência estrutural do português.",
                    listOf(
                        "Falsos Amigos Jurídicos e Acadêmicos" to "Jurisprudence, prejudice, lecture, faculty, resume",
                        "Armadilhas de Regência Sutil (Discuss, Emphasize, Comprise)" to "Zero preposição após discuss/emphasize/reach",
                        "Diferença Fina Entre Sinônimos Quase Idênticos" to "Economic/economical, historic/historical, classic/classical",
                        "Substantivos Incontáveis Raros C1" to "Jurisdiction, foliage, offspring, apparatus, expertise",
                        "Ordem de Advérbios em Inversões e Cláusulas Subordinadas" to "Precisão milimétrica de colocação",
                        "Traduzindo 'Mesmo', 'Aliás', 'Enfim' e 'Pois é' com Naturalidade" to "Evitando traduções literais robóticas",
                        "Traduzindo Estruturas Impessoais Brasileiras ('Dizem que', 'Dá pra...')" to "Soluções idiomáticas variadas",
                        "Concordância com Frações, Porcentagens e Expressões de Quantidade" to "Two-thirds of the budget WAS vs. voters WERE",
                        "Auditoria de 20 Erros Sutilíssimos em Textos C1" to "Caça a falhas invisíveis no nível B2",
                        "Desafio Bilíngue: Tradução Estilística PT -> EN" to "Preservando tom, humor e nuance"
                    )
                ),
                ModuleSeed(
                    "Módulo 17: Leitura Literária, Ensaística & Crítica Cultural",
                    "Lendo autores modernos, ensaios longos e jornalismo literário.",
                    listOf(
                        "Voz Narrativa e Ponto de Vista (Focalization)" to "1ª pessoa não confiável vs. narrador onisciente",
                        "Metáfora Estendida, Simbolismo e Alegoria" to "Decodificando camadas de sentido",
                        "Prosa Descritiva Rica (Verbos Sensoriais e Adjetivos Raros)" to "Sibilant, incandescent, austere, bleak",
                        "Análise de Ensaios Culturais (New Yorker / Atlantic)" to "Transições sutis entre relato pessoal e tese",
                        "Diálogos Literários e Subtexto Emocional" to "Silêncios, elipses e interrupções",
                        "Comparando Adaptações Literárias e Críticas de Arte" to "Vocabulário estético e cinematográfico",
                        "Escrevendo Uma Crítica Cultural Sofisticada" to "Equilibrando análise técnica e impressão pessoal",
                        "Lendo Poesia Moderna Acessível em Inglês" to "Ritmo, aliteração e imagem",
                        "Interpretando Textos Históricos dos Séculos XIX–XX" to "Sintaxe clássica e evolução lexical",
                        "Oficina: Resenha Analítica C1 (250 Palavras)" to "Estilo autoral maduro"
                    )
                ),
                ModuleSeed(
                    "Módulo 18: Produção Escrita C1 — Todos os Gêneros de Exame",
                    "Dominando Essay, Report, Proposal, Review e Formal Letter em nível C1.",
                    listOf(
                        "Essay C1: Síntese de Múltiplos Pontos de Vista" to "Avaliando argumentos concorrentes com profundidade",
                        "Executive Proposal C1: Justificando Investimento Estratégico" to "Clareza persuasiva e análise de risco",
                        "Diagnostic Report C1: Avaliando Falhas e Ações Corretivas" to "Objetividade e recomendações acionáveis",
                        "Formal Complaint / Negotiation Letter C1" to "Firmeza jurídica sem perder a elegância",
                        "Review & Feature Article C1" to "Título envolvente, voz clara e léxico rico",
                        "Ampliando Variedade Gramatical (Checklist de Estruturas C1)" to "Garantindo inversão, particípio, cleft e modal perfeito",
                        "Ampliando Variedade Lexical (Evitando Repetição)" to "Cadeias semânticas e hiperônimos",
                        "Gestão de Tempo em Provas Escritas de Alto Nível" to "Planejamento, redação e revisão em 15 minutos",
                        "Corrigindo Redações C1 com Rubrica Oficial Cambridge/CEFR" to "Critérios de Content, Communicative Achievement, Organisation, Language",
                        "Simulado Cronometrado de Produção Escrita C1" to "Treino direto para o Bloco 4 do Exame C1"
                    )
                ),
                ModuleSeed(
                    "Módulo 19: Revisão Sintática & Precisão Total C1",
                    "Consolidando todas as microestruturas de nível avançado.",
                    listOf(
                        "Inversões Negativas, Condicionais e Espaciais Juntas" to "Bateria mista de reescrita",
                        "Subjuntivo, Concessões e Cleft Sentences" to "Transformações rápidas sem perda de sentido",
                        "Modais Epistêmicos Passados e Presentes" to "Precisão em inferência e crítica",
                        "Participle Clauses, Absolutes e Nominalização" to "Compactação elegante de parágrafos",
                        "Collocations, Idioms e Phrasal Verbs C1" to "Revisão rumo às 9.000 palavras",
                        "Preposições Raras e Verbos Transitivos/Intransitivos" to "Eliminando deslizes de regência",
                        "Artigos, Concordância Complexa e Quantificadores" to "Detalhes que distinguem C1 sólido de B2 alto",
                        "Escuta Analítica: Palestra + Debate Cruzado" to "Compreensão detalhada de argumentos implícitos",
                        "Leitura Analítica: Comparação de Dois Textos Opostos" to "Cross-text matching estilo CAE",
                        "Simulado Rápido de Uso da Língua C1" to "Word formation + open cloze + sentence transformation"
                    )
                ),
                ModuleSeed(
                    "Módulo 20: Consolidação & Pré-Certificação C1",
                    "Revisão das 9.000 palavras C1 e preparação final para o Exame Oficial C1 -> C2.",
                    listOf(
                        "Revisão Geral C1: Sintaxe Avançada" to "Inversões, subjuntivo, clefts e condicionais invertidas",
                        "Revisão Geral C1: Registro, Hedging e Coesão" to "Adequação acadêmica e executiva",
                        "Vocabulário C1: Economia, Direito, Ciência e Política" to "Consolidação das 9.000 palavras",
                        "Vocabulário C1: Collocations, Phrasals e Idioms" to "Uso natural e idiomático",
                        "Armadilhas Avançadas de Falantes de Português" to "Revisão final de falsos cognatos e regência",
                        "Simulado Completo de Gramática e Uso C1" to "8 questões de rigor máximo",
                        "Simulado de Leitura e Subtexto C1" to "6 questões de interpretação profunda",
                        "Simulado de Listening em Velocidade Nativa C1" to "6 faixas de palestras e debates",
                        "Simulado de Escrita Livre Executiva/Acadêmica C1" to "5 desafios avaliados por critério CEFR",
                        "Simulado Geral C1 -> C2" to "Última etapa antes do Exame Oficial C1"
                    )
                )
            )
        )
    }

    val c2Modules: List<ModuleBlueprint> by lazy {
        buildLevelModules(
            level = CefrLevel.C2,
            preloadedIds = mapOf(
                1 to "c2_u1_l1",
                2 to "c2_u1_l2",
                3 to "c2_u2_l1",
                4 to "c2_u2_l2",
                5 to "c2_u3_l1",
                6 to "c2_u3_l2"
            ),
            seeds = listOf(
                ModuleSeed(
                    "Módulo 1: Maestria Retórica, Estilística & Precisão C2",
                    "Concessões invertidas, sutilezas semânticas, figuras retóricas e negociação C2.",
                    listOf(
                        "Retórica e Figuras de Estilo (Quiasmo, Antítese, Tricolon)" to "Ask not what your country can do for you...",
                        "Concessões Cultas Invertidas (Daunting though it may appear)" to "Adjetivo/Substantivo sem artigo + as/though + verbo",
                        "Sutilezas Semânticas: Pares Confundidos por Nativos" to "Disinterested/uninterested, imply/infer, elicit/illicit",
                        "Expressões Literárias e Clássicas na Prosa Moderna" to "Sword of Damocles, pyrrhic victory, watershed",
                        "Phrasal Verbs Complexos e Regionais" to "Palm off, fob off, knuckle down, zero in on",
                        "Negociação de Alto Nível e Diplomacia" to "Strategic ambiguity, face-saving exit, constructive framing",
                        "Gírias Nativas Contemporâneas e Limites de Uso" to "Slang britânico/americano vs. prosa culta",
                        "Humor, Jogo de Palavras e Ironia Sutil (Wit)" to "Wordplay, double entendre elegante e réplica rápida",
                        "Sintaxe Literária: Períodos Compostos e Ritmo" to "Prosa equilibrada sem perda de legibilidade",
                        "Roleplay C2: Negociação Diplomática / C-Level" to "Conduzindo impasse de alto risco"
                    )
                ),
                ModuleSeed(
                    "Módulo 2: Sutilezas Semânticas & Precisão Lexical (10k -> 15k)",
                    "Dominando diferenças microscópicas entre palavras raras e sinônimos finos.",
                    listOf(
                        "Pares Clássicos de Precisão 1" to "Affect/effect (v/n), complement/compliment, principal/principle",
                        "Pares Clássicos de Precisão 2" to "Comprise/compose, continuous/continual, tortuous/torturous",
                        "Pares Clássicos de Precisão 3" to "Flaunt/flout, mitigate/militate, prescribe/proscribe",
                        "Conotação Positiva vs. Pejorativa em Adjetivos" to "Assertive/pushy, eccentric/weird, resolute/obstinate",
                        "Verbos de Fala com Carga Psicológica" to "Quip, retort, insinuate, concede, lament, disparage",
                        "Verbos de Movimento e Som Literários" to "Loom, linger, trickle, surge, reverberate, subside",
                        "Substantivos de Caráter e Intelecto" to "Acumen, candor, hubris, pragmatism, integrity, malice",
                        "Adjetivos de Crítica Estética e Intelectual" to "Trenchant, lucid, derivative, seminal, pedestrian, sublime",
                        "Collocations Literárias e Jurídicas Raras" to "Unfettered access, irrevocable breach, taciturn demeanor",
                        "Laboratório Semântico C2: Escolhendo a Palavra Única" to "Substituindo perífrases por precisão exata"
                    )
                ),
                ModuleSeed(
                    "Módulo 3: Estilística Avançada & Arquitetura da Frase",
                    "Controlando ritmo, tensão, paralelismo e foco informacional como escritores nativos.",
                    listOf(
                        "Frases Periódicas vs. Frases Soltas (Periodic vs. Cumulative)" to "Construindo suspense até o ponto final",
                        "Polissíndeto e Assíndeto para Ritmo" to "Efeito estilístico da repetição ou omissão de conjunções",
                        "Zeugma, Anáfora e Epístrofe na Prosa Persuasiva" to "Elegância retórica em ensaios e discursos",
                        "Aliteração, Assonância e Eufonia em Prosa Não-Poética" to "Musicalidade sutil de manchetes e manifestos",
                        "Inversões Raras e Ênfase Exclamativa" to "Not for one moment did she waver / Much as I admire...",
                        "Modificadores Absolutos e Aposições Múltiplas" to "His voice barely above a whisper, he continued...",
                        "Controlando Distância Emocional (Voz Passiva vs. Ativa Estilística)" to "Escrevendo cenas de tensão vs. análise fria",
                        "Paródia e Pastiche: Imitando Estilos Diferentes" to "Estilo minimalista (Hemingway) vs. barroco/ensaístico",
                        "Edição de Nível Editorial (Line Editing C2)" to "Polindo fluência, cadência e precisão",
                        "Oficina: Ensaio Estilístico C2 (300 Palavras)" to "Dominando forma e conteúdo"
                    )
                ),
                ModuleSeed(
                    "Módulo 4: Phrasal Verbs Obscuros, Idioms Raros & Dialetos",
                    "Compreendendo toda a riqueza idiomática do inglês contemporâneo e regional.",
                    listOf(
                        "Phrasal Verbs Idiomáticos Avançados 1" to "Bear out, chalk up to, clamp down on, pan out, peter out",
                        "Phrasal Verbs Idiomáticos Avançados 2" to "Dredge up, drum up, ferret out, hash out, tide over",
                        "Phrasal Verbs Britânicos vs. Americanos" to "Pack in, muck about, turf out vs. bail on, flak out",
                        "Idioms de Origem Náutica e Militar" to "Batten down the hatches, steer clear of, pass muster, close ranks",
                        "Idioms de Origem Teatral e Esportiva" to "Steal the thunder, waiting in the wings, throw in the towel",
                        "Expressões Bíblicas e Shakespearianas no Inglês Diário" to "Wild-goose chase, break the ice, fall on deaf ears, writing on the wall",
                        "Gírias Culturais EUA/UK/Austrália (Gen Z vs. Clássicas)" to "Compreendendo mídia e cultura pop sem parecer forçado",
                        "Coloquialismos Regionais (Escócia, Irlanda, Sul dos EUA)" to "Wee, grand, reckon, y'all, knackered, chuffed",
                        "Alusões Culturais em Revistas e Humor" to "Captando referências sutis instantaneamente",
                        "Roleplay Cultural: Bate-Papo Natural em Pub / Café" to "Entendendo gírias e respondendo com naturalidade"
                    )
                ),
                ModuleSeed(
                    "Módulo 5: Negociação de Alto Nível, Mediação & Crises",
                    "Comunicação estratégica em cenários de máxima sensibilidade política e comercial.",
                    listOf(
                        "Ambiguidade Construtiva em Tratados e Acordos" to "Redigindo cláusulas que permitem consenso inicial",
                        "Desarmando Hostilidade sem Ceder Posição" to "Acknowledge, reframe, anchor",
                        "Linguagem de Concessão Condicional Ultraprecisa" to "Insofar as, subject to the proviso that, barring unforeseen...",
                        "Conduzindo Negociações Multi-Partes Complexas" to "Coalition building e mapeamento de interesses",
                        "Respondendo a Imprensa Hostil (Hardball Interviews)" to "Bridging, flagging, corrigindo premissas falsas",
                        "Comunicação de Fusões, Demissões e Reestruturações" to "Transparência empática com rigor jurídico",
                        "Lendo Sinais Não-Verbais e Hesitações Linguísticas" to "Detectando resistência oculta no discurso",
                        "Protocolo Diplomático e Formas de Tratamento" to "Discursos oficiais, toasts e correspondência formal",
                        "Mediação de Disputas Contratuais" to "Separando emoção, fato e interesse",
                        "Roleplay C2: Negociação de Acordo Internacional" to "Consenso final mantendo interesses-chave"
                    )
                ),
                ModuleSeed(
                    "Módulo 6: Direito Comparado, Contratos & Prosa Jurídica",
                    "Decodificando 'Legalese' e escrevendo cláusulas claras em inglês jurídico moderno.",
                    listOf(
                        "Arcaísmos Jurídicos Ainda Vivos (Hereby, Therein, Whereas)" to "Como ler sem se intimidar (e quando evitar em Plain English)",
                        "Verbos Modais em Contratos: Shall vs. Must vs. May" to "Obrigação, proibição e faculdade jurídica",
                        "Estrutura de Contratos Internacionais (NDA, MSA, SLA)" to "Representations, warranties, indemnification, force majeure",
                        "Termos de Litígio e Arbitragem" to "Plaintiff, defendant, subpoena, deposition, precedent, binding",
                        "Propriedade Intelectual, Patentes e Licenciamento" to "Infringement, royalty-free, non-exclusive, trade secret",
                        "Direito Societário e Governança Corporativa" to "Bylaws, fiduciary breach, shareholder derivative suit",
                        "Movimento Plain English no Direito" to "Reescrevendo cláusulas obscuras com precisão moderna",
                        "Analisando Decisões Judiciais (Ratio Decidendi vs. Dicta)" to "Leitura crítica de opiniões legais",
                        "Redigindo Um Memorando Jurídico-Executivo" to "Issue, Rule, Application, Conclusion (IRAC)",
                        "Simulação: Revisão de Cláusula Crítica de Risco" to "Negociando limitação de responsabilidade"
                    )
                ),
                ModuleSeed(
                    "Módulo 7: Filosofia, Teoria Política & Retórica Clássica",
                    "Analisando e produzindo argumentação conceitual de altíssima abstração.",
                    listOf(
                        "Epistemologia e Filosofia da Ciência" to "Falsifiability, empiricism, paradigm shift, tautology",
                        "Filosofia Política e Teoria Social" to "Social contract, hegemony, legitimacy, pluralism",
                        "Lógica Formal e Falácias Sutis" to "Equivocation, begging the question, post hoc, ad hominem",
                        "Ethos, Pathos e Logos em Grandes Discursos" to "Análise retórica de Churchill, MLK e JFK",
                        "Dialética e Síntese de Teses Antagônicas" to "Construindo argumentos que superam dicotomias",
                        "Vocabulário de Estética e Crítica Filosófica" to "Ontological, visceral, transcendent, reductive, dialectics",
                        "Escrevendo Ensaios Filosóficos com Clareza Analítica" to "Definindo termos antes de argumentar",
                        "Debatendo Consciência, Livre-Arbítrio e IA" to "Argumentação conceitual em tempo real",
                        "Interpretando Textos Filosóficos Clássicos (Locke, Mill, Arendt)" to "Decodificando sintaxe densa",
                        "Simulação: Seminário Socrático C2" to "Defendendo posição diante de objeções em cadeia"
                    )
                ),
                ModuleSeed(
                    "Módulo 8: Literatura Clássica & Contemporânea em Língua Inglesa",
                    "Estilos literários de Austen e Dickens a Morrison e Ishiguro.",
                    listOf(
                        "Ironia Narrativa e Prosa de Costumes (Jane Austen)" to "Free indirect discourse e crítica social sutil",
                        "Vozes Vitorianas e Realismo Social (Dickens / Eliot)" to "Caricatura, ritmo acumulativo e vocabulário rico",
                        "Modernismo, Fluxo de Consciência e Fragmentação (Woolf / Joyce)" to "Sintaxe associativa e percepção subjetiva",
                        "Realismo Seco Americano (Hemingway / Carver)" to "Teoria do Iceberg: dizendo muito com o mínimo",
                        "Prosa Pós-Colonial e Hibridismo Cultural (Rushdie / Adichie)" to "Ritmos e vozes globais do inglês",
                        "Narradores Não-Confiáveis (Kazuo Ishiguro)" to "Percebendo frestas e autoengano na 1ª pessoa",
                        "Dramaturgia e Subtexto em Peças (Shakespeare a Pinter)" to "Pausas pinterianas e pentâmetro iâmbico básico",
                        "Crítica Literária: Analisando Estilo, Tom e Tema" to "Escrevendo comentário literário de nível universitário",
                        "Traduzindo Prosa Literária com Fidelidade Estética" to "Ritmo, som e registro literário",
                        "Oficina Criativa: Escrevendo Uma Cena com Subtexto" to "Mostrando sem dizer (Show, don't tell)"
                    )
                ),
                ModuleSeed(
                    "Módulo 9: Compreensão Auditiva Extrema & Sotaques Globais",
                    "Entendendo qualquer variedade do inglês mesmo com ruído, humor rápido ou jargão.",
                    listOf(
                        "Inglês Cockney, Estuary e Multicultural London (MLE)" to "Glottal stops, rhyming slang e ritmo urbano",
                        "Inglês Escocês (Scots-influenced) e Irlandês (Hiberno-English)" to "Estruturas e vogais características",
                        "Inglês Sul-Africano, Indiano e Caribenho" to "Variação fonológica global do inglês como língua mundial",
                        "Diálogos Sobrepostos de Alta Velocidade (Comédia / Séries)" to "Captando piadas rápidas e referências",
                        "Acompanhando Audiências, Julgamentos e Debates Parlamentares" to "Interrupções, protocolo e ironia política",
                        "Escutando Palestras Técnicas Fora da Sua Área" to "Mapeando estrutura discursiva sem dominar todo o jargão",
                        "Detectando Micro-Hesitações e Evasivas em Tempo Real" to "Análise pragmática da voz",
                        "Transcrição Fiel de Trechos Rápidos (Dictation C2)" to "Captando artigos, contrações e terminações exatas",
                        "Shadowing Avançado com Mudança de Registro" to "Alternando ritmo coloquial e solene",
                        "Simulado Auditivo Extremo C2" to "Compreensão total sem legendas nem repetição"
                    )
                ),
                ModuleSeed(
                    "Módulo 10: Economia Avançada, Mercados & Macro-Análise",
                    "Lendo e debatendo relatórios do FMI, Financial Times e políticas monetárias.",
                    listOf(
                        "Política Monetária e Bancos Centrais" to "Quantitative tightening, yield curve, hawkish vs. dovish",
                        "Mercados Financeiros e Derivativos" to "Hedging, liquidity crunch, sovereign debt, arbitrage",
                        "Comércio Internacional e Cadeias Globais" to "Protectionism, tariffs, comparative advantage, reshoring",
                        "Crises Bancárias e Risco Sistêmico" to "Contagion, moral hazard, lender of last resort, bail-in",
                        "Desigualdade, Produtividade e Demografia" to "Demographic dividend, wage stagnation, Gini coefficient",
                        "Metáforas Econômicas na Imprensa Financeira" to "Soft landing, stagflation, frothy market, dead cat bounce",
                        "Analisando Gráficos e Projeções Macroeconômicas" to "Discrepâncias entre consenso e projeção",
                        "Escrevendo Editorial Econômico C2" to "Argumentação rigorosa baseada em incentivos",
                        "Apresentando Análise de Risco País para Investidores" to "Clareza técnica e diplomacia",
                        "Debate C2: Crescimento vs. Descarbonização" to "Síntese econômica de alto nível"
                    )
                ),
                ModuleSeed(
                    "Módulo 11: Ciência, Medicina, IA & Fronteira Tecnológica C2",
                    "Comunicação científica precisa e divulgação de temas altamente complexos.",
                    listOf(
                        "Computação Avançada, LLMs e Alinhamento de IA" to "Emergent behavior, interpretability, hallucination, inference",
                        "Genômica, CRISPR e Medicina de Precisão" to "Gene editing, off-target effects, mRNA, immunotherapy",
                        "Física Moderna, Espaço e Energia de Fusão" to "Containment, entanglement, payload, orbital debris",
                        "Neurociência, Cognição e Saúde Mental" to "Neuroplasticity, executive function, placebo, comorbidity",
                        "Traduzindo Jargão Técnico para Públicos Leigos (Science Writing)" to "Analogias brilhantes sem perder rigor",
                        "Lendo Cartas de Rejeição e Peer Review Acadêmico" to "Crítica metodológica diplomática",
                        "Escrevendo Ensaio de Divulgação Científica (Longform)" to "Narrativa e precisão factual",
                        "Debatendo Bioética e Limites da Engenharia Genética" to "Argumentação nuançada",
                        "Apresentando Resultados de P&D para Investidores" to "Do laboratório à viabilidade comercial",
                        "Simulação: Entrevista em Podcast Científico" to "Explicando inovação complexa com fluidez"
                    )
                ),
                ModuleSeed(
                    "Módulo 12: Humor, Sátira, Puns & Inteligência Verbal",
                    "Dominando o nível mais difícil de uma segunda língua: ser espirituoso e entender humor nativo.",
                    listOf(
                        "Trocadilhos (Puns) e Homofonia no Humor Inglês" to "Jogos de som e duplo sentido",
                        "Deadpan Humor e Inexpressividade Cômica" to "Contrastando gravidade do tom com absurdo do conteúdo",
                        "Sátira Jornalística (The Onion / Private Eye)" to "Reconhecendo exagero paródico e crítica social",
                        "Self-Deprecating Humor na Cultura Britânica e Corporativa" to "Construindo carisma sem perder autoridade",
                        "Malapropisms, Spoonerisms e Jogos Verbais" to "Brincadeiras clássicas com a língua",
                        "Réplicas Inteligentes (Comebacks & Banter)" to "Mantendo leveza em conversas rápidas",
                        "Por Que Piadas Traduzidas Falham (E Como Adaptar)" to "Localização cultural PT <-> EN",
                        "Humor em Apresentações e Keynote Speeches" to "Timing e pausa antes da punchline",
                        "Analisando Comédia Britânica vs. Americana" to "Diferenças culturais de estilo",
                        "Roleplay Leve: Jantar Descontraído com Nativos" to "Naturalidade, humor e espontaneidade"
                    )
                ),
                ModuleSeed(
                    "Módulo 13: Jornalismo Investigativo, Mídia & Discurso Público",
                    "Análise crítica do discurso, viés de enquadramento e redação de impacto.",
                    listOf(
                        "Enquadramento (Framing) e Escolha Lexical em Manchetes" to "Como um verbo muda a culpa percebida",
                        "Linguagem de Fontes Anônimas e Verificação" to "On background, off the record, corroborated by",
                        "Escrevendo Leads Jornalísticos Magnéticos" to "Delayed lead vs. summary lead",
                        "Perfis (Profile Writing) e Entrevistas em Profundidade" to "Capturando voz, contradições e detalhes",
                        "Analisando Retórica Populista vs. Retórica Institucional" to "Marcadores emocionais e apelos identitários",
                        "Checagem de Fatos e Desconstrução de Dados Enganosos" to "Escala truncada, base de comparação e causalidade",
                        "Escrevendo Coluna de Opinião (Op-Ed) de 300 Palavras" to "Tese ousada, estilo afiado e fechamento memorável",
                        "Editando Texto de Terceiros para Clareza e Impacto" to "Cortando gordura sem perder a voz do autor",
                        "Coletiva de Imprensa: Perguntas Incisivas em Uma Frase" to "Objetividade sem rodeios",
                        "Oficina de Jornalismo Analítico C2" to "Reportagem sintética e opinião fundamentada"
                    )
                ),
                ModuleSeed(
                    "Módulo 14: Tradução Avançada & Mediação Bilíngue PT <-> EN",
                    "Transposição cultural, idiomática e literária de nível intérprete/tradutor.",
                    listOf(
                        "Traduzindo Conceitos Brasileiros Sem Equivalente Direto" to "Saudade, jeitinho, gambiarra, desabafo, cafuné",
                        "Transposição de Provérbios e Ditados Populares" to "Equivalência funcional vs. tradução literal",
                        "Resolvendo Ambiguidades Sintáticas na Tradução EN -> PT" to "Adjuntos, particípios e múltiplos antecedentes",
                        "Traduzindo Humor, Gírias e Diálogos Regionais" to "Buscando registros equivalentes sem caricatura",
                        "Interpretação Consecutiva: Retendo Blocos de 60 Segundos" to "Síntese mental de ideias-chave e números",
                        "Localização de Produtos Digitais e Copywriting (UX Writing)" to "Microcopy natural, empática e concisa",
                        "Falsos Amigos Sutilíssimos no Nível C2" to "Devolve, commute, patronize, comprehensive, sensible",
                        "Controlando Calques Sintáticos do Português" to "Eliminando 'the same', 'make part of', 'in function of'",
                        "Revisão Bilíngue de Contratos e Comunicados Executivos" to "Garantindo equivalência jurídica real",
                        "Desafio Final de Tradução & Interpretação C2" to "Texto literário + cláusula executiva"
                    )
                ),
                ModuleSeed(
                    "Módulo 15: Fonética de Precisão, Prosódia & Voz Autoral",
                    "Refinamento máximo da pronúncia, ritmo e expressividade oral.",
                    listOf(
                        "Pares Mínimos Difíceis para Lusófonos (Vogais e Consoantes)" to "Pool/pull, beat/bit, bet/bat, think/sink, then/den",
                        "Consoantes Finais e Clusters Complexos" to "Months, sixths, texts, asked, strengths",
                        "Stress Secundário e Palavras Compostas Sutis" to "BLACKboard vs. black BOARD / Greenhouse vs. green house",
                        "Entonação Discursiva: Marcando Parentéticos e Ressalvas" to "Baixando o tom para inserções laterais",
                        "Ritmo Isócrono por Tônica (Stress-Timed Rhythm)" to "Comprimindo sílabas átonas como nativos",
                        "Clareza Articulatória em Ligações Telefônicas e Salas" to "Projeção vocal sem perder naturalidade",
                        "Leitura Dramática de Diálogos e Prosa Literária" to "Expressividade e cadência emocional",
                        "Eliminando Vícios Específicos de Sotaque Brasileiro" to "S final palatizado, R inicial/final e vogal epentética",
                        "Análise Comparativa: General American vs. Modern RP" to "Consistência de sistema fonológico",
                        "Gravação & Auto-Crítica de Discurso C2" to "Precisão fonética e fluidez prosódica"
                    )
                ),
                ModuleSeed(
                    "Módulo 16: Etimologia, Raízes Clássicas & Morfologia Rara",
                    "Desbloqueando milhares de palavras C2 desconhecidas pela lógica etimológica.",
                    listOf(
                        "Raízes Gregas de Alto Rendimento" to "Chron, morph, path, phil, soph, pseudo, pan, auto",
                        "Raízes Latinas de Alto Rendimento" to "Bene, mal, cred, duc, fer, loqu, spec, voc, ver",
                        "Prefixos Sutis: Circum-, Counter-, Demi-, Equi-, Extra-, Hyper-" to "Decodificação imediata em leitura",
                        "Sufixos Raros: -esque, -fold, -most, -ward, -worthy" to "Kafkaesque, twofold, utmost, noteworthy",
                        "Empréstimos do Francês no Inglês Culto" to "Faux pas, détente, laissez-faire, nuance, milieu, déjà vu",
                        "Empréstimos do Alemão, Italiano e Grego" to "Zeitgeist, schadenfreude, crescendo, hubris, catharsis",
                        "Plurais Irregulares Gregos e Latinos" to "Phenomenon/phenomena, criterion/criteria, thesis/theses",
                        "Mudança Semântica Histórica (Como Palavras Mudam de Sentido)" to "Awful, nice, silly, villain na leitura clássica",
                        "Construindo Família Lexical Completa de 10 Raízes" to "Do substantivo ao advérbio literário",
                        "Desafio Morfológico C2: Decodifique 15 Termos Novos em Texto" to "Sem consultar dicionário"
                    )
                ),
                ModuleSeed(
                    "Módulo 17: Negociação Cultural, Ética Global & Liderança",
                    "Comunicação de estadista e liderança executiva multicultural.",
                    listOf(
                        "Liderando Equipes Multiculturais (High vs. Low Context)" to "Erin Meyer's Culture Map na prática linguística",
                        "Construindo Consenso Sem Diluir Responsabilidade" to "Linguagem clara de ownership e alinhamento",
                        "Conduzindo Town Halls e Comunicados Difíceis" to "Inspirando confiança em períodos turbulentos",
                        "Mentoria e Desenvolvimento de Líderes em Inglês" to "Perguntas poderosas de coaching executivo",
                        "Representando Sua Empresa em Fóruns Globais" to "Polidez, autoridade e síntese imediata",
                        "Lidando com Microagressões e Diversidade com Tato" to "Linguagem inclusiva e assertiva",
                        "Escrevendo Manifestos, Cartas Abertas e Valores" to "Voz inspiradora sem soar clichê",
                        "Moderação de Painéis Internacionais ao Vivo" to "Sintetizando falas longas e conectando painelistas",
                        "Diplomacia de Bastidores e Follow-up Estratégico" to "E-mails pós-reunião que consolidam acordos",
                        "Simulação C2: Painel Global Sobre o Futuro do Trabalho" to "Fluência espontânea ininterrupta"
                    )
                ),
                ModuleSeed(
                    "Módulo 18: Redação C2 — Maestria nos Cinco Gêneros",
                    "Produzindo textos dignos de publicação internacional sob limite de tempo.",
                    listOf(
                        "Essay C2: Integrando Dois Textos-Fonte Opostos" to "Avaliação crítica e posição autoral original",
                        "Article C2: Estilo Jornalístico / Cultural Brilhante" to "Hook, narrativa, análise e conclusão circular",
                        "Report C2: Diagnóstico Institucional Profundo" to "Dados, limitações, cenários e plano de ação",
                        "Review C2: Crítica Estética ou de Produto Sofisticada" to "Vocabulário sensorial, comparação e veredicto",
                        "Letter C2: Correspondência Diplomática ou Editorial" to "Persuasão elegante ao editor ou conselho",
                        "Checklist Estilístico C2: Precisão, Ritmo e Registro" to "Elevando cada frase acima da média",
                        "Variedade Sintática Máxima em 280 Palavras" to "Combinando inversão, concessão invertida, cleft e particípio",
                        "Eliminando Calques e Repetições Invisíveis" to "Revisão cirúrgica de rascunhos C2",
                        "Simulado Escrito Cronometrado Parte 1 (Ensaio Analítico)" to "Planejamento + escrita limpa",
                        "Simulado Escrito Cronometrado Parte 2 (Carta / Relatório)" to "Domínio total de registro"
                    )
                ),
                ModuleSeed(
                    "Módulo 19: Revisão Global de Maestria (CPE Prep)",
                    "Lapidação final de gramática, léxico, escuta e leitura em nível quase nativo.",
                    listOf(
                        "Uso da Língua C2: Open Cloze de Precisão Máxima" to "Preposições, auxiliares e elos coesivos ocultos",
                        "Uso da Língua C2: Word Formation & Morfologia" to "Prefixação dupla e sufixos raros",
                        "Uso da Língua C2: Key Word Transformations" to "Reescrevendo frases mantendo 100% do significado",
                        "Sutilezas Semânticas e Collocations das 15.000 Palavras" to "Revisão ativa de pares e idioms",
                        "Phrasal Verbs Complexos e Idioms Literários" to "Contextos formais e informais",
                        "Leitura Literária e Filosófica Cronometrada" to "Inferência de atitude, tom e estrutura retórica",
                        "Listening Extremo: Sotaques, Ironia e Debates Rápidos" to "6 faixas de nível nativo pleno",
                        "Produção Escrita Livre C2 (5 Desafios de Alto Rigor)" to "Avaliação por coerência, estilo e precisão",
                        "Entrevista Oral C2 (Tópicos Abstratos e Improviso)" to "Sustentando argumento por múltiplos turnos",
                        "Auditoria Final de Maestria C2" to "Preparação completa para o Exame Final de Maestria"
                    )
                ),
                ModuleSeed(
                    "Módulo 20: Exame Simulado & Consagração C2 (15.000 Palavras)",
                    "Consolidação definitiva da jornada A1 -> C2 rumo à Certificação Máxima.",
                    listOf(
                        "Síntese Histórica e Evolutiva da Língua Inglesa" to "Do Old English ao inglês global contemporâneo",
                        "Variedades Globais e Futuro do Inglês" to "World Englishes, norma culta internacional e identidade",
                        "Revisão Suprema de Sintaxe: Da Base A1 à Retórica C2" to "Visão panorâmica de toda a arquitetura da língua",
                        "Revisão Suprema Lexical: 15.000 Palavras em Contexto" to "Precisão, registro e expressividade",
                        "Simulado Final — Bloco Gramática & Estilística C2" to "8 questões de rigor máximo",
                        "Simulado Final — Bloco Leitura Crítica & Literária C2" to "6 questões de interpretação e subtexto",
                        "Simulado Final — Bloco Listening Global C2" to "6 faixas sem apoio visual",
                        "Simulado Final — Bloco Comunicação Escrita C2" to "5 desafios avaliados pela IA",
                        "Plano de Manutenção Contínua Pós-C2" to "Leitura, mídia, escrita e imersão vitalícia",
                        "Cerimônia Pré-Exame: Pronto Para o Certificado C2!" to "Desbloqueie o Exame Oficial Final de Maestria C2"
                    )
                )
            )
        )
    }
}

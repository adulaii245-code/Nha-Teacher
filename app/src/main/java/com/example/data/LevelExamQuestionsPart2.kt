package com.example.data

import com.example.model.ExamBlockType
import com.example.model.ExamQuestion

internal object LevelExamQuestionsPart2 {

    val b2Exam: List<ExamQuestion> by lazy {
        listOf(
            // Bloco 1: Gramática (8)
            ExamQuestion(
                id = "b2_ex_g1",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Complete a Mixed Conditional (condição passada com efeito presente):",
                contextEn = "If we ___ the backup earlier this morning, we ___ scrambling to recover files right now.",
                options = listOf(
                    "had run / wouldn't be",
                    "ran / wouldn't have been",
                    "had run / wouldn't have been",
                    "would run / aren't"
                ),
                correctIndex = 0,
                relatedModuleNumber = 1
            ),
            ExamQuestion(
                id = "b2_ex_g2",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Escolha o modal perfeito que expressa dedução lógica negativa no passado:",
                contextEn = "Elena ___ missed the deadline on purpose; she's the most meticulous analyst on the team.",
                options = listOf("can't have", "mustn't have", "shouldn't have", "needn't"),
                correctIndex = 0,
                relatedModuleNumber = 1
            ),
            ExamQuestion(
                id = "b2_ex_g3",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Use Future Perfect para uma meta já concluída antes de um prazo futuro:",
                contextEn = "By the end of Q4, our engineering squad ___ the entire migration.",
                options = listOf("will have completed", "will be completing", "completes", "had completed"),
                correctIndex = 0,
                relatedModuleNumber = 2
            ),
            ExamQuestion(
                id = "b2_ex_g4",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Complete a Participle Clause sem criar 'dangling participle':",
                contextEn = "___ the client's strict security requirements, the team redesigned the login flow.",
                options = listOf(
                    "Having reviewed",
                    "Reviewed",
                    "Having been review",
                    "To reviewing"
                ),
                correctIndex = 0,
                relatedModuleNumber = 4
            ),
            ExamQuestion(
                id = "b2_ex_g5",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Aplique a Reporting Passive impessoal corretamente:",
                contextEn = "The startup is widely believed ___ over ten million dollars in its seed round.",
                options = listOf("to have raised", "having raised", "that it raised", "to raising"),
                correctIndex = 0,
                relatedModuleNumber = 5
            ),
            ExamQuestion(
                id = "b2_ex_g6",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Diferencie o sentido após 'regret' e 'try':",
                contextEn = "We regret ___ you that the role has been filled, though we'll try ___ your profile for future openings.",
                options = listOf("to inform / keeping", "informing / to keep", "to inform / to keep", "informing / keeping"),
                correctIndex = 0,
                relatedModuleNumber = 6
            ),
            ExamQuestion(
                id = "b2_ex_g7",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Use 'Wish' para arrependimento passado e irritação presente:",
                contextEn = "I wish I ___ spoken so hastily yesterday, and I wish you ___ interrupt me during calls.",
                options = listOf("hadn't / wouldn't", "didn't / didn't", "wouldn't have / don't", "haven't / won't"),
                correctIndex = 0,
                relatedModuleNumber = 3
            ),
            ExamQuestion(
                id = "b2_ex_g8",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Escolha a Cleft Sentence e a regência exatas:",
                contextEn = "___ makes this proposal compelling is its focus on ___ risk rather than cutting corners.",
                options = listOf("What / mitigating", "That / mitigate", "Which / to mitigate", "It / mitigating"),
                correctIndex = 0,
                relatedModuleNumber = 14
            ),

            // Bloco 2: Reading (6)
            ExamQuestion(
                id = "b2_ex_r1",
                block = ExamBlockType.READING,
                promptPt = "Leia o trecho de estratégia corporativa e responda:",
                contextEn = "While aggressive discounting boosted Q1 user acquisition, subsequent retention data revealed that bargain-driven sign-ups churned twice as fast as organic users. Management has therefore opted to phase out broad coupons in favor of referral incentives.",
                options = listOf(
                    "Descontos atraíram usuários pouco fiéis; a empresa trocará cupons gerais por indicações.",
                    "Os cupons dobraram a retenção de longo prazo no primeiro trimestre.",
                    "A gestão decidiu ampliar descontos agressivos durante todo o ano.",
                    "Usuários orgânicos cancelaram mais rápido que os de promoção."
                ),
                correctIndex = 0,
                relatedModuleNumber = 7
            ),
            ExamQuestion(
                id = "b2_ex_r2",
                block = ExamBlockType.READING,
                promptPt = "Leia a análise científica: O que o autor alerta sobre o estudo?",
                contextEn = "Although the longitudinal study observed a strong correlation between late-night screen exposure and reduced sleep quality, the researchers caution against jumping to causal conclusions, noting that pre-existing anxiety could be driving both habits.",
                options = listOf(
                    "Correlação não prova causalidade; a ansiedade prévia pode explicar ambos os fatores.",
                    "O estudo provou definitivamente que telas causam ansiedade crônica.",
                    "O uso de telas à noite melhora a qualidade do sono.",
                    "Os pesquisadores ignoraram a variável ansiedade."
                ),
                correctIndex = 0,
                relatedModuleNumber = 12
            ),
            ExamQuestion(
                id = "b2_ex_r3",
                block = ExamBlockType.READING,
                promptPt = "Leia o e-mail diplomático: Qual é a intenção principal da remetente?",
                contextEn = "Granted, your engineering team has gone the extra mile to keep the legacy server running. Nevertheless, given the mounting maintenance costs, we would be remiss if we didn't revisit the migration timeline before next quarter.",
                options = listOf(
                    "Reconhecer o esforço da equipe, mas insistir na revisão urgente do cronograma de migração.",
                    "Cancelar permanentemente a migração do servidor legado.",
                    "Demitir os engenheiros por custos elevados.",
                    "Parabenizar a equipe sem propor nenhuma mudança."
                ),
                correctIndex = 0,
                relatedModuleNumber = 8
            ),
            ExamQuestion(
                id = "b2_ex_r4",
                block = ExamBlockType.READING,
                promptPt = "Qual é o sentido da expressão idiomática no contexto abaixo?",
                contextEn = "With the regulatory audit only ten days away, cutting corners on documentation could easily backfire and cost us the certification.",
                options = listOf(
                    "Economizar esforço ou pular etapas importantes de forma arriscada.",
                    "Contratar mais auditores externos.",
                    "Reduzir o tamanho físico do escritório.",
                    "Adiantar a auditoria em dez dias."
                ),
                correctIndex = 0,
                relatedModuleNumber = 9
            ),
            ExamQuestion(
                id = "b2_ex_r5",
                block = ExamBlockType.READING,
                promptPt = "Leia a notícia econômica: O que significa 'weather the storm'?",
                contextEn = "Firms that diversified their supply chains back in 2023 are far better positioned to weather the storm of rising shipping tariffs than competitors dependent on a single region.",
                options = listOf(
                    "Atravessar e suportar com sucesso um período difícil.",
                    "Declarar falência imediata.",
                    "Aumentar tarifas de transporte marítimo.",
                    "Suspender exportações durante tempestades climáticas."
                ),
                correctIndex = 0,
                relatedModuleNumber = 12
            ),
            ExamQuestion(
                id = "b2_ex_r6",
                block = ExamBlockType.READING,
                promptPt = "Leia a crítica de política urbana e identifique o argumento central:",
                contextEn = "Expanding highway lanes rarely alleviates urban congestion for long; instead, improved capacity tends to induce additional car trips. Investing in reliable rail transit yields far more durable relief.",
                options = listOf(
                    "Ampliar rodovias gera mais tráfego induzido; transporte sobre trilhos traz alívio duradouro.",
                    "Construir mais faixas de rodovia resolve definitivamente o trânsito.",
                    "Trens não influenciam a escolha dos motoristas.",
                    "A cidade deve proibir investimentos em ferrovias."
                ),
                correctIndex = 0,
                relatedModuleNumber = 18
            ),

            // Bloco 3: Listening (6)
            ExamQuestion(
                id = "b2_ex_l1",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça a fala do gerente de produto e identifique o ponto crítico:",
                audioText = "Look, I appreciate everyone putting in extra hours, yet our scope has crept way beyond the original brief. Unless we defer two secondary features to phase two, we're bound to miss Friday's release window.",
                options = listOf(
                    "O escopo cresceu demais; é preciso adiar duas funções secundárias para cumprir sexta-feira.",
                    "A equipe precisa adicionar ainda mais funções antes de sexta.",
                    "O lançamento já ocorreu na semana passada.",
                    "O projeto foi encerrado por falta de orçamento."
                ),
                correctIndex = 0,
                relatedModuleNumber = 7
            ),
            ExamQuestion(
                id = "b2_ex_l2",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça o comentário sobre ironia/understatement britânico:",
                audioText = "When the supplier missed three consecutive shipments, their director casually remarked that things were 'slightly behind schedule.' Honestly, that was a bit of an understatement.",
                options = listOf(
                    "O diretor minimizou um atraso grave ao chamá-lo de 'ligeiramente atrasado'.",
                    "Todas as entregas chegaram adiantadas.",
                    "O falante concordou que o problema era minúsculo.",
                    "O fornecedor nunca atrasou antes."
                ),
                correctIndex = 0,
                relatedModuleNumber = 17
            ),
            ExamQuestion(
                id = "b2_ex_l3",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça a análise retrospectiva (Post-Mortem):",
                audioText = "If we had conducted usability testing before locking the UI design, we wouldn't have had to rebuild half the onboarding flow after launch. At least now we know better.",
                options = listOf(
                    "Não fizeram teste de usabilidade antes do design final e precisaram refazer metade do fluxo.",
                    "Os testes iniciais evitaram qualquer retrabalho após o lançamento.",
                    "O fluxo de onboarding não precisou de ajustes.",
                    "Decidiram nunca mais testar com usuários."
                ),
                correctIndex = 0,
                relatedModuleNumber = 3
            ),
            ExamQuestion(
                id = "b2_ex_l4",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça o trecho da palestra sobre economia do trabalho:",
                audioText = "Contrary to widespread fears, automation hasn't simply wiped out jobs across the board; rather, it has reshaped which skills command a premium, placing greater weight on problem-solving and cross-functional communication.",
                options = listOf(
                    "A automação redefiniu quais habilidades são mais valorizadas, como resolução de problemas e comunicação.",
                    "A automação eliminou todos os empregos existentes.",
                    "Habilidades de comunicação perderam todo o valor.",
                    "Nada mudou no mercado de trabalho."
                ),
                correctIndex = 0,
                relatedModuleNumber = 12
            ),
            ExamQuestion(
                id = "b2_ex_l5",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça a negociação comercial:",
                audioText = "We're prepared to lower the annual licensing fee by twelve percent, provided that your organization commits to a two-year agreement and settles the first invoice within fifteen days.",
                options = listOf(
                    "Reduzem a taxa em 12% sob duas condições: contrato de 2 anos e pagamento em 15 dias.",
                    "Oferecem desconto incondicional de 50%.",
                    "Recusam qualquer flexibilidade no preço anual.",
                    "Exigem contrato de 10 anos sem desconto."
                ),
                correctIndex = 0,
                relatedModuleNumber = 7
            ),
            ExamQuestion(
                id = "b2_ex_l6",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça o podcast sobre hábitos digitais:",
                audioText = "People are often bitterly disappointed when productivity apps fail to transform their routine overnight, overlooking the fact that tools merely amplify existing habits rather than creating discipline from scratch.",
                options = listOf(
                    "Ferramentas de produtividade amplificam hábitos já existentes, mas não criam disciplina sozinhas.",
                    "Aplicativos transformam a rotina instantaneamente sem esforço.",
                    "Ninguém deveria usar ferramentas digitais.",
                    "Disciplina é totalmente irrelevante."
                ),
                correctIndex = 0,
                relatedModuleNumber = 11
            ),

            // Bloco 4: Writing (5)
            ExamQuestion(
                id = "b2_ex_w1",
                block = ExamBlockType.WRITING,
                promptPt = "Escreva um mini-ensaio (80+ palavras) analisando uma decisão passada que impacta o presente, usando pelo menos 1 3rd/Mixed Conditional e 1 Modal Perfeito (should have / must have / might have).",
                rubricPt = "Nível B2: Correção sintática de condicionais complexas e modais perfeitos, com coesão argumentativa.",
                relatedModuleNumber = 1
            ),
            ExamQuestion(
                id = "b2_ex_w2",
                block = ExamBlockType.WRITING,
                promptPt = "Redija um e-mail executivo diplomático (80+ palavras) renegociando um prazo com um cliente sem perder a credibilidade, propondo uma solução alternativa.",
                rubricPt = "Nível B2: Tom profissional/BLUF, uso de softeners/conectores de contraste e vocabulário corporativo preciso.",
                relatedModuleNumber = 7
            ),
            ExamQuestion(
                id = "b2_ex_w3",
                block = ExamBlockType.WRITING,
                promptPt = "Debata prós e contras da Inteligência Artificial na educação (80+ palavras), usando hedging ('arguably', 'tends to') e concessão ('While I acknowledge...').",
                rubricPt = "Nível B2: Argumentação equilibrada, linguagem ponderada (hedging) e uso preciso de collocations.",
                relatedModuleNumber = 8
            ),
            ExamQuestion(
                id = "b2_ex_w4",
                block = ExamBlockType.WRITING,
                promptPt = "Escreva um breve relatório (70+ palavras) descrevendo um problema técnico ou operacional e recomendando duas melhorias usando voz passiva ou Participle Clauses.",
                rubricPt = "Nível B2: Registro objetivo de report, uso natural de passiva/particípios e vocabulário técnico-corporativo.",
                relatedModuleNumber = 18
            ),
            ExamQuestion(
                id = "b2_ex_w5",
                block = ExamBlockType.WRITING,
                promptPt = "Escreva uma resposta em inglês usando naturalmente pelo menos 2 expressões idiomáticas ou phrasal verbs de 3 partes (ex: live up to, put up with, go the extra mile, cut corners).",
                rubricPt = "Nível B2: Aplicação idiomática natural, precisa e coerente com o contexto escolhido.",
                relatedModuleNumber = 10
            )
        )
    }

    val c1Exam: List<ExamQuestion> by lazy {
        listOf(
            // Bloco 1: Gramática (8)
            ExamQuestion(
                id = "c1_ex_g1",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Complete a inversão negativa correlativa:",
                contextEn = "No sooner ___ the quarterly figures ___ investors began questioning the guidance.",
                options = listOf(
                    "had we published / than",
                    "did we publish / when",
                    "we had published / than",
                    "have we published / that"
                ),
                correctIndex = 0,
                relatedModuleNumber = 1
            ),
            ExamQuestion(
                id = "c1_ex_g2",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Aplique o Subjuntivo Mandativo formal na negativa:",
                contextEn = "The compliance committee insisted that the vendor ___ sensitive logs unencrypted.",
                options = listOf("not store", "doesn't store", "wouldn't store", "not stores"),
                correctIndex = 0,
                relatedModuleNumber = 4
            ),
            ExamQuestion(
                id = "c1_ex_g3",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Escolha a condicional invertida formal e a contrafactual exata:",
                contextEn = "___ earlier, we would have averted the bottleneck; ___ any issues arise now, alert ops immediately.",
                options = listOf("Had we acted / should", "If we acted / were", "Were we acted / had", "Did we act / should"),
                correctIndex = 0,
                relatedModuleNumber = 2
            ),
            ExamQuestion(
                id = "c1_ex_g4",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Diferencie 'needn't have' de 'didn't need to':",
                contextEn = "I spent three hours translating the appendix, only to learn later that I ___—they already had a Portuguese version.",
                options = listOf("needn't have bothered", "didn't need to bother", "mustn't have bothered", "couldn't bother"),
                correctIndex = 0,
                relatedModuleNumber = 3
            ),
            ExamQuestion(
                id = "c1_ex_g5",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Aplique 'Only after' com inversão na posição exata:",
                contextEn = "Only after the audit concluded ___ the true scope of the discrepancy.",
                options = listOf(
                    "did the board grasp",
                    "the board grasped",
                    "did the board grasped",
                    "grasped the board"
                ),
                correctIndex = 0,
                relatedModuleNumber = 1
            ),
            ExamQuestion(
                id = "c1_ex_g6",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Complete a inversão concessiva e o uso preposicional:",
                contextEn = "___ the regulation may appear, it provides the legal framework ___ long-term trust depends.",
                options = listOf(
                    "Complex though / on which",
                    "Though complex / which",
                    "However complex / that",
                    "Despite complex / on whom"
                ),
                correctIndex = 0,
                relatedModuleNumber = 4
            ),
            ExamQuestion(
                id = "c1_ex_g7",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Escolha a Cleft Sentence e o particípio absoluto corretos:",
                contextEn = "It wasn't until midnight ___ the deployment stabilized, ___ everyone exhausted yet relieved.",
                options = listOf("that / leaving", "when / left", "which / having left", "until / leaving"),
                correctIndex = 0,
                relatedModuleNumber = 5
            ),
            ExamQuestion(
                id = "c1_ex_g8",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Selecione a regência verbal C1 livre de interferência do português:",
                contextEn = "During the hearing, counsel ___ the need for strict oversight and ___ whether existing safeguards suffice.",
                options = listOf(
                    "emphasized / questioned",
                    "emphasized about / discussed about",
                    "comprised of / insisted on",
                    "explained us / asked about"
                ),
                correctIndex = 0,
                relatedModuleNumber = 16
            ),

            // Bloco 2: Reading (6)
            ExamQuestion(
                id = "c1_ex_r1",
                block = ExamBlockType.READING,
                promptPt = "Leia o comentário editorial e identifique o subtexto:",
                contextEn = "\"While the minister's remarks were undoubtedly spirited, one cannot help noticing that they conspicuously bypassed any concrete funding mechanism, leaving local councils to square the circle on their own.\"",
                options = listOf(
                    "O autor critica com elegância a ausência de plano financeiro prático no discurso do ministro.",
                    "O autor elogia a precisão orçamentária detalhada pelo ministro.",
                    "Os conselhos locais receberam recursos extras imediatos.",
                    "O texto trata de geometria urbana."
                ),
                correctIndex = 0,
                relatedModuleNumber = 10
            ),
            ExamQuestion(
                id = "c1_ex_r2",
                block = ExamBlockType.READING,
                promptPt = "Leia o resumo acadêmico: Qual é a postura metodológica do estudo?",
                contextEn = "Though the pilot data appears to substantiate the hypothesis that micro-breaks bolster cognitive stamina, the modest sample size precludes sweeping generalizations; longitudinal replication is warranted.",
                options = listOf(
                    "Os resultados preliminares são promissores, mas exigem amostra maior e estudo longitudinal antes de generalizar.",
                    "O estudo prova com certeza absoluta a hipótese para toda a população.",
                    "As micro-pausas prejudicaram a resistência cognitiva.",
                    "Os autores descartam qualquer pesquisa futura."
                ),
                correctIndex = 0,
                relatedModuleNumber = 9
            ),
            ExamQuestion(
                id = "c1_ex_r3",
                block = ExamBlockType.READING,
                promptPt = "Analise a comunicação executiva de M&A: Qual é o maior risco apontado?",
                contextEn = "On paper, the acquisition promises compelling operational synergies; in practice, disparate engineering cultures and unaddressed technical debt could erode projected margins within eighteen months.",
                options = listOf(
                    "Divergência cultural e dívida técnica podem anular os ganhos projetados em 18 meses.",
                    "Não existe nenhuma sinergia nem no papel.",
                    "As margens certamente dobrarão no primeiro mês.",
                    "O único risco é regulatório."
                ),
                correctIndex = 0,
                relatedModuleNumber = 8
            ),
            ExamQuestion(
                id = "c1_ex_r4",
                block = ExamBlockType.READING,
                promptPt = "Leia o ensaio sobre ética algorítmica: O que o termo 'opaque' implica?",
                contextEn = "When automated credit scoring relies on opaque proprietary models, applicants denied loans are effectively stripped of meaningful recourse, turning procedural fairness into an empty slogan.",
                options = listOf(
                    "Modelos fechados e incompreensíveis impedem o cidadão de contestar decisões injustas.",
                    "Os algoritmos explicam cada critério com total transparência.",
                    "A justiça procedimental é fortalecida pelo segredo industrial.",
                    "Todos os pedidos de crédito são aprovados automaticamente."
                ),
                correctIndex = 0,
                relatedModuleNumber = 14
            ),
            ExamQuestion(
                id = "c1_ex_r5",
                block = ExamBlockType.READING,
                promptPt = "Leia a crítica cultural: Como o autor avalia o filme?",
                contextEn = "Visually arresting and anchored by a remarkably nuanced lead performance, the film nonetheless falters in its final act, succumbing to heavy-handed exposition that undercuts its earlier subtlety.",
                options = listOf(
                    "Elogia fotografia e atuação principal, mas critica o excesso didático no ato final.",
                    "Considera o filme visualmente fraco do início ao fim.",
                    "Acredita que o ato final foi a parte mais sutil.",
                    "Detestou a atuação do protagonista."
                ),
                correctIndex = 0,
                relatedModuleNumber = 17
            ),
            ExamQuestion(
                id = "c1_ex_r6",
                block = ExamBlockType.READING,
                promptPt = "Qual é o significado de 'beg the question' / 'foregone conclusion' neste trecho?",
                contextEn = "Treating rapid adoption as a foregone conclusion overlooks entrenched institutional inertia; far from being inevitable, transformation hinges on aligning incentives across mid-level managers.",
                options = listOf(
                    "Assumir como inevitável algo que na verdade depende de alinhar incentivos e vencer inércia.",
                    "Comprovar que a mudança acontecerá automaticamente sem gestão.",
                    "Ignorar a média gerência por ser irrelevante.",
                    "Concluir o projeto antes de iniciá-lo."
                ),
                correctIndex = 0,
                relatedModuleNumber = 13
            ),

            // Bloco 3: Listening (6)
            ExamQuestion(
                id = "c1_ex_l1",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça a fala do executivo em reunião de conselho:",
                audioText = "Seldom have we faced such acute margin compression alongside shifting buyer expectations. Rather than resorting to across-the-board layoffs, we ought to double down on our highest-retention enterprise vertical.",
                options = listOf(
                    "Em vez de demissões generalizadas, propõe focar no segmento corporativo de maior retenção.",
                    "Defende demitir metade da empresa imediatamente.",
                    "Afirma que as margens estão crescendo rapidamente.",
                    "Quer abandonar clientes corporativos."
                ),
                correctIndex = 0,
                relatedModuleNumber = 8
            ),
            ExamQuestion(
                id = "c1_ex_l2",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça a entrevista com um pesquisador e identifique sua ressalva:",
                audioText = "To be fair, the baseline model performs admirably on structured benchmarks. Having said that, real-world clinical settings are messy, and a tool that falters under edge-case ambiguity could do more harm than good.",
                options = listOf(
                    "Reconhece bom desempenho em testes controlados, mas teme falhas em casos clínicos ambíguos.",
                    "Aprova o uso clínico imediato sem supervisão.",
                    "Diz que testes estruturados são mais difíceis que hospitais reais.",
                    "Afirma que o modelo nunca falha."
                ),
                correctIndex = 0,
                relatedModuleNumber = 11
            ),
            ExamQuestion(
                id = "c1_ex_l3",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça a resposta diplomática a uma pergunta difícil:",
                audioText = "With all due respect, framing this purely as a cost-cutting exercise misses the strategic rationale. What we are really pursuing is long-term resilience across volatile supply routes.",
                options = listOf(
                    "Rejeita educadamente a premissa de mero corte de custos e reenquadra como resiliência estratégica.",
                    "Confirma que o único objetivo é demitir e cortar gastos.",
                    "Encerra a entrevista sem responder.",
                    "Concorda integralmente com a pergunta."
                ),
                correctIndex = 0,
                relatedModuleNumber = 10
            ),
            ExamQuestion(
                id = "c1_ex_l4",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça o comentário sobre economia comportamental:",
                audioText = "Companies frequently succumb to the sunk cost fallacy—pouring further capital into a floundering initiative simply because of what has already been spent, rather than evaluating future returns objectively.",
                options = listOf(
                    "Empresas insistem em projetos ruins por causa do dinheiro já gasto em vez de avaliar retorno futuro.",
                    "Empresas sempre encerram projetos ruins no primeiro dia.",
                    "A falácia do custo irrecuperável ajuda a economizar capital.",
                    "Investimentos passados garantem lucro futuro."
                ),
                correctIndex = 0,
                relatedModuleNumber = 14
            ),
            ExamQuestion(
                id = "c1_ex_l5",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça o debate sobre educação e tecnologia:",
                audioText = "Were universities to focus exclusively on narrow vocational skills, graduates might thrive in their first job yet struggle a decade later when those tools become obsolete. Critical synthesis remains indispensable.",
                options = listOf(
                    "Focar só em ferramentas atuais prejudica a adaptação em 10 anos; síntese crítica é indispensável.",
                    "Universidades devem eliminar pensamento crítico e ensinar só ferramentas.",
                    "Ferramentas tecnológicas nunca ficam obsoletas.",
                    "Graduados não precisam pensar criticamente."
                ),
                correctIndex = 0,
                relatedModuleNumber = 2
            ),
            ExamQuestion(
                id = "c1_ex_l6",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça o feedback de liderança:",
                audioText = "Your technical analysis was thorough, yet during Q&A you tended to over-explain minor caveats, which inadvertently diluted your core recommendation. Lead with the headline, then defend details only if challenged.",
                options = listOf(
                    "A análise foi sólida, mas explicou ressalvas demais no Q&A; deve liderar com a recomendação central.",
                    "A análise técnica estava errada e superficial.",
                    "Deveria falar por ainda mais tempo sobre detalhes secundários.",
                    "Não respondeu nenhuma pergunta do Q&A."
                ),
                correctIndex = 0,
                relatedModuleNumber = 15
            ),

            // Bloco 4: Writing (5)
            ExamQuestion(
                id = "c1_ex_w1",
                block = ExamBlockType.WRITING,
                promptPt = "Redija um argumento executivo (90+ palavras) sobre governança ou estratégia usando obrigatoriamente uma inversão negativa (ex: 'Not only...', 'Seldom...') e uma condicional invertida ('Had we...' / 'Were we to...').",
                rubricPt = "Nível C1: Inversão e condicional formal sem erro de auxiliar/ordem, registro executivo coeso e collocations naturais.",
                relatedModuleNumber = 1
            ),
            ExamQuestion(
                id = "c1_ex_w2",
                block = ExamBlockType.WRITING,
                promptPt = "Escreva uma resposta diplomática (80+ palavras) recusando um pedido urgente de um stakeholder importante sem prejudicar a relação, usando subjuntivo mandativo ou softeners C1.",
                rubricPt = "Nível C1: Tom diplomático impecável, clareza de limites e fluidez pragmática.",
                relatedModuleNumber = 6
            ),
            ExamQuestion(
                id = "c1_ex_w3",
                block = ExamBlockType.WRITING,
                promptPt = "Produza uma síntese crítica (100+ palavras) avaliando os limites éticos e benefícios da automação por IA na medicina ou direito, aplicando hedging acadêmico e nominalização equilibrada.",
                rubricPt = "Nível C1: Registro acadêmico/analítico sólido, vocabulário abstrato exato e pontuação variada.",
                relatedModuleNumber = 9
            ),
            ExamQuestion(
                id = "c1_ex_w4",
                block = ExamBlockType.WRITING,
                promptPt = "Reescreva em inglês elegante de nível C1 a ideia: 'Mesmo sendo difícil no começo, só depois que mudamos a estratégia conseguimos virar o jogo.' Use concessão invertida e 'Only after...'.",
                rubricPt = "Nível C1: Concessão invertida ('Difficult though...') e inversão correta em 'Only after... did we...'.",
                relatedModuleNumber = 4
            ),
            ExamQuestion(
                id = "c1_ex_w5",
                block = ExamBlockType.WRITING,
                promptPt = "Escreva um breve editorial (90+ palavras) incorporando pelo menos 2 collocations avançadas e 1 expressão idiomática de registro culto (ex: watershed moment, double-edged sword, boil down to).",
                rubricPt = "Nível C1: Densidade lexical natural, sem calques do português e com fechamento persuasivo.",
                relatedModuleNumber = 7
            )
        )
    }

    val c2Exam: List<ExamQuestion> by lazy {
        listOf(
            // Bloco 1: Gramática e Estilística (8)
            ExamQuestion(
                id = "c2_ex_g1",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Escolha a concessão literária invertida sem artigo antes de substantivo:",
                contextEn = "___ he undoubtedly is, even the veteran negotiator struggled to broker a compromise.",
                options = listOf(
                    "Shrewd strategist though",
                    "A shrewd strategist though",
                    "Though shrewd strategist",
                    "As shrewd strategist"
                ),
                correctIndex = 0,
                relatedModuleNumber = 1
            ),
            ExamQuestion(
                id = "c2_ex_g2",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Selecione o par semântico exato em prosa culta:",
                contextEn = "Rather than ___ partisan outrage, a ___ judge must weigh the statute without personal bias.",
                options = listOf(
                    "eliciting / disinterested",
                    "illicit / uninterested",
                    "inferring / disinterested",
                    "implying / uninterested"
                ),
                correctIndex = 0,
                relatedModuleNumber = 2
            ),
            ExamQuestion(
                id = "c2_ex_g3",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Complete a inversão rara enfática e a fórmula subjuntiva:",
                contextEn = "Not for one fleeting instant ___ their resolve, ___ that the odds were stacked against them.",
                options = listOf(
                    "did they abandon / albeit",
                    "they abandoned / notwithstanding",
                    "had they abandoned / lest",
                    "did they abandon / despite"
                ),
                correctIndex = 0,
                relatedModuleNumber = 3
            ),
            ExamQuestion(
                id = "c2_ex_g4",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Identifique o uso preciso de 'flaunt/flout' e 'comprise/compose':",
                contextEn = "The consortium ___ seven sovereign funds refused to ___ long-standing disclosure norms.",
                options = listOf(
                    "comprising / flout",
                    "comprised / flaunt",
                    "comprising / flaunt",
                    "composing of / flout"
                ),
                correctIndex = 0,
                relatedModuleNumber = 2
            ),
            ExamQuestion(
                id = "c2_ex_g5",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Escolha a cláusula condicional literária e a regência exata:",
                contextEn = "___ for the whistle-blower's testimony, the scheme might well have escaped scrutiny ___ perpetuity.",
                options = listOf(
                    "Were it not / in",
                    "If it wasn't / to",
                    "Had it not / for",
                    "Were not it / by"
                ),
                correctIndex = 0,
                relatedModuleNumber = 5
            ),
            ExamQuestion(
                id = "c2_ex_g6",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Complete a oração sem erro de modificador ou concordância complexa:",
                contextEn = "Two-thirds of the manuscript, ___ by meticulous footnotes, ___ already undergone peer review.",
                options = listOf(
                    "bolstered / has",
                    "bolstering / have",
                    "bolstered / have",
                    "having bolster / has"
                ),
                correctIndex = 0,
                relatedModuleNumber = 3
            ),
            ExamQuestion(
                id = "c2_ex_g7",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Selecione o phrasal verb C2 e a estrutura com 'lest':",
                contextEn = "Analysts had to ___ the discrepancy quickly, ___ investors misconstrue it as systemic fraud.",
                options = listOf(
                    "iron out / lest",
                    "palm off / unless",
                    "peter out / lest",
                    "chalk up / provided"
                ),
                correctIndex = 0,
                relatedModuleNumber = 4
            ),
            ExamQuestion(
                id = "c2_ex_g8",
                block = ExamBlockType.GRAMMAR,
                promptPt = "Escolha a transformação estilística C2 mais fiel e concisa (Key Word Transformation):",
                contextEn = "Original: Nobody expected the peace talks to yield anything at all. -> Little ___ anything at all.",
                options = listOf(
                    "did anyone expect the peace talks to yield",
                    "anyone expected that the peace talks would yield",
                    "did anyone expected the peace talks yielding",
                    "was anyone expecting of peace talks to yield"
                ),
                correctIndex = 0,
                relatedModuleNumber = 19
            ),

            // Bloco 2: Reading Crítico e Literário (6)
            ExamQuestion(
                id = "c2_ex_r1",
                block = ExamBlockType.READING,
                promptPt = "Leia o fragmento literário: O que o narrador revela indiretamente sobre si?",
                contextEn = "\"I prided myself on maintaining impeccable decorum throughout the tribunal; indeed, had anyone remarked upon my silence during my brother's plea, they would doubtless have mistaken it for stoic dignity rather than mere self-preservation.\"",
                options = listOf(
                    "Sua aparente dignidade estoica disfarçava covardia e autopreservação ao abandonar o irmão.",
                    "Ele defendeu o irmão com paixão diante do tribunal.",
                    "Todos sabiam que ele estava apavorado.",
                    "Ele desrespeitou o tribunal com gritos."
                ),
                correctIndex = 0,
                relatedModuleNumber = 8
            ),
            ExamQuestion(
                id = "c2_ex_r2",
                block = ExamBlockType.READING,
                promptPt = "Leia o trecho econômico: O que significa 'a Pyrrhic victory'?",
                contextEn = "By slashing R&D to meet quarterly EPS targets, management secured a Pyrrhic victory: the stock ticked up two percent on Monday, yet the company ceded its technological moat for the next five years.",
                options = listOf(
                    "Uma vitória de curto prazo obtida a um custo devastador que compromete o futuro.",
                    "Um triunfo histórico sem nenhum efeito colateral.",
                    "Uma derrota imediata no pregão de segunda-feira.",
                    "Um aumento maciço em investimentos de P&D."
                ),
                correctIndex = 0,
                relatedModuleNumber = 10
            ),
            ExamQuestion(
                id = "c2_ex_r3",
                block = ExamBlockType.READING,
                promptPt = "Analise a cláusula jurídica em estilo Plain English vs. clássico:",
                contextEn = "Notwithstanding any provision herein to the contrary, neither party shall be liable for consequential damages arising from force majeure, provided that prompt written notice is furnished.",
                options = listOf(
                    "Mesmo havendo outras cláusulas, nenhuma parte responde por danos indiretos de força maior se avisar por escrito logo.",
                    "Ambas as partes pagam multa integral em qualquer catástrofe natural.",
                    "Aviso verbal dispensa notificação escrita.",
                    "A cláusula anula todo o contrato imediatamente."
                ),
                correctIndex = 0,
                relatedModuleNumber = 6
            ),
            ExamQuestion(
                id = "c2_ex_r4",
                block = ExamBlockType.READING,
                promptPt = "Leia a sátira jornalística: Qual é o alvo real da crítica?",
                contextEn = "\"Our city's bold new sustainability taskforce proudly unveiled its 400-page manifesto today—printed on glossy non-recyclable stock and flown in by private courier to a resort summit.\"",
                options = listOf(
                    "A hipocrisia entre o discurso sustentável e as práticas ecologicamente custosas do comitê.",
                    "O tamanho excessivo das fontes tipográficas do documento.",
                    "O sucesso logístico exemplar da entrega.",
                    "A economia de papel obtida pela reunião."
                ),
                correctIndex = 0,
                relatedModuleNumber = 12
            ),
            ExamQuestion(
                id = "c2_ex_r5",
                block = ExamBlockType.READING,
                promptPt = "Leia o ensaio filosófico: Qual falácia o autor denuncia?",
                contextEn = "To argue that consciousness cannot emerge from neural circuitry merely because we cannot yet picture how neurons feel 'redness' is to confuse a current limit of our imagination with a metaphysical impossibility.",
                options = listOf(
                    "Confundir nossa incapacidade atual de imaginar um mecanismo com impossibilidade lógica/metafísica.",
                    "Provar que neurônios nunca produzem consciência.",
                    "Defender que cores não existem fisicamente.",
                    "Reduzir a filosofia à poesia."
                ),
                correctIndex = 0,
                relatedModuleNumber = 7
            ),
            ExamQuestion(
                id = "c2_ex_r6",
                block = ExamBlockType.READING,
                promptPt = "Identifique o recurso retórico e efeito no trecho abaixo:",
                contextEn = "\"We do not negotiate out of fear, nor do we fear to negotiate—yet neither shall we mistake capitulation for compromise.\"",
                options = listOf(
                    "Quiasmo ('negotiate out of fear / fear to negotiate') e antítese marcando firmeza diplomática.",
                    "Pleonasmo acidental enfraquecendo a frase.",
                    "Metáfora esportiva informal.",
                    "Gíria regional britânica."
                ),
                correctIndex = 0,
                relatedModuleNumber = 1
            ),

            // Bloco 3: Listening Extremo C2 (6)
            ExamQuestion(
                id = "c2_ex_l1",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça a intervenção diplomática e identifique a estratégia do orador:",
                audioText = "Rather than painting ourselves into a corner over rigid timelines, we might leave that clause deliberately constructive, affording both delegations a face-saving exit while locking in core verification milestones.",
                options = listOf(
                    "Propõe manter ambiguidade construtiva nos prazos para dar saída honrosa sem perder metas centrais.",
                    "Exige ultimato inflexível de 24 horas sem verificação.",
                    "Abandona totalmente as metas de verificação.",
                    "Encerra as negociações por impasse irreconciliável."
                ),
                correctIndex = 0,
                relatedModuleNumber = 5
            ),
            ExamQuestion(
                id = "c2_ex_l2",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça o comentário macroeconômico:",
                audioText = "What markets mistook for an imminent soft landing may instead turn out to be a classic lag effect: tight monetary policy often takes eighteen months to percolate through corporate refinancing cycles.",
                options = listOf(
                    "O aparente pouso suave pode ser apenas atraso de 18 meses do aperto monetário nos ciclos de dívida.",
                    "Os juros já caíram a zero e estimularam crédito imediato.",
                    "A política monetária nunca afeta empresas.",
                    "O mercado já precificou o próximo ciclo inteiro."
                ),
                correctIndex = 0,
                relatedModuleNumber = 10
            ),
            ExamQuestion(
                id = "c2_ex_l3",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça a fala de divulgação científica:",
                audioText = "The breakthrough wasn't so much inventing a novel molecule as repurposing an overlooked enzyme—an approach whose elegance lies precisely in its minimal off-target footprint.",
                options = listOf(
                    "O avanço veio de reaproveitar uma enzima subestimada com baixíssimo efeito colateral fora do alvo.",
                    "Criaram uma molécula sintética altamente tóxica do zero.",
                    "O método falhou por efeitos adversos severos.",
                    "Nenhuma enzima esteve envolvida."
                ),
                correctIndex = 0,
                relatedModuleNumber = 11
            ),
            ExamQuestion(
                id = "c2_ex_l4",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça a entrevista jornalística (Hardball Q&A):",
                audioText = "Notice how the spokesperson pivoted cleanly away from the audit discrepancy without technically uttering a falsehood—a textbook non-denial denial.",
                options = listOf(
                    "O porta-voz desviou da discrepância sem mentir literalmente nem negar o fato.",
                    "O porta-voz confessou imediatamente todos os erros.",
                    "O jornalista elogiou a transparência absoluta da resposta.",
                    "A auditoria não encontrou nenhuma discrepância."
                ),
                correctIndex = 0,
                relatedModuleNumber = 13
            ),
            ExamQuestion(
                id = "c2_ex_l5",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça a observação sobre tradução e cultura:",
                audioText = "A truly idiomatic translation doesn't ferry words across a border like sealed crates; it asks what a sharp native writer would have penned had the thought originated in English.",
                options = listOf(
                    "Traduzir com maestria exige recriar como um nativo expressaria aquela ideia, não transpor palavras ao pé da letra.",
                    "Traduzir literalmente palavra por palavra é sempre superior.",
                    "Expressões culturais não devem ser adaptadas.",
                    "Dicionários bilíngues resolvem qualquer nuance estilística."
                ),
                correctIndex = 0,
                relatedModuleNumber = 14
            ),
            ExamQuestion(
                id = "c2_ex_l6",
                block = ExamBlockType.LISTENING,
                promptPt = "Ouça a crítica irônica em conversa culta:",
                audioText = "I must say, turning a routine two-line status update into a forty-slide deck with animated transitions was nothing short of a masterclass in performative busyness.",
                options = listOf(
                    "Ironizou a apresentação de 40 slides como desperdício teatral de tempo para um aviso de duas linhas.",
                    "Elogiou genuinamente o capricho dos 40 slides.",
                    "Sugeriu aumentar para 80 slides na próxima semana.",
                    "Reclamou que o relatório estava curto demais."
                ),
                correctIndex = 0,
                relatedModuleNumber = 12
            ),

            // Bloco 4: Writing C2 (5)
            ExamQuestion(
                id = "c2_ex_w1",
                block = ExamBlockType.WRITING,
                promptPt = "Redija um parágrafo retórico C2 (100+ palavras) sobre liderança ou progresso tecnológico aplicando pelo menos 1 figura de estilo (quiasmo ou antítese), 1 concessão invertida ('Daunting though...') e vocabulário C2 preciso.",
                rubricPt = "Nível C2: Domínio estilístico, ritmo sintático variado, precisão lexical e zero calques ou erros gramaticais.",
                relatedModuleNumber = 1
            ),
            ExamQuestion(
                id = "c2_ex_w2",
                block = ExamBlockType.WRITING,
                promptPt = "Escreva uma nota diplomática C2 (90+ palavras) mediando uma disputa contratual complexa usando ambiguidade construtiva ou linguagem condicional jurídica ('subject to the proviso that', 'were it not for').",
                rubricPt = "Nível C2: Registro jurídico-diplomático impecável, clareza de condições e tom estratégico refinado.",
                relatedModuleNumber = 5
            ),
            ExamQuestion(
                id = "c2_ex_w3",
                block = ExamBlockType.WRITING,
                promptPt = "Explique um conceito científico, econômico ou filosófico complexo para um público culto leigo (100+ palavras), usando uma analogia marcante e distinção lexical rigorosa.",
                rubricPt = "Nível C2: Clareza didática aliada a rigor conceitual, coesão orgânica e prosa elegante.",
                relatedModuleNumber = 11
            ),
            ExamQuestion(
                id = "c2_ex_w4",
                block = ExamBlockType.WRITING,
                promptPt = "Escreva uma breve coluna crítica ou sátira sutil (90+ palavras) sobre um hábito moderno (ex: reuniões excessivas, obsessão por métricas), demonstrando ironia refinada ou understatement.",
                rubricPt = "Nível C2: Controle autoral do tom, humor inteligente sem exageros vulgares e léxico expressivo.",
                relatedModuleNumber = 12
            ),
            ExamQuestion(
                id = "c2_ex_w5",
                block = ExamBlockType.WRITING,
                promptPt = "Adapte para inglês idiomático de nível nativo (sem tradução literal) a ideia: 'Depois de dar tanta volta, o diretor acabou jogando a batata quente para a nossa equipe, mas não vamos engolir essa calados.'",
                rubricPt = "Nível C2: Transposição idiomática autêntica (ex: beat around the bush, palm off / pass the buck, take this lying down) com fluidez natural.",
                relatedModuleNumber = 14
            )
        )
    }
}

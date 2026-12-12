<div align="center">

<img width="500" height="150" alt="logo" src="https://github.com/user-attachments/assets/a76ee453-3ece-45df-9da0-f7fa747ea95b" />

  <h3>Gestão financeira para pequenos empreendedores</h3>

  <p>Organize suas finanças. Acompanhe seus resultados. Faça seu negócio crescer.</p>

  <img src="https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white"/>
  <img src="https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white"/>
  <img src="https://img.shields.io/badge/Jetpack_Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white"/>
  <img src="https://img.shields.io/badge/Status-Em_desenvolvimento-009F9B?style=for-the-badge"/>

</div>

---

## 📑 Índice

- [Sobre o projeto](#sobre-o-projeto)
- [Motivação](#motivação)
- [Objetivos](#objetivos)
- [Público-alvo](#público-alvo)
- [Funcionalidades](#funcionalidades)
- [Regras de negócio](#regras-de-negócio)
- [Identidade visual](#identidade-visual)
- [Design System](#design-system)
- [Catálogo de componentes](#catálogo-de-componentes)
- [Galeria de telas](#galeria-de-telas)
- [Stack tecnológica](#stack-tecnológica)
- [Arquitetura](#arquitetura)
- [Estrutura do projeto](#estrutura-do-projeto)
- [Boas práticas de desenvolvimento](#boas-práticas-de-desenvolvimento)
- [Versionamento](#versionamento)
- [Segurança](#segurança)
- [Estratégia de testes](#estratégia-de-testes)
- [Monitoramento e observabilidade](#monitoramento-e-observabilidade)
- [CI/CD](#cicd)
- [Como executar o projeto](#como-executar-o-projeto)
- [Roadmap](#roadmap)
- [Autoria](#autoria)

---

## Sobre o projeto

O **ContaComigo** é um aplicativo Android nativo desenvolvido para auxiliar pequenos empreendedores, microempreendedores individuais (MEIs) e profissionais autônomos na gestão financeira de seus negócios.
A aplicação tem como proposta centralizar informações financeiras, permitindo o acompanhamento de receitas, despesas, vendas, fluxo de caixa e indicadores financeiros.
Por meio de uma interface moderna, intuitiva e acessível, o ContaComigo busca simplificar a rotina financeira do empreendedor e contribuir para uma tomada de decisão mais consciente. O projeto encontra-se em desenvolvimento incremental. As funcionalidades e decisões técnicas serão documentadas conforme sua evolução.

---

## Motivação

Administrar um pequeno negócio envolve diversos desafios. Entre eles, destaca-se a necessidade de manter o controle das movimentações financeiras.
Muitos empreendedores ainda utilizam anotações manuais, planilhas ou diferentes ferramentas para registrar suas receitas e despesas, dificultando a compreensão da situação financeira do negócio.
O ContaComigo nasce com a proposta de reunir essas informações em uma única aplicação, proporcionando praticidade, organização e autonomia.
Além de solucionar uma necessidade real, o projeto tem como objetivo explorar práticas modernas de engenharia de software e desenvolvimento Android nativo.

---

## Objetivos

### Objetivo geral

Desenvolver uma aplicação mobile que facilite a gestão financeira de pequenos negócios, oferecendo uma experiência de usuário simples, segura e eficiente.

### Objetivos específicos

- Centralizar informações financeiras.
- Facilitar o registro de receitas e despesas.
- Permitir o acompanhamento das vendas.
- Auxiliar no controle do fluxo de caixa.
- Simular taxas de diferentes meios de pagamento.
- Apresentar indicadores e relatórios financeiros.
- Possibilitar a utilização de funcionalidades sem conexão com a internet.
- Garantir a segurança e a privacidade das informações.
- Proporcionar uma experiência de usuário acessível e intuitiva.
- Aplicar boas práticas de arquitetura, desenvolvimento e testes de software.

---

## Público-alvo

O ContaComigo é destinado principalmente a:

- Microempreendedores individuais (MEIs).
- Pequenos comerciantes.
- Profissionais autônomos.
- Prestadores de serviços.
- Trabalhadores informais.
- Empreendedores que desejam organizar as finanças de seus negócios.

---

## Funcionalidades

As funcionalidades serão disponibilizadas de forma incremental.

| Funcionalidade | Descrição | Status |
|---|---|---|
| Onboarding | Apresentação dos benefícios da aplicação | Planejado |
| Autenticação | Cadastro e acesso à conta | Planejado |
| Recuperação de senha | Recuperação segura do acesso | Planejado |
| Autenticação biométrica | Acesso utilizando biometria | Planejado |
| Dashboard | Visão geral da situação financeira | Planejado |
| Receitas | Cadastro e acompanhamento de entradas | Planejado |
| Despesas | Cadastro e acompanhamento de saídas | Planejado |
| Vendas | Registro das vendas realizadas | Planejado |
| Categorias | Organização das movimentações | Planejado |
| Fluxo de caixa | Acompanhamento de entradas e saídas | Planejado |
| Simulador de taxas | Simulação de taxas de pagamento | Planejado |
| Relatórios | Visualização dos resultados financeiros | Planejado |
| Filtros | Consulta por período e categoria | Planejado |
| Modo offline | Utilização sem conexão com a internet | Planejado |
| Sincronização | Sincronização de dados com o servidor | Planejado |
| Perfil | Gerenciamento dos dados do usuário | Planejado |
| Tema claro e escuro | Personalização da experiência visual | Planejado |

---

## Regras de negócio

As regras de negócio representam as condições necessárias para garantir a consistência das operações realizadas na aplicação.

### Regras iniciais propostas

| Identificador | Regra |
|---|---|
| RN001 | Toda movimentação financeira deverá possuir um valor positivo. |
| RN002 | Uma movimentação deverá ser classificada como receita ou despesa. |
| RN003 | Toda movimentação deverá possuir uma data de referência. |
| RN004 | O saldo de um período será calculado pela diferença entre receitas e despesas registradas nesse período. |
| RN005 | Valores monetários deverão ser armazenados em centavos, evitando imprecisões de ponto flutuante. |
| RN006 | O usuário deverá confirmar operações de exclusão. |
| RN007 | Operações em andamento deverão impedir submissões duplicadas. |
| RN008 | A sincronização não deverá gerar registros financeiros duplicados. |
| RN009 | O usuário deverá acessar apenas suas próprias informações financeiras. |
| RN010 | As taxas apresentadas pelo simulador terão caráter informativo. |

Novas regras serão adicionadas conforme o levantamento e a implementação dos requisitos.

---

## Identidade visual

A identidade visual do ContaComigo foi concebida para transmitir confiança, parceria, organização e simplicidade.

### Logomarca

<div align="center">

  <img width="400" height="160" alt="logo" src="https://github.com/user-attachments/assets/a76ee453-3ece-45df-9da0-f7fa747ea95b" />

</div>

A logomarca representa a parceria entre a tecnologia e o empreendedor, reforçando o compromisso da aplicação com a organização financeira.

### Conceitos visuais

- Confiança.
- Parceria.
- Simplicidade.
- Modernidade.
- Acessibilidade.
- Organização.

### Diretrizes

- Preservação da logomarca original.
- Utilização de uma paleta de cores padronizada.
- Ilustrações leves e otimizadas em formato WebP.
- Fundos transparentes quando apropriado.
- Consistência visual entre as telas.
- Suporte aos temas claro e escuro.
- Respeito às diretrizes de acessibilidade.

---

## Design System

O Design System será responsável por estabelecer padrões visuais e comportamentais para toda a aplicação.
Sua utilização permitirá manter a consistência da interface, facilitar a manutenção do código e melhorar a experiência do usuário.

### Elementos do Design System

| Elemento | Finalidade |
|---|---|
| Cores | Identidade visual e significado semântico |
| Tipografia | Hierarquia e legibilidade das informações |
| Espaçamentos | Organização e consistência dos layouts |
| Formas | Padronização dos contornos e arredondamentos |
| Elevação | Hierarquia visual das superfícies |
| Iconografia | Comunicação visual das ações |
| Ilustrações | Comunicação visual e contextualização |
| Componentes | Reutilização de elementos da interface |
| Acessibilidade | Inclusão e facilidade de utilização |
| Temas | Suporte aos modos claro e escuro |

A documentação visual será disponibilizada conforme a implementação do Design System.

---

## Catálogo de componentes

Os componentes visuais serão desenvolvidos de maneira independente, reutilizável e desacoplada das regras de negócio.

Cada componente possuirá, quando aplicável:

- Descrição.
- Finalidade.
- Representação visual.
- Propriedades.
- Estados disponíveis.
- Exemplos de utilização.
- Preview no tema claro.
- Preview no tema escuro.
- Requisitos de acessibilidade.
- Testes de comportamento.

### Componentes planejados

| Categoria | Componente | Status |
|---|---|---|
| Botões | PrimaryButton | Planejado |
| Botões | SecondaryButton | Planejado |
| Botões | TextButton | Planejado |
| Botões | IconButton | Planejado |
| Campos | StandardTextField | Planejado |
| Campos | PasswordTextField | Planejado |
| Campos | CurrencyTextField | Planejado |
| Campos | SearchTextField | Planejado |
| Cards | StandardCard | Planejado |
| Cards | BalanceCard | Planejado |
| Cards | TransactionCard | Planejado |
| Cards | SummaryCard | Planejado |
| Seleção | Checkbox | Planejado |
| Seleção | RadioButton | Planejado |
| Seleção | Switch | Planejado |
| Navegação | TopBar | Planejado |
| Navegação | BottomNavigationBar | Planejado |
| Feedback | LoadingIndicator | Planejado |
| Feedback | EmptyState | Planejado |
| Feedback | ErrorState | Planejado |
| Feedback | SuccessState | Planejado |
| Diálogos | ConfirmationDialog | Planejado |
| Onboarding | OnboardingPage | Planejado |
| Onboarding | PageIndicator | Planejado |
| Financeiro | FinancialChart | Planejado |
| Financeiro | TransactionItem | Planejado |

O catálogo será atualizado com imagens reais dos componentes implementados e links para seus respectivos códigos-fonte.

---

## Galeria de telas

As telas serão apresentadas nesta seção conforme forem desenvolvidas.

| Tela | Tema claro | Tema escuro |
|---|---|---|
| Splash Screen | Em breve | Em breve |
| Onboarding | Em breve | Em breve |
| Login | Em breve | Em breve |
| Cadastro | Em breve | Em breve |
| Dashboard | Em breve | Em breve |
| Receitas | Em breve | Em breve |
| Despesas | Em breve | Em breve |
| Fluxo de caixa | Em breve | Em breve |
| Relatórios | Em breve | Em breve |
| Perfil | Em breve | Em breve |

---

## Stack tecnológica

### Desenvolvimento Android

| Tecnologia | Finalidade | Status |
|---|---|---|
| Kotlin | Linguagem de programação | Configurado |
| Jetpack Compose | Desenvolvimento da interface | Configurado |
| Material 3 | Componentes e temas | Configurado |
| AndroidX | Bibliotecas Android | Configurado |
| Navigation Compose | Navegação entre telas | Planejado |
| ViewModel | Gerenciamento do estado da interface | Planejado |
| Coroutines | Programação assíncrona | Planejado |
| StateFlow | Gerenciamento reativo de estados | Planejado |
| Flow | Fluxos assíncronos de dados | Planejado |
| Koin | Injeção de dependências | Planejado |
| Retrofit | Comunicação com APIs REST | Planejado |
| OkHttp | Comunicação HTTP | Planejado |
| Room | Persistência local | Planejado |
| DataStore | Armazenamento de preferências | Planejado |
| WorkManager | Processamento em segundo plano | Planejado |
| Gradle | Gerenciamento de builds | Configurado |
| Version Catalog | Gerenciamento de dependências | Configurado |

### Qualidade e testes

| Tecnologia | Finalidade |
|---|---|
| JUnit | Testes unitários |
| MockK | Simulação de dependências |
| Turbine | Testes de Flow |
| Compose UI Test | Testes de interfaces Compose |
| Espresso | Testes instrumentados Android |
| Android Lint | Análise estática |
| JaCoCo | Cobertura de testes |

### Monitoramento

| Tecnologia | Finalidade |
|---|---|
| Firebase Crashlytics | Monitoramento de falhas |
| Firebase Analytics | Análise de eventos |
| Datadog | Observabilidade e desempenho |

### Integração e entrega contínua

| Tecnologia | Finalidade |
|---|---|
| Git | Controle de versão |
| GitHub | Hospedagem e colaboração |
| GitHub Actions | Automação de pipelines |
| Jenkins | Automação de integração contínua |

As tecnologias ainda não configuradas representam a stack planejada e poderão ser revisadas durante o desenvolvimento.

---

## Arquitetura

O ContaComigo adotará os princípios da Clean Architecture associados ao padrão MVVM (Model-View-ViewModel) e ao fluxo unidirecional de dados (UDF).

A arquitetura terá como objetivos:

- Separação de responsabilidades.
- Baixo acoplamento.
- Alta coesão.
- Facilidade de manutenção.
- Escalabilidade.
- Reutilização de código.
- Testabilidade.

### Visão arquitetural proposta

```mermaid
flowchart TD
    UI[Presentation - Compose] --> VM[ViewModel]
    VM --> UC[Use Cases]
    UC --> RI[Repository Interface]
    RP[Repository Implementation] -. implements .-> RI
    RP --> LOCAL[Local Data Source]
    RP --> REMOTE[Remote Data Source]
    LOCAL --> ROOM[Room Database]
    REMOTE --> API[REST API]
```

### Presentation Layer

Responsável pela interface, interação com o usuário e gerenciamento dos estados de apresentação.

Principais elementos:

- Screens.
- Components.
- ViewModels.
- UI States.
- UI Events.
- Navigation.

### Domain Layer

Responsável pelas regras de negócio da aplicação.

Principais elementos:

- Domain Models.
- Use Cases.
- Repository Interfaces.
- Business Rules.

### Data Layer

Responsável pelo acesso, armazenamento e transformação dos dados.

Principais elementos:

- Repository Implementations.
- Local Data Sources.
- Remote Data Sources.
- DTOs.
- Entities.
- Mappers.

### Fluxo unidirecional de dados

```mermaid
flowchart LR
    USER[User] --> EVENT[UI Event]
    EVENT --> VM[ViewModel]
    VM --> STATE[UI State]
    STATE --> UI[Compose UI]
    UI --> USER
```

A interface envia eventos ao ViewModel, que processa as ações e disponibiliza um novo estado para a interface.

---

## Estrutura do projeto

A estrutura será organizada de acordo com as responsabilidades de cada camada.

Estrutura inicial proposta:

```text
br.com.denisecastro.contacomigo
├── core
│   ├── designsystem
│   ├── navigation
│   └── common
├── data
│   ├── local
│   ├── remote
│   ├── repository
│   └── mapper
├── domain
│   ├── model
│   ├── repository
│   └── usecase
├── presentation
│   ├── onboarding
│   ├── authentication
│   ├── dashboard
│   ├── transactions
│   └── profile
└── di
```

A organização será evoluída conforme as necessidades reais do projeto, evitando complexidade prematura.

---

## Boas práticas de desenvolvimento

### SOLID

| Princípio | Aplicação |
|---|---|
| Single Responsibility | Cada classe deverá possuir uma responsabilidade bem definida. |
| Open/Closed | Permitir extensões sem alterações desnecessárias no código existente. |
| Liskov Substitution | Implementações deverão respeitar os contratos estabelecidos. |
| Interface Segregation | Utilizar interfaces específicas e coesas. |
| Dependency Inversion | Depender de abstrações em vez de implementações concretas. |

### KISS

Manter as soluções simples, compreensíveis e adequadas às necessidades do projeto.

### DRY

Evitar duplicações de conhecimento e código, promovendo a reutilização de componentes e comportamentos.

### Clean Code

- Nomes claros e significativos.
- Funções com responsabilidades bem definidas.
- Organização consistente.
- Tratamento adequado de erros.
- Código legível e testável.

### Design Patterns

Padrões previstos para utilização conforme a necessidade:

- Repository Pattern.
- Observer Pattern.
- Strategy Pattern.
- Factory Pattern.
- Dependency Injection.
- Adapter Pattern.

---

## Versionamento

O projeto utiliza Git e GitHub para controle de versão.

### Estratégia de branches

| Branch | Finalidade |
|---|---|
| main | Branch principal e estável |
| feature/* | Desenvolvimento de funcionalidades |
| fix/* | Correção de problemas |
| refactor/* | Refatorações |
| docs/* | Alterações específicas de documentação, quando necessário |

### Conventional Commits

| Prefixo | Finalidade |
|---|---|
| feat | Nova funcionalidade |
| fix | Correção de problema |
| refactor | Refatoração |
| test | Alteração de testes |
| docs | Documentação |
| chore | Configuração e manutenção |
| ci | Integração contínua |
| perf | Melhoria de desempenho |
| build | Configuração de build |

Exemplo:

```bash
git commit -m "feat: implement onboarding screens"
```

### Pull Requests e Code Review

As alterações relevantes serão revisadas antes da integração à branch principal, considerando:

- Clareza do código.
- Atendimento aos requisitos.
- Boas práticas de desenvolvimento.
- Cobertura de testes.
- Segurança.
- Desempenho.
- Impacto na experiência do usuário.

---

## Segurança

A segurança será considerada durante todas as etapas do desenvolvimento.

### Estratégias planejadas

- Comunicação utilizando HTTPS.
- Proteção de informações sensíveis.
- Android Keystore.
- Autenticação biométrica.
- Autenticação em dois fatores.
- Gerenciamento seguro de sessões.
- Validação de dados.
- Prevenção de operações duplicadas.
- Controle de acesso às informações.
- Proteção de credenciais.
- Ofuscação de código utilizando R8.
- Prevenção de exposição de informações sensíveis em logs.

O ContaComigo não realizará transações bancárias reais. As funcionalidades relacionadas a pagamentos terão finalidade de registro, controle ou simulação.

---

## Estratégia de testes

Os testes serão desenvolvidos durante a implementação das funcionalidades.

### Pirâmide de testes

```mermaid
flowchart BT
    UNIT[Unit Tests] --> INTEGRATION[Integration Tests]
    INTEGRATION --> UI[UI Tests]
```

### Testes unitários

Responsáveis por validar comportamentos isolados, como:

- Regras de negócio.
- Cálculos financeiros.
- Use Cases.
- ViewModels.
- Validações.
- Transformações de dados.

### Testes de integração

Responsáveis por validar a comunicação entre diferentes componentes da aplicação.

### Testes de interface

Responsáveis por validar o comportamento da aplicação sob a perspectiva do usuário.

### TDD — Test Driven Development

O desenvolvimento orientado a testes será aplicado utilizando o ciclo Red, Green e Refactor.

```mermaid
flowchart LR
    RED[Red] --> GREEN[Green]
    GREEN --> REFACTOR[Refactor]
    REFACTOR --> RED
```

### BDD — Behavior Driven Development

As funcionalidades poderão ser descritas por meio de cenários de comportamento.

Exemplo:

```gherkin
Feature: Register income

  Scenario: Register a valid income
    Given the user is authenticated
    When the user registers a valid income
    Then the income should be saved
    And the financial balance should be updated
```

---

## Monitoramento e observabilidade

A estratégia de monitoramento terá como objetivo identificar falhas, acompanhar o desempenho e compreender o comportamento da aplicação.

### Indicadores planejados

- Taxa de falhas.
- Erros de comunicação com APIs.
- Tempo de resposta das requisições.
- Tempo de inicialização.
- ANRs.
- Falhas de sincronização.
- Eventos de navegação.
- Eventos de utilização das funcionalidades.

Nenhuma informação financeira sensível deverá ser enviada às ferramentas de monitoramento.

---

## CI/CD

A integração e a entrega contínua serão utilizadas para automatizar processos e garantir a qualidade das entregas.

### Pipeline planejado

```mermaid
flowchart LR
    CODE[Commit] --> PR[Pull Request]
    PR --> BUILD[Build]
    BUILD --> LINT[Lint]
    LINT --> TEST[Tests]
    TEST --> REVIEW[Code Review]
    REVIEW --> MERGE[Merge]
    MERGE --> RELEASE[Release Build]
```

### Etapas previstas

- Compilação automatizada.
- Análise estática de código.
- Execução de testes unitários.
- Execução de testes instrumentados em ambiente apropriado.
- Geração de relatórios.
- Geração de APK e Android App Bundle.
- Distribuição de versões de teste.
- Preparação para publicação na Google Play Store.

---

## Como executar o projeto

### Pré-requisitos

- Android Studio.
- Git.
- Android SDK compatível com o projeto.
- Emulador Android ou dispositivo físico.
- JDK compatível com a versão do Gradle e do Android Gradle Plugin.

### Clonar o repositório

```bash
git clone https://github.com/DeniseLeandroDeCastro/ContaComigo.git
```

### Executar a aplicação

1. Abra o Android Studio.
2. Selecione a opção Open.
3. Selecione o diretório ContaComigo.
4. Aguarde a sincronização do Gradle.
5. Selecione um emulador ou dispositivo físico.
6. Execute a aplicação.

---

## Roadmap

### Fase 1 — Fundação

- [x] Definição do produto.
- [x] Definição do nome.
- [x] Criação da logomarca.
- [x] Criação do projeto Android.
- [x] Configuração do Git.
- [x] Criação do repositório GitHub.
- [ ] Documentação inicial.
- [ ] Configuração da arquitetura.
- [ ] Configuração das dependências.

### Fase 2 — Design System

- [ ] Paleta de cores.
- [ ] Tipografia.
- [ ] Espaçamentos.
- [ ] Tema claro.
- [ ] Tema escuro.
- [ ] Componentes reutilizáveis.
- [ ] Catálogo de componentes.
- [ ] Documentação visual.

### Fase 3 — Experiência inicial

- [ ] Splash Screen.
- [ ] Onboarding.
- [ ] Login.
- [ ] Cadastro.
- [ ] Recuperação de senha.
- [ ] Autenticação biométrica.

### Fase 4 — Gestão financeira

- [ ] Dashboard.
- [ ] Cadastro de receitas.
- [ ] Cadastro de despesas.
- [ ] Cadastro de vendas.
- [ ] Categorias.
- [ ] Histórico de movimentações.
- [ ] Fluxo de caixa.
- [ ] Simulador de taxas.
- [ ] Relatórios financeiros.

### Fase 5 — Persistência e sincronização

- [ ] Banco de dados local.
- [ ] Comunicação com API.
- [ ] Funcionamento offline.
- [ ] Sincronização de dados.

### Fase 6 — Qualidade e entrega

- [ ] Monitoramento de falhas.
- [ ] Monitoramento de desempenho.
- [ ] Analytics.
- [ ] Pipeline de CI/CD.
- [ ] Distribuição de versões de teste.
- [ ] Preparação para publicação.

Os testes, a documentação, a segurança e a revisão de código serão trabalhados continuamente em todas as fases.

---

## Autoria

**Denise Castro**

Android Developer | Software Engineer
Desenvolvedora de aplicações Android nativas utilizando Kotlin, Java e Jetpack Compose, com foco em arquitetura, qualidade de código, experiência do usuário e boas práticas de engenharia de software.

[![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/DeniseLeandroDeCastro)

---

<div align="center">

  <strong>ContaComigo</strong>

  Parceiro da sua gestão financeira.
  Desenvolvido por Denise Castro.

</div>

# Pipeline de Segurança em Java com Chain of Responsibility

Projeto desenvolvido para o desafio **Design Patterns com Java: Dos Clássicos (GoF) ao Spring Framework** do Bootcamp Itaú - Java com Inteligência Artificial (DIO).

Simulação em Java puro de um pipeline de segurança que valida requisições HTTP usando o padrão comportamental **Chain of Responsibility (GoF)**.

<img width="1920" alt="slide 1" src="https://github.com/user-attachments/assets/2a537314-0161-4371-94b7-749db94c69eb" />

## Sobre o projeto

Uma requisição passa por uma **cadeia sequencial de filtros independentes**. Cada filtro decide, sozinho, se a requisição pode seguir ou deve ser bloqueada. Isso desacopla a validação de cada regra (IP, token, injeção) e permite adicionar novos filtros sem alterar os existentes — é exatamente o que o Chain of Responsibility propõe.

Filtros:

- **FiltroIP** — verifica se o IP de origem está na lista de bloqueio.
- **FiltroToken** — valida a presença do token de autenticação.
- **FiltroInjection** — analisa o payload em busca de tentativas de SQL/Prompt Injection.

## O problema que o padrão resolve

Em vez de um método gigante com `if` encadeados para cada regra, cada validação vira um objeto próprio. Eles são encadeados: a requisição passa de um filtro ao próximo, e a cadeia pode parar quando uma validação falha.

Benefícios:

- **Acoplamento menor**: cada regra é independente.
- **Fácil de estender**: adicionar um novo filtro não exige reescrever os outros.
- **Legibilidade**: o fluxo de validação fica explícito na ordem da cadeia.

## Estrutura das classes

| Arquivo | Papel |
| --- | --- |
| `Requisicao.java` | Representa os dados da requisição (IP, token e payload). |
| `FiltroSeguranca.java` | Classe abstrata que define o encadeamento dos filtros. |
| `FiltroIP.java` | Filtro concreto: verifica IP na lista de bloqueio. |
| `FiltroToken.java` | Filtro concreto: valida o token de autenticação. |
| `FiltroInjection.java` | Filtro concreto: analisa o payload (SQL/Prompt Injection). |
| `Main.java` | Classe principal com cenários de teste (requisição aprovada, IP bloqueado e tentativa de injection). |

## Como o encadeamento funciona

1. A `Main` monta a `Requisicao` (IP, token, payload).
2. Os filtros concretos são encadeados a partir da classe abstrata `FiltroSeguranca`.
3. A requisição percorre a cadeia na ordem configurada.
4. Cada filtro avalia sua regra; se bloquear, interrompe; se passar, segue para o próximo.
5. O `Main` demonstra cenários: requisição aprovada, IP bloqueado e tentativa de injection.

## Apresentação (slides)

As imagens abaixo são os slides da apresentação do projeto.

<img width="1920" alt="slide 2" src="https://github.com/user-attachments/assets/e02a2bad-145a-46aa-bb91-b9dbacceafcb" />

<img width="1920" alt="slide 3" src="https://github.com/user-attachments/assets/c59f6a75-c57f-4696-ae7e-8fc6d8d350c7" />

<img width="1920" alt="slide 4" src="https://github.com/user-attachments/assets/a953acf7-f1e6-4f0f-8dda-5a0fe33f8e10" />

<img width="1920" alt="slide 5" src="https://github.com/user-attachments/assets/b6681322-cee9-4dc2-af5f-f3451e54c4f6" />

<img width="1920" alt="slide 6" src="https://github.com/user-attachments/assets/f1048f40-01a0-40b0-92c7-5dc99afba15d" />

<img width="1920" alt="slide 7" src="https://github.com/user-attachments/assets/373b120b-77ee-48d1-b5d4-b5ce548de075" />

<img width="1920" alt="slide 8" src="https://github.com/user-attachments/assets/a9153f9f-237b-4f02-ab9a-ee64c705b2c2" />

## Tecnologias

- Java (puro, sem framework no projeto)

## Próximos passos (opcional)

- Adicionar novos filtros (ex.: validação de método HTTP, limite de requisições).
- Externalizar a lista de IPs bloqueados (arquivo/config).
- Extrair o pipeline para uma camada de Spring, quando o projeto evoluir.


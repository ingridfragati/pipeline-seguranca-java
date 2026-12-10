<img width="1920" height="1080" alt="1" src="https://github.com/user-attachments/assets/2a537314-0161-4371-94b7-749db94c69eb" />
<img width="1920" height="1080" alt="3" src="https://github.com/user-attachments/assets/e02a2bad-145a-46aa-bb91-b9dbacceafcb" />
<img width="1920" height="1080" alt="4" src="https://github.com/user-attachments/assets/c59f6a75-c57f-4696-ae7e-8fc6d8d350c7" />
<img width="1920" height="1080" alt="5" src="https://github.com/user-attachments/assets/a953acf7-f1e6-4f0f-8dda-5a0fe33f8e10" />
<img width="1920" height="1080" alt="6" src="https://github.com/user-attachments/assets/b6681322-cee9-4dc2-af5f-f3451e54c4f6" />
<img width="1920" height="1080" alt="7" src="https://github.com/user-attachments/assets/f1048f40-01a0-40b0-92c7-5dc99afba15d" />
<img width="1920" height="1080" alt="8" src="https://github.com/user-attachments/assets/373b120b-77ee-48d1-b5d4-b5ce548de075" />
<img width="1920" height="1080" alt="9" src="https://github.com/user-attachments/assets/a9153f9f-237b-4f02-ab9a-ee64c705b2c2" />

Pipeline de Segurança em Java com Chain of Responsibility

Projeto desenvolvido para o desafio Design Patterns com Java: Dos Clássicos (GoF) ao Spring Framework do Bootcamp Itaú - Java com Inteligência Artificial (DIO).

Sobre o Projeto

Simulação em Java Puro de um pipeline de segurança para validação de requisições HTTP, utilizando o padrão comportamental Chain of Responsibility (GoF).

A requisição passa por uma cadeia sequencial de filtros independentes:

FiltroIP: Verifica se o IP de origem está na lista de bloqueio.
FiltroToken: Valida a presença do token de autenticação.
FiltroInjection: Analisa o payload em busca de tentativas de SQL/Prompt Injection.
Estrutura
Requisicao.java: Representa os dados da requisição (IP, token e payload).
FiltroSeguranca.java: Classe abstrata que define o encadeamento dos filtros.
FiltroIP.java, FiltroToken.java, FiltroInjection.java: Implementações concretas dos filtros.
Main.java: Classe principal com cenários de teste (requisição aprovada, IP bloqueado e tentativa de injection).

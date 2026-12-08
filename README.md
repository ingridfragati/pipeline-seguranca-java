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

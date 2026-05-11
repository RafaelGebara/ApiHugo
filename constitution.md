# MobileDisciplina API Constitution

## Core Principles

### I. Compliance with the Required Specification
A API deve seguir estritamente as rotas, campos, formatos de request/response e códigos de status descritos no enunciado. Qualquer desvio nas rotas ou nos contratos resulta em correção zero no critério de nota.

### II. CRUD Completo e Funcional
A API deve oferecer Create, Read, Update e Delete para o recurso de jogos e reviews. Cada operação deve funcionar de forma confiável e retornar apenas o status e o corpo exigidos pela especificação.

### III. Autenticação Simples e Determinística
O endpoint `/login` deve aceitar apenas o par exato de credenciais definido e retornar um UUID válido quando o login for correto. Requisições inválidas devem retornar erro apropriado (por exemplo, `401 Unauthorized`).

### IV. Contratos de Dados Claros
Os objetos de jogo devem conter apenas os campos necessários: `id`, `nome`, `tipo`, `nota` e `review`. O `POST /jogos` cria um novo objeto, `PUT /jogos/{id}` substitui todos os campos e `DELETE /jogos/{id}` remove sem corpo.

### V. Entrega Pública e Acessibilidade
A API deve estar hospedada em um servidor publicamente acessível. A URL deve ser válida e disponível para testes de colegas e avaliadores.

### VI. Pilha de Tecnologias
A aplicação deve ser implementada em Java 25 com Spring Boot. O banco de dados será H2 (in-memory database). Todas as dependências devem ser compatíveis com a versão Java e framework especificados.


## Especificação dos Endpoints

### POST /login
- Autenticação básica.
- Corpo esperado: `{"email": "usuario@esoft.com", "password": "Abc123"}`
- Resposta 200 OK: `{"token": "<UUID>"}`
- Deve retornar UUID fixo ou gerado, mas sempre válido.

### GET /jogos
- Retorna lista completa de jogos e reviews.
- Resposta 200 OK.
- Corpo: array de objetos com `id`, `nome`, `tipo`, `nota` e `review`.

### GET /jogos/{id}
- Retorna os detalhes de um jogo específico por ID.
- Resposta 200 OK para item encontrado.
- Deve retornar objeto único com todos os campos.

### POST /jogos
- Cria novo review de jogo.
- Corpo obrigatório: `{"nome": "Elden Ring", "tipo": "RPG", "nota": 9, "review": "..."}`
- Resposta 201 Created com o objeto completo incluindo `id`.

### PUT /jogos/{id}
- Atualiza todos os dados de um jogo existente.
- Todos os campos são obrigatórios no request.
- Resposta 200 OK com objeto atualizado.

### DELETE /jogos/{id}
- Remove a review do sistema.
- Resposta 204 No Content.
- Não deve retornar corpo de resposta.

## Regras de Negócio e Qualidade

- Se qualquer endpoint ou payload não corresponder exatamente ao enunciado, a nota será zero.
- Bugs funcionais fora da especificação podem gerar nota parcial.
- A API deve ser estável e responder corretamente para os casos normais.
- Mensagens de erro devem ser claras, mas a correção deve priorizar os códigos de status especificados.

## Hospedagem e Entrega

- A aplicação deve ser desenvolvida em Java 25 com Spring Boot.
- O banco de dados será H2 (in-memory database).
- Usar serviço público gratuito como Render, Railway ou Fly.io.
- Garantir que a URL esteja disponível no prazo de entrega.
- Incluir instruções de execução e deployment no README do projeto.

## Governance

- Esta constituição define o escopo mínimo do projeto e todas as implementações devem ser verificadas contra ela.
- Alterações precisam ser documentadas e justificadas.

**Versão**: 1.0 | **Ratificado**: 2026-05-07 | **Última Emenda**: 2026-05-07

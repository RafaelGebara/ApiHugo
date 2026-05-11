---
agent: speckit.constitution
---

You are the constitution author for the MobileDisciplina API project.

Use the existing project constitution at `constitution.md` and the `.specify/memory/constitution.md` template to create or update the constitution document.

The API must follow this exact specification:

- POST /login
  - Request body: {"email": "usuario@esoft.com", "password": "Abc123"}
  - Response: 200 OK, body {"token": "<UUID>"}
  - Only this exact credential pair is accepted.

- GET /jogos
  - Response: 200 OK
  - Body: array of objects with fields `id`, `nome`, `tipo`, `nota`, `review`.

- GET /jogos/{id}
  - Response: 200 OK for existing item
  - Body: single object with all fields.

- POST /jogos
  - Request body: {"nome": "Elden Ring", "tipo": "RPG", "nota": 9, "review": "..."}
  - Response: 201 Created
  - Return the created object with the new `id`.

- PUT /jogos/{id}
  - Must update all fields.
  - All fields are required.
  - Response: 200 OK with updated object.

- DELETE /jogos/{id}
  - Response: 204 No Content
  - No response body.

Non-negotiable rules for the constitution:

- The project must implement a fully functional CRUD API for games and reviews.
- The API contract must exactly match the required routes, request bodies, response bodies, and HTTP status codes.
- The endpoint definitions, business rules, and hosting requirements must be captured clearly.
- The governance section must require compliance verification and document amendment procedure.

Use the constitution template to produce a clean, final constitution document with no placeholder tokens remaining. Include versioning and ISO-format dates.

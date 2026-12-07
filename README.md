# TinBrains

TinBrains is a learning project for organizing and exploring academic and educational works, such as papers, books, and theses. The current repository is an early backend scaffold; there is no frontend yet.

## Main features

- Discover academic papers, theses, books and educational resources.
- Organize resources into personal collections.
- Manage reading lists and favorites.
- Support independent learning.
- Provide an accessible and responsive user experience.

## Current direction

The central model is `Work`: a scholarly or educational resource with metadata such as title, abstract, publication date, and language. It can be associated with authors, a publication, subjects, references, and files. DTOs and converters describe API representations, but the model is still plain Java and the collection and `Work` flows are not yet a working application feature.

## Implemented stack and status

- Java 21 and Spring Boot 4.2.0, with Spring MVC, validation, and Spring Data JPA dependencies.
- PostgreSQL is configured, but persistence is not implemented yet.
- CRUD interfaces, services, repositories, controllers, DTOs, and converters exist as scaffolding. The repositories currently use in-memory `HashMap`s; entities do not yet have JPA mappings, and the concrete CRUD controllers are not wired as Spring REST endpoints. Only the health controller is mapped.
- No Angular frontend, Tailwind setup, or implemented collection/user feature is present in the repository.

The backend configuration is duplicated across `application.yaml` and `application.properties`; consolidate it before relying on startup behavior.

## Next implementation areas

- Wire CRUD controllers, services, and converters as Spring beans and expose REST endpoints.
- Choose and implement a consistent ID generation strategy.
- Decide whether persistence remains in-memory for now or moves to the configured JPA/PostgreSQL stack, then align repositories and model mappings.
- Make converters handle nullable nested objects and collections safely.
- Consolidate `application.yaml` and `application.properties` and align the database configuration.

# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a **pure Servlet/JSP bulletin board application** built for educational purposes. The project demonstrates manual implementation of patterns that Spring Boot automates, helping learners understand what happens "under the hood."

**Key constraint:** No Spring Framework — only raw Servlet API, JDBC, and JSP/JSTL.

## Build & Run Commands

```bash
# Build the WAR file
mvn clean package

# Deploy to Tomcat (manual) - copy target/ROOT.war to $TOMCAT_HOME/webapps/
# Or use IDE deployment: Run on Server with Tomcat 8.5+

# View application
http://localhost:8080/board/list
```

**Note:** The WAR is built as `ROOT.war` (finalName in pom.xml), so the context path is `/`.

## Architecture

This project follows classic **MVC pattern** with manual implementations that contrast with Spring Boot:

| Layer | Pure Servlet Approach | Spring Boot Equivalent |
|-------|------------------------|------------------------|
| **Controller** | `@WebServlet` with if-else routing | `@GetMapping`/`@PostMapping` |
| **Service** | `new BoardDao()`, manual commit/rollback | `@Service`, `@Transactional` |
| **DAO** | Raw JDBC, manual ResultSet→DTO mapping | MyBatis/JPA auto-mapping |
| **View** | JSP + JSTL | Thymeleaf |
| **DI** | `new` keyword (tight coupling) | `@Autowired` constructor injection |
| **Encoding** | Custom `Filter` | `FilterRegistrationBean` / auto-config |

### Package Structure

```
kr.or.kapanet
├── controller/     # Servlet controllers (manual routing)
├── service/        # Business logic + transaction management
├── dao/            # Data access with raw JDBC
├── dto/            # Data Transfer Objects (manual getters/setters)
├── util/           # DbUtil (HikariCP singleton, manual config)
└── filter/         # Character encoding filter
```

## Key Educational Points

When modifying code, preserve the **educational contrast** — this code intentionally shows the "hard way" to help learners appreciate Spring Boot automation:

1. **Manual URL Routing** (`BoardController.service()`): Each new endpoint requires an if-else block
2. **Manual Transaction Management** (`BoardService`): try-catch-finally with explicit commit/rollback
3. **Manual JDBC** (`BoardDao`): PreparedStatement, ResultSet, and object mapping by hand
4. **Manual Dependency Creation**: `new BoardDao()` creates tight coupling (highlight this in comments, don't refactor to interfaces)
5. **Manual DTO Boilerplate**: All getters/setters written by hand (no Lombok)

## Database Setup

```sql
-- Schema location: src/main/resources/schema.sql
-- Run against MySQL 8.x

USE store;
source src/main/resources/schema.sql
```

Connection config: `src/main/resources/db.properties`

| Setting | Value |
|---------|-------|
| Database | `store` |
| URL | `jdbc:mysql://localhost:3306/store` |
| Pool | HikariCP (configured in `DbUtil`) |

## Adding New Features

When adding new endpoints to `BoardController`:

1. Add routing logic in `service()` method (if-else block)
2. Create handler method (e.g., `handleNewFeature()`)
3. Add corresponding JSP in `src/main/webapp/WEB-INF/views/board/`
4. If DB operation: add DAO method, then Service method with try-catch-finally transaction pattern

**URL Pattern:** All board routes are under `/board/*` due to `@WebServlet("/board/*")`

## Coding Conventions

- **Naming**: `handle*()` for controller private methods, DAO methods use `findAll`, `findById`, `insert`, `update`, `delete`
- **Transaction Pattern**: Always use try-catch-finally in Service layer for write operations
- **JSP**: Use JSTL (`<c:forEach>`, `<c:if>`) not scriptlets `<% %>`
- **Comments**: Educational comments explaining "why this is hard" are intentional — preserve them

## Common Tasks

| Task | Command |
|------|---------|
| Add new column | 1. Add field to `BoardDto`<br>2. Modify `schema.sql`<br>3. Update SQL in `BoardDao` |
| Add new endpoint | Add if-else branch in `BoardController.service()` |
| Change DB connection | Edit `src/main/resources/db.properties` |
| View compiled classes | `target/classes/kr/or/kapanet/` |
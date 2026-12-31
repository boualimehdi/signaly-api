# signaly-api

API REST en Java 25 / Spring Boot 4, architecture hexagonale, Maven multi-modules. `Account` sert de modèle pour toute nouvelle ressource.

## Commandes

- Compiler et tester : `./mvnw clean package`
- Lancer : `java -jar application/target/application-0.0.1-SNAPSHOT.jar` (PostgreSQL requis sur `localhost:5432`)

## Profils

- `local` (par défaut) : PostgreSQL local, `create-drop` sans Liquibase (données perdues à chaque arrêt), logs courts et colorés, DEBUG.
- `staging` : logs JSON (ECS), DEBUG.
- `prod` : logs JSON (ECS), INFO, Swagger désactivé.
- Activation : `SPRING_PROFILES_ACTIVE=prod`. `staging` et `prod` exigent `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` et `KEYCLOAK_ISSUER_URI` : aucun secret dans leurs fichiers.
- Configuration commune dans `application.yaml`, le reste dans `application-<profil>.yaml`.

## Base de données

- En `staging` et `prod`, schéma géré par Liquibase, appliqué au démarrage. Hibernate ne fait que le vérifier (`ddl-auto: validate`).
- En `local`, Hibernate crée le schéma depuis les entités : un changeset manquant n'y est pas détecté.
- Toute modification d'entité s'accompagne d'un changeset dans `persistence/src/main/resources/db/changelog/changes`, nommé `NNN-description.sql` (SQL PostgreSQL, avec `--rollback`).
- Ne jamais modifier un changeset déjà appliqué : en ajouter un nouveau.

## Actuator

- Seul `health` est exposé : `/actuator/health`, `/actuator/health/liveness`, `/actuator/health/readiness`. Détails visibles en `local` uniquement.

## Modules

| Module | Rôle | Dépend de |
|---|---|---|
| `core` | Modèles, services, interfaces `provider` (ports), exceptions métier | aucun module |
| `persistence` | Entités JPA, repositories, implémentation des providers | `core` |
| `rest-api` | Contrôleurs, DTO, gestion des erreurs HTTP | `core` |
| `application` | Classe principale, configuration (`config/`), `application.yaml` | `rest-api`, `persistence` |

- `core` ne dépend ni de Spring ni de JPA : utiliser `@Named` (`jakarta.inject`) pour les services.
- `rest-api` et `persistence` ne se connaissent pas.
- Les entités JPA ne sortent pas de `persistence`, les DTO ne sortent pas de `rest-api`.

## Chemin d'une requête

`AccountController` → `AccountAdapter` (rest-api) → `AccountService` / `AccountServiceImpl` → `AccountProvider` (core) → `AccountProviderAdapter` → `AccountRepository` (persistence)

- Le contrôleur ne fait que déléguer à l'adapter, qui convertit les DTO et appelle le service.

## Conventions

- Code et Javadoc en anglais, documentation OpenAPI en anglais.
- Injection par constructeur avec `@RequiredArgsConstructor` et des champs `private final`.
- DTO : `record`, nommés `XxxInput` (`dto/input`) et `XxxResponse` (`dto/response`).
- Modèles et entités : Lombok `@Data`, `@Builder`, `@NoArgsConstructor`, `@AllArgsConstructor`.
- Mappers : classes `@UtilityClass` écrites à la main, méthodes `toModel`, `toEntity`, `toResponse`.
- Routes : `/api/<ressources>` au pluriel. POST renvoie 201, DELETE renvoie 204.
- Versions des dépendances hors Spring Boot : propriété et `dependencyManagement` dans le `pom.xml` parent ; le module déclare la dépendance sans version.

## Erreurs

- Ressource absente : lever `ResourceNotFoundException` (renvoie 404).
- Toute nouvelle exception métier va dans `core/exception` et reçoit son `@ExceptionHandler` dans `GlobalExceptionHandler`.
- Toutes les réponses d'erreur utilisent le format `ErrorResponse`.

## Logs

- Toujours `@Slf4j`, messages en anglais, paramètres avec `{}` (pas de concaténation).
- Contrôleur : un `log.info` en première ligne de chaque endpoint.
- `core` : logs fonctionnels, INFO pour une action aboutie (création, modification, suppression), DEBUG pour le détail et les lectures.
- Autres modules : DEBUG pour le détail technique, INFO pour un événement notable.
- `GlobalExceptionHandler` : INFO pour les erreurs client (4xx), ERROR avec la stack trace pour les 500.
- Ne jamais logger de donnée personnelle (email, nom) ni un DTO, modèle ou entité entier : utiliser l'`id`.
- `RequestIdFilter` ajoute `requestId` (MDC) à chaque ligne de log d'une requête et le renvoie dans l'en-tête `X-Request-Id`.

## Sécurité

- L'API est un resource server OAuth2 : elle vérifie les tokens Keycloak (realm `signaly`, audience `signaly-api`). Configuration du realm : `../signaly-keycloak/README.md`.
- Rôles : `SIGNALY_USER` (lire, créer, modifier) et `SIGNALY_ADMIN` (tout, y compris supprimer).
- Rôles vérifiés avec `@PreAuthorize` : une règle par défaut **obligatoire** sur chaque contrôleur, remplacée sur les méthodes plus strictes. `SecurityConfig` ne distingue que public et connecté.
- Publics : `/actuator/health/**`, Swagger et `/openapi`.
- Les 401 et 403 passent par `GlobalExceptionHandler`. Ne jamais logger un token.
- `core` ne dépend pas de Spring Security : lui transmettre l'identifiant (`sub`) si besoin.

## OpenAPI

- Contrôleur : `@Tag`, et `@ApiResponse` 500 au niveau de la classe.
- Endpoint : `@Operation(summary)`, un `@ApiResponse` pour le succès et un par erreur possible (avec le schéma `ErrorResponse`), `@Parameter` sur les variables de chemin.
- URLs : `/swagger-ui`, `/openapi` (JSON), `/openapi.yaml`.

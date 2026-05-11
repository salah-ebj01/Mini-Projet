# SGE - Systeme de Gestion des Etudiants

Mini-projet Spring Boot pour gerer les filieres, modules, etudiants, notes et bulletins.

## Fonctionnalites

- CRUD REST pour `filieres`, `modules`, `etudiants` et `notes`.
- Ajout, modification et suppression des notes avec recalcul automatique de la moyenne.
- Calcul de bulletin avec moyenne ponderee, mention et statut `Admis` / `Ajourne`.
- Interface Thymeleaf:
  - `GET /bulletins` : liste des bulletins.
  - `GET /bulletins/{etudiantId}` : bulletin detaille.
  - `GET /notes/form` : formulaire d'ajout de note pour ADMIN.
- Securite Spring Security:
  - JWT via `/auth/login`.
  - Login web via `/login`.
  - roles `ADMIN` et `USER`.

## Prerequis

- Java 17 ou plus.
- Maven 3.9 ou plus.
- MySQL.

## Base de donnees

Creer une base MySQL nommee `sge_db` ou laisser Spring la creer avec l'URL configuree:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/sge_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=
```

Modifier `src/main/resources/application.properties` si votre utilisateur MySQL a un mot de passe.

## Lancement

```bash
mvn spring-boot:run
```

L'application demarre sur:

```text
http://localhost:8080
```

Pour tester sans MySQL, utiliser le profil H2:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=h2
```

Comptes crees automatiquement au premier lancement:

| Role | Username | Password |
| --- | --- | --- |
| ADMIN | admin | admin123 |
| USER | user | user123 |

## Test JWT avec Postman

Login:

```http
POST /auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "admin123"
}
```

Utiliser ensuite le token:

```http
Authorization: Bearer <token>
```

Ajouter une note:

```http
POST /notes
Content-Type: application/json

{
  "valeur": 15.5,
  "etudiant": { "id": 1 },
  "module": { "id": 2 }
}
```

Endpoints principaux:

| Endpoint | ADMIN | USER |
| --- | --- | --- |
| `POST /auth/**` | Oui | Oui |
| `GET /etudiants/**` | Oui | Oui |
| `POST/PUT/DELETE /etudiants/**` | Oui | Non |
| `GET/POST/DELETE /filieres/**` | Oui | Non |
| `GET/POST/DELETE /modules/**` | Oui | Non |
| `GET /notes/**` | Oui | Oui |
| `POST/PUT/DELETE /notes/**` | Oui | Non |
| `GET /bulletins/**` | Oui | Oui |

## Captures a ajouter

Ajouter vos captures d'ecran apres execution:

- Login web.
- Liste des bulletins.
- Detail d'un bulletin.
- Test Postman `POST /notes`.
- Test Postman `GET /notes/moyenne/{etudiantId}`.

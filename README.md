# TP RESTful - Spring Boot

Implémentation d'une API REST simple pour la gestion d'utilisateurs (`User`), basée sur le TP fourni (PDF).

## 🚀 Lancement

```powershell
mvn spring-boot:run
```

## 🔗 Endpoints

- **Liste des utilisateurs** : `GET http://localhost:8080/users`
- **Utilisateur par ID** : `GET http://localhost:8080/user/{id}`
- **Ajouter** : `POST http://localhost:8080/add` (Body raw JSON)
- **Modifier** : `PUT http://localhost:8080/update/{id}` (Body raw JSON)
- **Supprimer** : `DELETE http://localhost:8080/supp?p={id}`

## 📁 Structure

- `model/User.java` : Classe Entité.
- `service/UserService.java` : Service contenant la liste des utilisateurs.
- `controller/UserController.java` : Contrôleur REST (`@RestController`).

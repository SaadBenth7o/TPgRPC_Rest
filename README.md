# Application Spring Boot avec gRPC et API REST

**Auteur:** Bendahou Saad

## Description

Cette application Spring Boot implémente un système d'authentification utilisant à la fois gRPC et une API REST. L'architecture permet à un client REST de communiquer avec un serveur gRPC pour effectuer des opérations d'authentification.

## Architecture

L'application suit une architecture distribuée avec les composants suivants :

- **Controller REST** : Expose une API REST pour les clients
- **Service gRPC** : Implémente la logique métier via gRPC
- **Repository JPA** : Gère la persistance des données utilisateur
- **Base de données H2** : Base de données en mémoire pour le stockage

## Structure du projet

```
src/
├── main/
│   ├── java/com/example/grpcrestapp/
│   │   ├── controller/
│   │   │   └── AuthController.java      # Contrôleur REST
│   │   ├── config/
│   │   │   └── ClientConfig.java         # Configuration du client gRPC
│   │   ├── dto/
│   │   │   └── UtilisateurDto.java       # DTO pour les requêtes REST
│   │   ├── entity/
│   │   │   └── Utilisateur.java         # Entité JPA
│   │   ├── repository/
│   │   │   └── UtilisateurRepository.java # Repository JPA
│   │   ├── service/
│   │   │   └── UserService.java         # Service gRPC
│   │   └── GrpcRestAppApplication.java  # Classe principale
│   ├── proto/
│   │   └── user.proto                    # Définition des messages gRPC
│   └── resources/
│       └── application.properties        # Configuration Spring Boot
└── pom.xml                                # Fichier Maven
```

## Explication du code

### 1. Fichier `user.proto`

Définit le contrat gRPC avec :
- **Service Authentication** : Contient la méthode `login`
- **Message LoginRequest** : Contient `username` et `password`
- **Message LoginResponse** : Contient `msgReponse` et `idResponse`

### 2. Entité `Utilisateur`

Classe JPA représentant un utilisateur avec :
- `id` : Identifiant auto-généré
- `username` : Nom d'utilisateur
- `password` : Mot de passe

### 3. Repository `UtilisateurRepository`

Interface JPA avec une méthode personnalisée `findByUserNameAndPassWord` pour rechercher un utilisateur par nom d'utilisateur et mot de passe.

### 4. DTO `UtilisateurDto`

Record Java (Java 14+) utilisé pour recevoir les données JSON dans les requêtes REST.

### 5. Service gRPC `UserService`

Implémente le service gRPC défini dans `user.proto`. La méthode `login` :
- Reçoit une requête avec username et password
- Vérifie les credentials dans la base de données
- Retourne "Success" avec id=1 si trouvé, "Fail" avec id=-1 sinon

### 6. Configuration `ClientConfig`

Configure le client gRPC :
- Crée un `ManagedChannel` pour se connecter au serveur gRPC sur le port 9091
- Crée un `BlockingStub` pour les appels synchrones

### 7. Contrôleur REST `AuthController`

Expose l'endpoint REST `/api/user/login` qui :
- Reçoit un `UtilisateurDto` en JSON
- Convertit la requête en `LoginRequest` gRPC
- Appelle le service gRPC via le stub
- Retourne la réponse formatée

### 8. Classe principale `GrpcRestAppApplication`

- Initialise deux utilisateurs de test (admin/password et user/1234)
- Démarre le serveur gRPC sur le port 9091
- Configure Spring Boot

## Compilation et exécution

### Prérequis
- Java 17 ou supérieur
- Maven 3.6+

### Compilation

```bash
mvn clean compile
```

Cette commande compile également le fichier `.proto` et génère les classes Java correspondantes.

### Exécution

```bash
mvn spring-boot:run
```

Le serveur démarre sur le port 8080 (REST) et le serveur gRPC sur le port 9091.

## Test de l'application

### Test via API REST

```bash
curl -X POST http://localhost:8080/api/user/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"password"}'
```

Réponse attendue : `Message: Success, ID: 1`

```bash
curl -X POST http://localhost:8080/api/user/login \
  -H "Content-Type: application/json" \
  -d '{"username":"user","password":"1234"}'
```

Réponse attendue : `Message: Success, ID: 1`

```bash
curl -X POST http://localhost:8080/api/user/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"wrong"}'
```

Réponse attendue : `Message: Fail, ID: -1`

## Technologies utilisées

- **Spring Boot 3.1.0** : Framework Java
- **gRPC** : Communication inter-services
- **JPA/Hibernate** : ORM pour la persistance
- **H2 Database** : Base de données en mémoire
- **Lombok** : Réduction du code boilerplate
- **Protocol Buffers** : Sérialisation des messages gRPC


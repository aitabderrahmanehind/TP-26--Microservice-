# TP 26 : Microservices Observables et Résilients avec MySQL

## 📝 Description
Ce projet met en œuvre une architecture de microservices robuste combinant résilience et observabilité. Le système gère un inventaire de livres de manière distribuée, avec des mécanismes de tolérance aux pannes.

## 🏗️ Architecture Technique

Le système est composé de :
1.  **Microservice Book (x3 instances)** : Gère le stock de livres, l'emprunt et la persistance en base de données MySQL. Il est répliqué pour la haute disponibilité.
2.  **Microservice Pricing** : Service de tarification externe simulé, qui introduit volontairement de l'instabilité (latence, erreurs aléatoires) pour tester la résilience.
3.  **MySQL** : Base de données relationnelle pour le stockage persistant.

## 🛡️ Résilience & Features (Resilience4j)

- **Circuit Breaker** : Empêche les appels en cascade vers `PricingService` lorsqu'il est instable.
- **Retry** : Réessaie automatiquement les requêtes échouées.
- **Fallback** : Fournit une réponse par défaut en cas d'échec total (ex: prix par défaut).
- **TimeLimiter** :TIMEOUT pour les requêtes trop longues.

## 🚀 Installation & Démarrage

Le projet est entièrement conteneurisé.

1.  **Prérequis** : Docker & Docker Compose.
2.  **Lancement** :
    ```bash
    docker-compose up --build
    ```
3.  **Tests** :
    - Accès Book Service 1 : `http://localhost:8081/api/books`
    - Emprunter un livre (déclenche appel Pricing) : `POST http://localhost:8081/api/books/1/borrow`
    - Vérifier l'état de santé : `http://localhost:8081/actuator/health`

## 📊 Observabilité
Les services exposent des métriques via **Spring Boot Actuator** pour le monitoring de l'état du système et des circuits breakers.

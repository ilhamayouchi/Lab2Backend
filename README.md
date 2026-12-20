# Product API - LAB 2 (Spring Boot)

API REST de gestion de produits avec stockage **en mémoire** (aucune base de données).
Stack : Java 21, Spring Boot 3.3.5, Maven, Spring Web, Bean Validation.

## Prérequis

- JDK 21
- Maven 3.9+ (ou utiliser le Maven intégré de votre IDE)
- Postman (pour la collection de tests)

## Lancer le projet

```bash
mvn spring-boot:run
```

ou depuis l'IDE : exécuter la classe `ProductApiApplication`.
L'API est disponible sur `http://localhost:8080`.

Lancer les tests automatisés :

```bash
mvn test
```

## Architecture

```
com.example.productapi
├── ProductApiApplication      point d'entrée (@SpringBootApplication)
├── controller/                ProductController (endpoints REST, mince)
├── service/                   ProductService (logique métier)
├── repository/                ProductRepository (stockage en mémoire)
├── model/                     Product (entité métier)
├── dto/                       ProductRequest, ProductResponse (records Java)
└── exception/                 exceptions métier + GlobalExceptionHandler
```

## Endpoints

| Méthode | URL | Description | Succès | Erreurs |
|---|---|---|---|---|
| POST | `/api/products` | Créer un produit | 201 | 400 |
| GET | `/api/products` | Lister les produits | 200 | |
| GET | `/api/products/{id}` | Produit par id | 200 | 404 |
| GET | `/api/products/search?name=` | Recherche par nom (exercice 1) | 200 | 400 |
| PUT | `/api/products/{id}` | Modifier un produit | 200 | 400, 404 |
| DELETE | `/api/products/{id}` | Supprimer un produit | 204 | 404 |

### Exemple

```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Ordinateur Portable","description":"Laptop 15 pouces","price":1200.50,"quantity":10}'
```

### Règles de validation

- `name` : obligatoire, non vide
- `price` : obligatoire, strictement positif
- `quantity` : obligatoire, entre 0 et 1000 (au-delà : `InvalidQuantityException`, exercice 2)

### Format des erreurs

```json
{ "name": "Le nom est obligatoire" }          // 400 validation (clé = champ)
{ "error": "Produit introuvable avec l'id: 999" }  // 404
```

## Exercices réalisés

1. `GET /api/products/search?name=...` : recherche insensible à la casse.
2. `InvalidQuantityException` : quantité > 1000, renvoie 400.
3. DTOs convertis en **records** Java.

## Tests Postman

Dans `postman/` : importer la collection `LAB2 - Product API Spring Boot` et
l'environnement `Local Product API`, sélectionner l'environnement, démarrer l'application,
puis lancer la collection avec le Collection Runner (ordre : Création, Lecture,
Modification, Suppression). La variable `productId` est renseignée automatiquement
par la première requête.

## Remarque

Les données sont perdues à chaque redémarrage : le LAB 3 remplacera le stockage
en mémoire par Spring Data JPA, Hibernate et MySQL.

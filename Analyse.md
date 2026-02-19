# 1. Comparaison Jakarta EE vs Spring Boot
![alt text](image.png)


# 2. Architecture
Oui. Les deux applications utilisent la même structure : ``une architecture en couches`` (Controller / Service / Repository / Model).
Parce que cette séparation permet une meilleure lisibilité, facilite la maintenance et respecte les bonnes pratiques de conception, quel que soit le framework utilisé.


# 3. Dépendances
Dans le Service, on injecte le ``Repository``.
Idéalement, on injecte une interface plutôt qu’une classe concrète afin de réduire le couplage et faciliter les évolutions (ex : changer InMemory par JPA sans modifier le Service).


# 4. SOLID
Chaque principe SOLID est respecté.

## 4.1 SRP: Single Responsibility Principle
### Principe : Une classe ne doit avoir qu’une seule raison de changer.
Dans nos deux projets (Jakarta EE et Spring Boot), chaque classe a une seule responsabilité :
- ProductController : Gère uniquement les requêtes HTTP (REST) Ne contient aucune logique métier
- ProductService : Contient uniquement la logique métier (validation, règles)
- InMemoryProductRepository : Gère uniquement l’accès aux données (stockage en mémoire)
- Product : Représente uniquement le modèle métier

👉 Si la logique métier change → on modifie le Service
👉 Si l’API REST change → on modifie le Controller
👉 Si la persistance change → on modifie le Repository

➡️ Le principe SRP est respecté car chaque classe a une une responsabilité claire et unique.

## 4.2 OCP: Open / Closed Principle
### Principe : Une classe doit être ouverte à l’extension mais fermée à la modification.

Dans nos projets, ce qu'on peut étendre sans modifier, on peut :
- Ajouter une nouvelle implémentation du Repository :
    - JpaProductRepository
    - MongoProductRepository
- Ajouter de nouvelles règles métier dans ```ProductService```
- Ajouter de nouveaux endpoints dans ````ProductController````
Tout cela sans modifier le code existant, seulement en ajoutant des classes.
➡️ Le système est ``ouvert`` à l’extension, mais ``fermé`` à la modification.

## 4.3 LSP: Liskov Substitution Principle
### Principe : Une implémentation peut être remplacée par une autre sans modifier le comportement attendu.

Le principe LSP est appliqué au niveau du Repository :
- ProductService utilise un Repository
- Peu importe l’implémentation :
    - InMemory
    - JPA (future)
Le comportement attendu reste le même : save, findById, delete, etc.
Toute implémentation peut être remplacée par une autre sans casser le Service.
➡️ Les implémentations sont interchangeables, donc LSP est respecté.

## 4.4 ISP : Interface Segregation Principle
### Principe : Une interface ne doit pas forcer une classe à implémenter des méthodes inutiles.

Oui, l'interface Repository est bien découpée, car :
Le Repository expose uniquement les méthodes nécessaires :
- save
- findById
- findAll
- delete

Il n’y a pas de méthodes inutiles ou trop générales
Le Service n’est pas obligé d’implémenter ou de dépendre de méthodes qu’il n’utilise pas.
➡️ Les interfaces sont simples, cohérentes et spécifiques, donc ISP est respecté.

## 4.5 DIP – Dependency Inversion Principle:
### Principe : Les modules de haut niveau ne doivent pas dépendre des modules de bas niveau, mais des abstractions.

La dépendance :
- ``ProductController`` dépend de ``ProductService``
- ``ProductService`` dépend du Repository ``abstrait``
- Les implémentations concrètes sont injectées :
    - @Inject en Jakarta EE
    - Injection par constructeur en Spring Boot

Les couches haut niveau ne dépendent pas des implémentations concrètes
Elles dépendent d’abstractions
➡️ Le couplage est faible et le code est testable et évolutif.


# 5. Tests
Pour tester ProductService sans base de données :
On utilise un ```RepositoryInMemory``` ou mocké, ce qui permet de tester la logique métier indépendamment de toute base de données réelle.
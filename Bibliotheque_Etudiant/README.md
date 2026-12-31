# Application de gestion d'une bibliothèque

Projet pédagogique Java 17, Maven, MySQL, JPA et Hibernate.

## Fonctionnalités
- Ajouter et afficher des auteurs.
- Ajouter, afficher, modifier et supprimer des livres.
- Associer chaque livre à un auteur.
- Enregistrer un emprunt si le livre est disponible.
- Afficher les emprunts et enregistrer le retour d'un livre.
- Utiliser un DAO générique pour les opérations communes.
- Utiliser `JOIN FETCH` pour afficher les livres avec leurs auteurs et éviter le N+1 dans cette liste.

## Prérequis
- JDK 17 ou supérieur
- Maven
- MySQL 8
- Un IDE Java (IntelliJ IDEA, Eclipse ou VS Code)

## Configuration
Ouvrir `src/main/resources/META-INF/persistence.xml` et adapter :
- `jakarta.persistence.jdbc.user`
- `jakarta.persistence.jdbc.password`
- l'adresse MySQL si nécessaire.

La base `bibliotheque_db` est créée automatiquement si l'utilisateur MySQL a les droits nécessaires. Le paramètre Hibernate `hbm2ddl.auto=update` crée ou met à jour les tables pendant le développement.

## Lancement
Depuis le dossier du projet :
```bash
mvn clean compile
mvn exec:java
```

## Test rapide
1. Ajouter deux auteurs.
2. Ajouter au moins dix livres en les répartissant entre les auteurs.
3. Afficher les livres : la requête `JOIN FETCH` charge les auteurs avec les livres.
4. Emprunter un livre, puis essayer de l'emprunter une deuxième fois : l'opération doit être refusée.
5. Enregistrer le retour : le livre redevient disponible.

## Explication du N+1
Une requête qui récupère les livres, puis charge séparément l'auteur de chaque livre peut produire une requête initiale suivie d'une requête par livre. C'est le problème N+1. Dans `LivreDao.listerAvecAuteur()`, la requête JPQL utilise `JOIN FETCH l.auteur` pour charger les livres et leurs auteurs ensemble. Les logs SQL Hibernate sont activés dans `persistence.xml` pour observer le comportement.

## Règle de suppression
Un livre qui possède déjà un emprunt dans l'historique ne peut pas être supprimé. Cela évite de perdre l'information liée aux emprunts. Un emprunt est conservé après son retour.

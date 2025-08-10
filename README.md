# QuizApp Swing Skeleton

Projet Java (Swing) pour une application de gestion de contrôles/quiz universitaires.

## Démarrer

```bash
# Compiler + tests
mvn clean test

# Exécuter (classe main)
mvn -q -Dexec.mainClass="com.univ.quizapp.app.QuizApp" exec:java
```

> Si `exec-maven-plugin` n'est pas installé, lancez via votre IDE (Run `QuizApp.main`).

## Arborescence

- `app/QuizApp.java` : point d'entrée, Look & Feel, navigation accueil/roles
- `model/` : classes métier (User, Quiz, Question, Submission, Answer)
- `repo/` : interfaces de persistance
- `repo/json/` : implémentations basées sur fichiers JSON
- `service/` : logique métier (CRUD quiz, soumissions, correction)
- `ui/` : écrans Swing (enseignant & étudiant)
- `data/` : fichiers JSON persistés au runtime

## Java / Build
- Java 17, Maven
- JUnit 5
- Jackson pour JSON
- FlatLaf (optionnel) pour un look Swing moderne

# HelloWorldApp

Projet de démonstration Git (semaine 1) et intégration continue avec Jenkins (semaine 2).

## Prérequis

- JDK 17 ou plus récent
- Maven 3.9

## Commandes

```bash
git clone https://github.com/Ariellenout/helloworldapp.git
cd helloworldapp
mvn clean package                      # compile, teste et crée le JAR
java -jar target/helloworldapp.jar     # lance l'application
```

## Intégration continue

Le fichier `Jenkinsfile` décrit le pipeline : compilation, tests, puis package.
Jenkins surveille la branche `main` (Poll SCM) et construit chaque nouveau commit.

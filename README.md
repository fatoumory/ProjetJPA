# Projet JEE / JPA – Boutique de location de DVD

**DIC2 GIT 2026/2027 – Ecole Polytechnique de Thiès**
Enseignant : Dr Samba SIDIBE
Auteurs : Fatou Cissè Ndong

## Contexte
Après un crash de son serveur, une boutique de location de DVD a perdu ses données MySQL.
Le projet consiste à restaurer la base à partir de la dernière sauvegarde, à l'exploiter avec JPA,
puis à proposer un nouveau modèle permettant de gérer plusieurs boutiques avec Spring Boot.


## Organisation du dépôt

### Partie I – Restauration et JPA standalone
| Fichier / dossier | Contenu |
|---|---|
| `partie1/sql/01_schema.sql` | Structure des schémas `client`, `boutique` et `stock` (sauvegarde fournie) |
| `partie1/sql/02_data.sql` | Données de la sauvegarde |
| `partie1/sql/03_insertion_film.sql` | Insertion du film MOSSANE (I-2) |
| `partie1/sql/04_verifications.sql` | Vérification de la restauration et preuves pour la question I-3 |
| `partie1/TestJpa` | Entités générées avec IntelliJ (EclipseLink) et programme `ListActeur` (I-4, I-5) |

### Partie II – Solution multi-boutiques
| Fichier / dossier | Contenu |
|---|---|
| `partie2/BoutiqueSpring` | Projet Spring Boot : nouveau modèle et mapping JPA (II-2, II-3) |
| `partie2/schema_boutique_spring.png` | Schéma obtenu par reverse engineering dans MySQL Workbench (II-4) |

### Dossier Rapport contenant le rapport complet du projet
| Fichier / dossier | Contenu |
|---|---|
| `Rapport/Rapport_ProjetJPA_Fatou_Cisse_Ndong`|

## Exécution

### Restaurer la base
    mysql -u root -p < partie1/sql/01_schema.sql
    mysql -u root -p < partie1/sql/02_data.sql

### Partie I
Renseigner le mot de passe MySQL dans `partie1/TestJpa/src/main/resources/META-INF/persistence.xml`,
puis lancer la classe `sn.edu.ept.ListActeur`.

### Partie II
Renseigner le mot de passe MySQL dans `partie2/BoutiqueSpring/src/main/resources/application.yaml`,
puis lancer `BoutiqueSpringApplication`. La base `boutique_spring` et ses tables sont créées
automatiquement par Hibernate, et un jeu d'essai (deux boutiques, Dakar et Thiès) est inséré au démarrage.

## Technologies
Java 25 · Jakarta Persistence 3.2 · EclipseLink 5 · Spring Boot 4 · Hibernate · MySQL 8 · Lombok
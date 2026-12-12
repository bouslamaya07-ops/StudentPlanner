# StudentPlanner

## 1. Présentation du projet

StudentPlanner est une application web destinée aux étudiants pour organiser leurs activités académiques et permettre aux parents de suivre leur évolution.

## 2. Fonctionnalités

### Étudiant
- Inscription et connexion.
- Gestion des matières.
- Ajout, modification et suppression des activités.
- Consultation des activités.
- Suivi de la progression.

### Parent
- Inscription avec un code de liaison.
- Connexion.
- Consultation des informations et activités de l'étudiant associé.
- Suivi de l'évolution de l'étudiant.

## 3. Technologies utilisées

- Java 17
- Jakarta EE / Servlet / JSP
- Apache Tomcat 10
- MySQL
- JDBC
- HTML / CSS
- Eclipse IDE

## 4. Architecture

Le projet utilise l'architecture MVC avec une séparation en couches :

- Model : représente les données.
- DAO : assure l'accès à la base de données.
- Service : contient la logique métier.
- Controller : gère les requêtes HTTP.
- Vues JSP : affichent les interfaces utilisateur.

## 5. Base de données

Nom : `student_planner`

Tables :
- utilisateur
- matiere
- activite
- relation_parent_etudiant

Les scripts SQL sont disponibles dans le dossier `database` :
- `schema.sql`
- `data.sql`

## 6. Installation

1. Installer Java 17.
2. Installer Apache Tomcat 10.
3. Démarrer MySQL avec WAMP.
4. Créer la base de données `student_planner`.
5. Exécuter `database/schema.sql`.
6. Exécuter `database/data.sql`.
7. Configurer la connexion JNDI dans `META-INF/context.xml`.
8. Déployer le projet sur Tomcat.

## 7. Lancement

URL :

`http://localhost:8080/StudentPlanner/`

## 8. Règles de gestion

- Un étudiant peut avoir plusieurs matières.
- Une matière peut contenir plusieurs activités.
- Un étudiant peut être associé à un seul parent.
- Un parent peut suivre plusieurs étudiants.
- Les mots de passe sont stockés sous forme hachée.
- Le parent ne peut pas modifier les activités de l'étudiant.

## 9. Comptes de démonstration

Les comptes de démonstration sont enregistrés dans la base de données. Utiliser les identifiants créés lors de l'inscription.

## 10. Auteurs

Projet réalisé dans le cadre du module Architecture MVC et JEE.

EST – École Supérieure de Technologie de Khénifra.
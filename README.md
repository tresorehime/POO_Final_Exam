"#POO_Final_Exam"
Stock Management API — Configuration
Prérequis
PostgreSQL installé et lancé (port par défaut : 5432)
IntelliJ Ultimate (Database tool window intégré)
1. Se connecter à PostgreSQL et créer la base
   View → Tool Windows → Database
+ → Data Source → PostgreSQL
  Renseigner host localhost, port 5432, user/password de ton PostgreSQL local, laisser la database sur postgres pour l'instant (celle par défaut)
  Test Connection puis OK
  Ouvrir une console de requête sur cette connexion (clic droit sur la source → New → Query Console)
  Exécuter :
  sql
  CREATE DATABASE stock_management;
  Ajouter stock_management comme database visible dans la Data Source (clic droit → Properties → cocher stock_management dans la liste des schémas/databases affichés), ou créer une deuxième Data Source pointant directement dessus
2. Créer les tables et insérer les données de test
   Ouvrir schema.sql dans IntelliJ, sélectionner tout, clic droit → Execute (en s'assurant que la console cible bien stock_management)
   Faire pareil avec data.sql pour insérer les produits et mouvements de démonstration
3. Variables d'environnement (Run Configuration)

Le code lit les identifiants via System.getenv, aucun mot de passe en dur :

java
private final String username = System.getenv("DB_USER");
private final String password = System.getenv("DB_PASSWORD");

Pour les définir dans IntelliJ :

Run → Edit Configurations...
Sélectionner ta configuration (ou en créer une)
Champ Environment variables → cliquer sur l'icône dossier à droite du champ
Ajouter :
DB_USER = postgres (ou ton utilisateur PostgreSQL)
DB_PASSWORD = postgres (ou ton mot de passe)
OK → Apply

Sans ces deux variables définies dans la Run Configuration, System.getenv(...) renvoie null et la connexion échoue.

4. Vérifier les données

Une fois l'appli lancée, GET /products/{id}/stock sur un des produits insérés par data.sql doit renvoyer le stock calculé (IN - OUT).

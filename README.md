# MinIO Spring Boot Demo

## 📋 Description

Ce projet est une démonstration d'intégration entre **Spring Boot** et **MinIO**, un serveur de stockage d'objets compatible avec l'API Amazon S3. L'application fournit une API REST simple pour gérer le téléchargement et le téléchargement de fichiers vers un serveur MinIO.

## 🚀 Fonctionnalités

- **Upload de fichiers** : Téléchargement de fichiers vers MinIO via API REST
- **Download de fichiers** : Téléchargement de fichiers depuis MinIO via API REST
- **Gestion automatique des buckets** : Création automatique du bucket si nécessaire
- **Support des gros fichiers** : Configuration pour supporter des fichiers jusqu'à 1GB
- **Docker Compose** : Déploiement facile avec MinIO via Docker

## 🛠️ Technologies utilisées

- **Java 21**
- **Spring Boot 3.5.6**
- **MinIO Client 8.5.4**
- **Maven**
- **Docker & Docker Compose**

## 📁 Structure du projet

```
src/
├── main/
│   ├── java/com/minio/minio/
│   │   ├── MinioApplication.java          # Point d'entrée de l'application
│   │   ├── configs/
│   │   │   └── MinioConfig.java           # Configuration du client MinIO
│   │   ├── controller/
│   │   │   └── FileController.java        # Contrôleur REST pour les fichiers
│   │   └── service/
│   │       └── FileService.java           # Service de gestion des fichiers
│   └── resources/
│       └── application.properties         # Configuration de l'application
├── test/
│   └── java/com/minio/minio/
│       └── MinioApplicationTests.java     # Tests unitaires
├── docker-compose.yml                     # Configuration Docker pour MinIO
└── pom.xml                               # Configuration Maven
```

## ⚙️ Configuration

### Variables d'environnement

L'application utilise les propriétés suivantes dans `application.properties` :

```properties
# Configuration du serveur MinIO
minio.server.url=http://localhost:7000
minio.server.access-key=miniadmin
minio.server.secret-key=miniadmin123
minio.server.bucket-name=files

# Configuration des fichiers
spring.servlet.multipart.max-file-size=1GB
spring.servlet.multipart.max-request-size=1GB

# Configuration du serveur
server.port=8087
server.address=0.0.0.0
```

### Configuration MinIO

Le serveur MinIO est configuré avec :
- **Port API** : 7000
- **Port Console** : 7001
- **Utilisateur** : miniadmin
- **Mot de passe** : miniadmin123
- **Bucket par défaut** : files

## 🚀 Installation et démarrage

### Prérequis

- Java 21 ou supérieur
- Maven 3.6 ou supérieur
- Docker et Docker Compose

### 1. Cloner le projet

```bash
git clone <url-du-repo>
cd minio
```

### 2. Démarrer MinIO avec Docker Compose

```bash
docker-compose up -d
```

Cette commande démarre le serveur MinIO sur :
- **API MinIO** : http://localhost:7000
- **Console MinIO** : http://localhost:7001

### 3. Compiler et démarrer l'application

```bash
# Compilation
mvn clean compile

# Démarrage
mvn spring-boot:run
```

L'application sera accessible sur : http://localhost:8087

## 📡 API Endpoints

### Upload de fichier

**POST** `/files/upload`

- **Paramètre** : `file` (MultipartFile)
- **Réponse** : Message de succès ou erreur

**Exemple avec curl :**
```bash
curl -X POST -F "file=@/chemin/vers/votre/fichier.pdf" http://localhost:8087/files/upload
```

### Download de fichier

**GET** `/files/download/{fileName}`

- **Paramètre** : `fileName` (nom du fichier)
- **Réponse** : Fichier téléchargé

**Exemple avec curl :**
```bash
curl -O http://localhost:8087/files/download/nom-du-fichier.pdf
```

## 🧪 Tests

Exécuter les tests unitaires :

```bash
mvn test
```

## 🐳 Docker

### Démarrer uniquement MinIO

```bash
docker-compose up -d minio
```

### Arrêter les services

```bash
docker-compose down
```

### Voir les logs

```bash
docker-compose logs -f minio
```

## 🔧 Développement

### Structure des composants

1. **MinioConfig** : Configuration du client MinIO avec injection des propriétés
2. **FileService** : Logique métier pour les opérations sur les fichiers
3. **FileController** : Contrôleur REST exposant les endpoints
4. **MinioApplication** : Point d'entrée Spring Boot

### Ajout de nouvelles fonctionnalités

Pour étendre l'application :

1. Ajouter de nouvelles méthodes dans `FileService`
2. Créer les endpoints correspondants dans `FileController`
3. Mettre à jour les tests si nécessaire

## 📝 Notes importantes

- Les fichiers sont stockés dans le bucket `files` par défaut
- Le bucket est créé automatiquement s'il n'existe pas
- La taille maximale des fichiers est limitée à 1GB
- Les identifiants MinIO par défaut sont `miniadmin`/`miniadmin123`

## 🐛 Dépannage

### Problèmes courants

1. **Erreur de connexion à MinIO** : Vérifiez que le serveur MinIO est démarré
2. **Erreur d'authentification** : Vérifiez les identifiants dans `application.properties`
3. **Fichier trop volumineux** : Ajustez les limites dans `application.properties`

### Logs utiles

```bash
# Logs de l'application Spring Boot
tail -f logs/application.log

# Logs du conteneur MinIO
docker-compose logs -f minio
```

## 📄 Licence

Ce projet est fourni à des fins de démonstration et d'apprentissage.

## 👥 Contribution

Les contributions sont les bienvenues ! N'hésitez pas à :
- Signaler des bugs
- Proposer de nouvelles fonctionnalités
- Améliorer la documentation
- Soumettre des pull requests

---

**Développé avec ❤️ en utilisant Spring Boot et MinIO**

# Commerce en ligne

Application de gestion de stock pour un commerce en ligne. Gère les produits, les achats et les ventes avec mise à jour automatique des stocks.



## Technologies utilisées

 Couche  Technologie 
 **Backend** Java 17 + Spring Boot 3.2 
 **Base de données** MySQL 8.0 
 **Frontend** Thymeleaf + CSS 
 **Sécurité** Spring Security 
 **Build** Maven 

---

## Fonctionnement général

### 1. Authentification
- Page de login bleu/blanc sécurisée
- Compte unique : `admin` / `admin123`
- Logout disponible dans la sidebar

### 2. Produits
- CRUD complet (Créer, Lire, Modifier, Supprimer)
- Référence unique par produit
- Stock géré automatiquement
- **Contrainte** : impossible de supprimer un produit lié à des achats/ventes

### 3. Achats
- Enregistrement des entrées de stock
- **Règle métier** : ajoute automatiquement la quantité au stock produit

### 4. Ventes
- Enregistrement des sorties de stock
- **Règle métier** : vérifie le stock disponible, puis déduit la quantité
- Bloque la vente si stock insuffisant

---

## Lancer l'application

### 1. Démarrer MySQL (Docker)
```bash
docker-compose up -d
```

### 2. Lancer l'application
```bash
./mvnw spring-boot:run
```

### 3. Accéder à l'application
- URL : http://localhost:8080
- Login : http://localhost:8080/login

---

## Architecture


src/main/java/
├── config/         # Configuration (Sécurité, DataLoader)
├── controller/     # Contrôleurs web (Thymeleaf)
├── dao/            # Repositories JPA
├── dto/            # Objets de transfert de données
├── entities/       # Entités JPA
├── mapper/         # MapStruct (Entity ↔ DTO)
└── service/        # Logique métier



## Gestion des stocks

 Action  Effet sur le stock 
 Achat  Stock augmente 
 Vente  Stock diminue (si suffisant) 
 Suppression produit  Bloquée si achats/ventes existent 



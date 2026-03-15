# 🛒 Hibernate Retail Inventory System

A complete **Hibernate ORM CRUD application** demonstrating full Create, Read, Update, and Delete operations for a retail product inventory.

---

## 📁 Project Structure

```
HibernateInventory/
├── pom.xml
└── src/
    └── main/
        ├── java/
        │   └── com/inventory/
        │       ├── entity/
        │       │   └── Product.java          ← JPA Entity with ID strategies
        │       ├── dao/
        │       │   └── ProductDAO.java       ← All CRUD methods
        │       ├── util/
        │       │   └── HibernateUtil.java    ← SessionFactory singleton
        │       └── main/
        │           └── MainApp.java          ← Entry point / demo runner
        └── resources/
            ├── hibernate.cfg.xml             ← DB + Hibernate configuration
            └── logback.xml                   ← Logging config
```

---

## 🚀 Prerequisites

| Requirement | Version |
|-------------|---------|
| Java JDK    | 11+     |
| Maven       | 3.6+    |

> **No database setup needed** — the project uses **H2 in-memory DB** by default.  
> To switch to MySQL, see the commented section in `hibernate.cfg.xml`.

---

## ▶️ How to Run

```bash
# Clone the repo
git clone https://github.com/<your-username>/HibernateInventory.git
cd HibernateInventory

# Build and run
mvn clean compile exec:java
```

---

## 🗂️ Entity: Product

| Field         | Column       | Type    | Constraint       |
|---------------|--------------|---------|------------------|
| `id`          | `product_id` | Long    | PK, auto-gen     |
| `name`        | `name`       | String  | NOT NULL, len 100|
| `description` | `description`| String  | len 500          |
| `price`       | `price`      | double  | NOT NULL         |
| `quantity`    | `quantity`   | int     | NOT NULL         |

---

## 🔑 ID Generation Strategies (Task 7)

The `Product.java` entity documents **four strategies** with comments:

### Strategy Comparison

| Strategy    | How it Works                                  | Best For         | Example IDs   |
|-------------|-----------------------------------------------|------------------|---------------|
| `SEQUENCE`  | Uses a named DB sequence (`product_sequence`) | Oracle, H2, PG   | 1, 2, 3 ...   |
| `IDENTITY`  | DB column AUTO_INCREMENT                      | MySQL, SQL Server | 1, 2, 3 ...   |
| `AUTO`      | Hibernate auto-selects best strategy          | Portability      | varies        |
| `TABLE`     | Simulated sequence via a table                | Any DB (slow)    | varies        |

**Active strategy:** `SEQUENCE` — to switch, open `Product.java` and uncomment the desired `@GeneratedValue` block.

---

## 🔄 CRUD Operations Demonstrated

| Step | Operation      | Method                                              |
|------|----------------|-----------------------------------------------------|
| 1    | **INSERT**     | `dao.insertProduct(product)`                        |
| 2    | **SELECT by ID**| `dao.getProductById(id)`                           |
| 3    | **SELECT ALL** | `dao.getAllProducts()`                              |
| 4    | **UPDATE price**| `dao.updateProductPrice(id, newPrice)`             |
| 5    | **UPDATE qty** | `dao.updateProductQuantity(id, newQty)`             |
| 6    | **DELETE**     | `dao.deleteProduct(id)`                             |

---

## 🔧 Switching to MySQL

1. Add the MySQL connector to `pom.xml`:
   ```xml
   <dependency>
       <groupId>com.mysql</groupId>
       <artifactId>mysql-connector-j</artifactId>
       <version>8.3.0</version>
   </dependency>
   ```

2. Edit `hibernate.cfg.xml` — comment out H2 block, uncomment MySQL block:
   ```xml
   <property name="hibernate.connection.driver_class">com.mysql.cj.jdbc.Driver</property>
   <property name="hibernate.connection.url">jdbc:mysql://localhost:3306/inventorydb</property>
   <property name="hibernate.connection.username">root</property>
   <property name="hibernate.connection.password">your_password</property>
   <property name="hibernate.dialect">org.hibernate.dialect.MySQLDialect</property>
   ```

3. Create the database in MySQL:
   ```sql
   CREATE DATABASE inventorydb;
   ```

---

## 📦 Technologies Used

- **Java 11**
- **Hibernate ORM 6.4**
- **Jakarta Persistence API (JPA) 3.1**
- **H2 In-Memory Database** (default)
- **Maven** (build tool)
- **SLF4J + Logback** (logging)

---

## 📤 Pushing to GitHub

```bash
git init
git add .
git commit -m "Initial commit: Hibernate CRUD Inventory System"
git remote add origin https://github.com/<your-username>/HibernateInventory.git
git branch -M main
git push -u origin main
```

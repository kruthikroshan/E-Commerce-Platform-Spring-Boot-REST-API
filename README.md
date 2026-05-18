# 🛒 E-Commerce Spring Boot Application

A fully functional E-Commerce REST API built with Spring Boot, Spring Security (JWT), JPA, and H2/MySQL.

---

## 🚀 Quick Start (Run Immediately)

### Prerequisites
- Java 17+
- Maven 3.8+

### Run the Application
```bash
# Navigate to project folder
cd ecommerce-springboot

# Run with Maven (auto-downloads dependencies)
mvn spring-boot:run

# OR build and run JAR
mvn clean package -DskipTests
java -jar target/ecommerce-springboot-1.0.0.jar
```

### Access Points
| URL | Description |
|-----|-------------|
| http://localhost:8080/swagger-ui.html | 📖 Swagger UI - Test all APIs |
| http://localhost:8080/h2-console | 🗄️ H2 Database Console |
| http://localhost:8080/api-docs | 📄 OpenAPI JSON Docs |
| http://localhost:8080/actuator/health | ❤️ Health Check |

---

## 👤 Demo Credentials (Auto-seeded)

| Role | Email | Password |
|------|-------|----------|
| Admin | admin@ecommerce.com | admin123 |
| Customer | john@example.com | john123 |

---

## 📦 Project Structure

```
ecommerce-springboot/
├── src/main/java/com/ecommerce/
│   ├── EcommerceApplication.java       # Main entry point
│   ├── config/
│   │   ├── AppConfig.java              # ModelMapper + Swagger config
│   │   ├── SecurityConfig.java         # JWT Security config
│   │   └── DataInitializer.java        # Demo data seeder
│   ├── controller/
│   │   ├── AuthController.java         # Register / Login
│   │   ├── CategoryController.java     # Category CRUD
│   │   ├── ProductController.java      # Product CRUD + Search
│   │   ├── CartController.java         # Cart management
│   │   └── OrderController.java        # Order placement + tracking
│   ├── service/                        # Service interfaces
│   ├── serviceImpl/                    # Service implementations
│   ├── model/                          # JPA Entities
│   │   ├── User.java
│   │   ├── Category.java
│   │   ├── Product.java
│   │   ├── Cart.java
│   │   ├── CartItem.java
│   │   ├── Order.java
│   │   └── OrderItem.java
│   ├── repository/                     # Spring Data JPA repos
│   ├── dto/AppDtos.java                # All Request/Response DTOs
│   ├── security/                       # JWT Utils + Filter
│   └── exception/                      # Global exception handler
└── src/main/resources/
    └── application.properties          # App configuration
```

---

## 🔌 API Endpoints

### Auth (Public)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register new user |
| POST | `/api/auth/login` | Login → get JWT token |

### Categories (Public GET, Admin POST/PUT/DELETE)
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/categories` | Get all categories |
| GET | `/api/categories/{id}` | Get category by ID |
| POST | `/api/categories` | Create category (Admin) |
| PUT | `/api/categories/{id}` | Update category (Admin) |
| DELETE | `/api/categories/{id}` | Delete category (Admin) |

### Products (Public GET, Admin POST/PUT/DELETE)
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/products?page=0&size=10` | All products (paginated) |
| GET | `/api/products/{id}` | Product by ID |
| GET | `/api/products/category/{id}` | By category |
| GET | `/api/products/search?keyword=iphone` | Search products |
| GET | `/api/products/latest` | Latest 8 products |
| POST | `/api/products` | Create product (Admin) |
| PUT | `/api/products/{id}` | Update product (Admin) |
| DELETE | `/api/products/{id}` | Soft delete (Admin) |

### Cart (Authenticated)
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/cart` | Get my cart |
| POST | `/api/cart/add` | Add item to cart |
| PUT | `/api/cart/item/{id}?quantity=2` | Update item qty |
| DELETE | `/api/cart/item/{id}` | Remove item |
| DELETE | `/api/cart/clear` | Clear cart |

### Orders (Authenticated)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/orders/place` | Place order from cart |
| GET | `/api/orders/my-orders` | My order history |
| GET | `/api/orders/{id}` | Order by ID |
| GET | `/api/orders/admin/all` | All orders (Admin) |
| PUT | `/api/orders/admin/{id}/status?status=SHIPPED` | Update status (Admin) |
| PUT | `/api/orders/admin/{id}/payment-status?paymentStatus=PAID` | Update payment (Admin) |

---

## 🔐 How to Use JWT

1. Login via `/api/auth/login`
2. Copy the `token` from response
3. In Swagger UI: Click **Authorize** → Enter `Bearer <your-token>`
4. Now all authenticated endpoints are accessible

---

## 🗄️ Switch to MySQL (Production)

1. Open `src/main/resources/application.properties`
2. Comment out H2 section
3. Uncomment MySQL section
4. Update `username` and `password`
5. Run: `mvn spring-boot:run`

---

## 🛒 Sample Request Bodies

### Register
```json
{
  "firstName": "Jane",
  "lastName": "Smith",
  "email": "jane@example.com",
  "password": "password123",
  "phone": "9876543210"
}
```

### Add to Cart
```json
{
  "productId": 1,
  "quantity": 2
}
```

### Place Order
```json
{
  "shippingAddress": "123 Main Street",
  "shippingCity": "Chennai",
  "shippingState": "Tamil Nadu",
  "shippingZip": "600001",
  "shippingCountry": "India"
}
```

---

## 🧰 Tech Stack

| Technology | Version |
|------------|---------|
| Java | 17 |
| Spring Boot | 3.2.0 |
| Spring Security | 6.x |
| Spring Data JPA | 3.x |
| JWT (jjwt) | 0.11.5 |
| H2 Database | (embedded) |
| MySQL | 8.x (optional) |
| Lombok | Latest |
| Swagger/OpenAPI | 2.3.0 |
| ModelMapper | 3.1.1 |

---

Built with ❤️ using Spring Boot

---

## Author
kruthikroshan — Maintainer and original author.

If you want, I can:
- Add a `.gitignore` and remove `target/` from the repo history (recommended).
- Generate GitHub Actions CI to build backend and frontend and push Docker images.
- Produce Kubernetes manifests for deployment.


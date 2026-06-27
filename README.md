# AutoNova: The Luxury Automotive Ecosystem

AutoNova is a premium, full-stack automotive management platform designed to orchestrate the entire lifecycle of luxury vehicle commerce. From global brand manufacturing and dealership operations to personalized customer journeys and financial oversight, AutoNova provides a unified, glassmorphic interface for every stakeholder in the ecosystem.

---

## 🏛️ Project Architecture
The system is built on a modern **Spring Boot** foundation, leveraging a robust multi-tier architecture to ensure scalability and data integrity.

- **Backend**: Spring Boot 3.x (Java 17+)
- **Security**: Spring Security with Role-Based Access Control (RBAC)
- **Database**: MySQL with Hibernate/JPA for Object-Relational Mapping
- **Frontend**: Thymeleaf with Vanilla CSS (Premium Glassmorphic Design System)
- **Documentation**: Markdown-based file system documentation

---

## 👥 Users & Role-Based Workflows

AutoNova supports a granular permissions model, tailoring the interface to six distinct user roles:

### 1. 🏎️ Customer
The heart of the ecosystem. Customers experience a luxury journey from discovery to acquisition.
- **Fleet Exploration**: Publicly accessible browse panel with advanced search filters.
- **Appointment Management**: Book dealership visits for specific models.
- **Purchase Flow**: Confirm car purchases directly from the appointment dashboard.
- **Profile Mastery**: Personal dashboard to track requests and historical interactions.

### 2. 🏢 Brand Executive
Orchestrates brand-wide operations across multiple dealerships.
- **Global Inventory**: Real-time monitoring of stock levels across the entire dealership network.
- **Financial Oversight**: High-level revenue tracking and sales performance analytics.
- **Leaderboards**: Monitor which dealerships are driving the most brand growth.

### 3. 🤝 Dealership Manager
The operational hub for local showroom success.
- **Appointment Approval**: Review and approve customer visit requests.
- **Stock Management**: Track local inventory and car assignments.
- **Sales Conversion**: Finalize purchase confirmations and trigger automated inventory deductions.

### 4. 📊 Finance Executive
The financial gatekeeper of the ecosystem.
- **Dynamic Context**: Automatically adapts its dashboard based on Brand or Dealership affiliation.
- **Revenue Analytics**: Live transaction monitoring and sales volume tracking.
- **Finance Processing**: Reviewing and approving customer loan/finance requests.

### 5. 🛠️ Customer Service Executive (CSE)
Ensures the smooth technical progression of every appointment.
- **Lifecycle Updates**: Transitioning appointments through states (ASSIGNED, COMPLETED, etc.).
- **Real-time Status**: Providing customers with live updates on their vehicle requests.

### 6. 👑 Master Admin
The ultimate authority with global system oversight.

---

## ⚙️ Key Technical Features

### **1. Automated Inventory Lifecycle**
AutoNova features a "smart inventory" system. When a Dealership Manager approves a purchase, the system automatically:
- Transitions the status to `CONVERTED`.
- Locates the specific car in the dealership's inventory.
- Decrements the stock quantity by 1.
- Locks the record to prevent retroactive tampering.

### **2. Advanced Search Engine**
The browse panel uses a custom-built JPQL search engine that allows users to find vehicles using any combination of letters across **Brand**, **Model**, and **Variant** fields simultaneously.

### **3. Transactional Security**
Every status change in the vehicle lifecycle is wrapped in `@Transactional` blocks, ensuring that status updates and inventory changes happen atomically—preventing "phantom sales" or stock inconsistencies.

---

## 📂 File & Directory Structure

## 📂 Complete File-by-File Breakdown

## 📂 Definitive File-by-File Technical Index

### **1. Root Project Infrastructure**
- **`.mvn/`**: Contains Maven Wrapper configuration and binaries, ensuring the project builds consistently across any environment.
- **`.gitignore`**: Specifies which files and directories (like `/target` or `.env`) should be ignored by Git.
- **`db.sql`**: The master database schema. Includes table definitions for `cars`, `brands`, `users`, `appointments`, and `inventory`, along with seed data.
- **`mvnw` / `mvnw.cmd`**: The Maven Wrapper executable (Shell script for Unix, CMD for Windows). Allows running Maven commands without a local Maven installation.
- **`pom.xml`**: The Maven Project Object Model. Defines all dependencies (Spring Data JPA, Security, Thymeleaf), build plugins, and project metadata.
- **`README.md`**: The document you are currently reading—an exhaustive guide to the ecosystem.
- **`TODO.md`**: The project roadmap and task tracker.
- **`context.md`**: Architectural notes and system context for development teams.

### **2. Backend: Java Source (`src/main/java/com/example/autonova`)**

#### **Core & Config**
- **`AutonovaApplication.java`**: The main Spring Boot bootstrap class.
- **`config/LayoutConfig.java`**: Enables the Thymeleaf Layout Dialect for master-page wrapping.
- **`security/SecurityConfig.java`**: The central security hub. Configures authentication, role-based path protection, and password encoding.
- **`security/CustomUserDetailsService.java`**: Custom logic to fetch user roles and credentials from the MySQL database.

#### **Entities (The Data Layer)**
- **`entity/BaseEntity.java`**: Base class for JPA entities providing automatic timestamping.
- **`entity/User.java`**: User accounts with Role support and Brand/Dealership links.
- **`entity/Brand.java`**: Manufacturer entities (e.g., Toyota, Ferrari).
- **`entity/Car.java`**: Vehicle models with pricing and specification data.
- **`entity/Dealership.java`**: Physical dealership locations.
- **`entity/Appointment.java`**: Customer transaction records and status tracking.
- **`entity/Inventory.java`**: Stock level tracking per car and dealership.
- **`entity/BuyRequest.java`**: Formal purchase and finance request tracking.
- **`entity/FinanceDetails.java`**: Specific EMI, loan, and tenure data.
- **`entity/Media.java` / `CarMedia.java`**: Management of vehicle images and gallery assets.

#### **Services (The Logic Layer)**
- **`service/AdminService.java`**: Management of high-level system data (brands, cars, users).
- **`service/AppointmentService.java`**: Manages the sales lifecycle and automated inventory decrement logic.
- **`service/AuditService.java`**: Tracks system activities and status changes for accountability.
- **`service/BrandService.java`**: Logic for managing automotive brands and their dealership associations.
- **`service/BuyRequestService.java`**: Processes formal car purchase requests.
- **`service/CarService.java`**: Handles the fleet catalog and advanced search engine logic.
- **`service/DealershipService.java`**: Operations management for specific dealership outlets.
- **`service/DistributionService.java`**: Logic for moving stock between brands and dealerships.
- **`service/FinanceService.java`**: Calculates financial metrics, revenue, and dealership leaderboards.
- **`service/MediaService.java`**: File management and vehicle image processing.
- **`service/UserService.java`**: User onboarding and profile management.

#### **Controllers (The Web Layer)**
- **`controller/HomeController.java`**: Root home page and global ecosystem statistics.
- **`controller/CustomerController.java`**: Full customer journey (browse, search, book).
- **`controller/DealershipController.java`**: Manager-level operations and inventory approvals.
- **`controller/FinanceController.java`**: Adaptive dashboards for finance executives.
- **`controller/CSEController.java`**: Customer service status update panel.
- **`controller/AdminController.java`**: Master admin management console.
- **`controller/AuthController.java`**: Registration and authentication flows.
- **`controller/BrandController.java`**: Brand executive management dashboard.

### **3. Resources & Frontend (`src/main/resources`)**

#### **Configuration & Assets**
- **`application.properties`**: Centralized configuration for database connections, logging, and security settings.
- **`static/`**: Directory for static assets (images, global CSS, JavaScript).

#### **Thymeleaf Templates**
- **`index.html`**: The high-impact global landing page.
- **`common/layout.html`**: The master wrapper containing the glassmorphic design system and navbar.
- **`auth/login.html` & `auth/signup.html`**: Secure entry points for users.
- **`customer/browse.html`**: Searchable vehicle fleet panel.
- **`customer/car-details.html`**: Detailed vehicle view with gallery and live stock info.
- **`customer/appointments.html`**: Customer's active and historical visit list.
- **`customer/dashboard.html`**: Personalized customer profile hub.
- **`finance/dashboard.html`**: Financial intelligence board with Brand/Dealership context.
- **`cse/dashboard.html`**: CSE board for updating vehicle request statuses.
- **`dealership/appointments.html`**: Manager's queue for approving sales and stock updates.
- **`dealership/dashboard.html`**: Local operations overview for dealership managers.
- **`dealership/distribution.html`**: Stock allocation and distribution management interface.
- **`brand/dashboard.html`**: Executive view for brand performance and dealership monitoring.
- **`admin/dashboard.html`**: Master control panel for system-wide configuration.

---

## 🚀 Getting Started

### **1. Database Setup**
Import the `db.sql` file into your MySQL instance. It contains the schema and seed data for brands, cars, and dealerships.

### **2. Configuration**
Update `src/main/resources/application.properties` with your MySQL credentials:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/autonova
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

### **3. Running the App**
Use the provided Maven wrapper:
```bash
./mvnw spring-boot:run
```

---

## 🎨 Design Philosophy
AutoNova follows a **"Luxury Modern"** aesthetic:
- **Glassmorphism**: Heavy use of semi-transparent layers and backdrop blurs.
- **Typography**: Uses the `Outfit` font for a sleek, contemporary feel.
- **Responsive Layouts**: Designed to look premium on everything from mobile screens to ultra-wide monitors.

---
*© 2026 AutoNova Ecosystem. Built for Excellence.*

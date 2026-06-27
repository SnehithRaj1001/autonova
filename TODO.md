# AutoNova – todo.md (AI Agent Execution)

---

## CONTEXT

* Project: AutoNova (Car Dealership Management System)
* Architecture: Monolithic Spring Boot (MVC) with Thymeleaf
* Backend + Frontend: Spring Boot (no separate frontend framework)
* Database: MySQL
* Media Storage: Cloudinary (store only URLs + metadata)
* Authentication: Spring Security (session-based)
* Java Version: 21
* Spring Boot: 3.5.x

---

## SYSTEM ROLES

* MASTER_ADMIN → Full system control
* BRAND → Manages cars
* MANAGER → Manages dealership operations
* CUSTOMER_SERVICE_EXECUTIVE (CSE) → Handles customers
* FINANCE_EXECUTIVE → Approves buy requests
* CUSTOMER → End user

---

## CORE MODULES

* Authentication & Authorization
* Admin Management
* Brand Management
* Dealership Management
* Inventory Management
* Appointment System
* Customer Management
* Buy Request System
* Finance Module
* Media Handling (Cloudinary)
* Analytics & Reporting

---

## STATUS FLOWS (STRICT)

Appointment:

* REQUESTED → ASSIGNED → COMPLETED → CONVERTED

Buy Request:

* PENDING → APPROVED → REJECTED → COMPLETED

Inventory:

* AVAILABLE → RESERVED → SOLD

---

## EXECUTION RULES

* Follow phases strictly in order
* Do NOT skip dependencies
* Complete each phase fully before next
* Use Controller → Service → Repository pattern
* Validate all inputs
* Maintain clean separation of concerns

---

## PHASE 0: PROJECT SETUP

* [x] Import project into IDE
* [x] Resolve Maven dependencies
* [x] Run application
* [x] Verify server starts (port 8080)
* [x] Fix startup errors

---

## PHASE 1: CONFIGURATION

* [x] Configure MySQL in `application.properties`
* [x] Set `spring.jpa.hibernate.ddl-auto=update`
* [x] Enable SQL logging
* [x] Verify DB connection

---

## PHASE 2: PACKAGE STRUCTURE

* [x] Create packages:

  * [x] config
  * [x] controller
  * [x] service
  * [x] repository
  * [x] entity
  * [x] dto
  * [x] security
  * [x] enums
  * [x] exception
  * [x] util

---

## PHASE 3: ENUMS

* [x] Create Role enum
* [x] Create AppointmentStatus enum
* [x] Create BuyRequestStatus enum
* [x] Create InventoryStatus enum

---

## PHASE 4: BASE ENTITY

* [x] Create BaseEntity
* [x] Add id, createdAt, updatedAt
* [x] Add JPA annotations

---

## PHASE 5: ENTITY CREATION

* [x] Create User entity
* [x] Create Brand entity
* [x] Create Dealership entity
* [x] Create Car entity
* [x] Create Inventory entity
* [x] Create Appointment entity
* [x] Create BuyRequest entity
* [x] Create FinanceDetails entity
* [x] Create Media entity
* [x] Create CarMedia entity
* [x] Create DealershipCarRequest entity
* [x] Create BrandCarOffer entity
* [x] Create AuditLog entity

---

## PHASE 6: RELATIONSHIPS

* [x] Map User → Dealership
* [x] Map Brand → Cars
* [x] Map Dealership → Inventory
* [x] Map Dealership → Employees
* [x] Map Appointment relations
* [x] Map BuyRequest relations
* [x] Map Media relations

---

## PHASE 7: REPOSITORIES

* [x] Create repositories for all entities
* [x] Add:

  * [x] findByEmail
  * [x] findByRole
  * [x] findByDealership
  * [x] findByStatus

---

## PHASE 8: SECURITY CONFIG

* [x] Create SecurityConfig
* [x] Disable CSRF (temporary)
* [x] Allow `/login`, `/signup`
* [x] Secure all endpoints
* [x] Configure session management

---

## PHASE 9: AUTHENTICATION

* [x] Implement UserDetailsService
* [x] Configure password encoder (BCrypt)
* [x] Create login page
* [x] Create signup page
* [x] Implement signup logic
* [x] Configure role-based redirect after login

---

## PHASE 10: THYMELEAF SETUP

* [x] Create template folders:

  * [x] admin
  * [x] brand
  * [x] dealership
  * [x] employee
  * [x] customer
  * [x] common
* [x] Create base layout
* [x] Implement header, sidebar, footer
* [x] Setup role-based UI rendering

---

## PHASE 11: ADMIN MODULE

* [x] Create admin dashboard
* [x] Implement brand management
* [x] Implement dealership creation
* [x] Implement dealership approval
* [x] Implement employee creation (Manager, Finance)
* [x] Assign employees to dealership

---

## PHASE 12: BRAND MODULE

* [x] Implement car creation
* [x] Implement car update
* [x] Implement send car to dealership
* [x] Handle dealership requests

---

## PHASE 13: DEALERSHIP MODULE

* [x] Create dealership dashboard
* [x] Implement inventory view
* [x] Implement car approval/rejection
* [x] Implement car request to brand
* [x] Assign CSE to appointments

---

## PHASE 14: INVENTORY SYSTEM

* [x] Maintain stock count
* [x] Update status (AVAILABLE/RESERVED/SOLD)
* [x] Prevent overselling

---

## PHASE 15: APPOINTMENT SYSTEM

* [x] Implement appointment booking
* [x] Assign CSE
* [x] Update status flow:

  * [x] REQUESTED → ASSIGNED → COMPLETED → CONVERTED

---

## PHASE 16: CUSTOMER MODULE

* [x] Create customer dashboard
* [x] Implement car browsing
* [x] Add filters
* [x] Implement appointment booking UI
* [x] Implement buy request submission

---

## PHASE 17: BUY REQUEST FLOW

* [x] Store buy request
* [x] Link customer, dealership, car
* [x] Implement status flow:

  * [x] PENDING → APPROVED → REJECTED → COMPLETED

---

## PHASE 18: FINANCE MODULE

* [x] View pending requests
* [x] Approve/reject requests
* [x] Calculate EMI
* [x] Store finance details

---

## PHASE 19: MANAGER MODULE

* [x] Create manager dashboard
* [x] Show sales stats
* [x] Show CSE performance
* [x] Track conversions

---

## PHASE 20: CSE MODULE

* [x] View assigned customers
* [x] Update interaction notes
* [x] Update appointment status

---

## PHASE 21: MEDIA (CLOUDINARY)

* [x] Integrate Cloudinary SDK
* [x] Configure API keys
* [x] Implement image upload service
* [x] Store public_id + URL in DB
* [x] Link images to cars
* [x] Set primary image flag

---

## PHASE 22: VALIDATION

* [x] Add validation annotations
* [x] Validate all inputs
* [x] Show errors in UI

---

## PHASE 23: EXCEPTION HANDLING

* [x] Create global exception handler
* [x] Handle:

  * [x] Resource not found
  * [x] Unauthorized access
  * [x] Duplicate entries

---

## PHASE 24: LOGGING

* [x] Log user actions
* [x] Log transactions
* [x] Log errors

---

## PHASE 25: OPTIMIZATION

* [x] Add pagination
* [x] Optimize queries
* [x] Fix N+1 issues

---

## PHASE 26: SECURITY HARDENING

* [x] Enable CSRF
* [x] Restrict endpoints
* [x] Validate roles strictly

---

## PHASE 27: FINALIZATION

* [ ] Clean code
* [ ] Remove unused files
* [ ] Refactor services

---

## PHASE 28: PRE-DEPLOYMENT

* [ ] Disable DevTools
* [ ] Update DB configs
* [ ] Set logging levels
* [ ] Test all modules

---

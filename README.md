# 🚗 Parking Pro Management

Parking Pro Management is a Spring Boot web application for managing a small parking lot. It provides a clean Thymeleaf dashboard where users can park vehicles, view available and occupied slots, and release slots when vehicles leave.

---

## 🚀 Features

- Dashboard view for all parking slots  
- Automatic initialization of 10 parking slots on first startup  
- Park a vehicle with owner name and plate number  
- Automatically assigns the first available parking slot  
- Release an occupied slot  
- MySQL-backed persistence using Spring Data JPA  
- Responsive Thymeleaf user interface  

---

## 🛠️ Tech Stack

- Java 17  
- Spring Boot 3.2.0  
- Spring MVC  
- Spring Data JPA  
- Thymeleaf  
- MySQL  
- Maven  

---

## 🏗️ Project Structure

```text
src/main/java/parking/example/parking
+-- controller
|   +-- ParkingController.java
+-- model
|   +-- ParkingSlot.java
|   +-- Vehicle.java
+-- repository
|   +-- ParkingSlotRepository.java
|   +-- VehicleRepository.java
+-- service
|   +-- ParkingService.java
+-- ParkingApplication.java

src/main/resources
+-- application.properties
+-- templates
    +-- index.html
```

---

## ▶️ Getting Started

### Prerequisites

- Java 17 or later  
- MySQL Server  
- Maven (or Maven Wrapper)  

---

### Installation

Clone the repository:

```bash
git clone https://github.com/your-username/parking-pro-management.git
cd parking-pro-management
```

---

### Database Setup

Create database:

```sql
CREATE DATABASE parking_db;
```

Update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/parking_db
spring.datasource.username=root
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### Run the Application

Linux / Mac:

```bash
./mvnw spring-boot:run
```

Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

---

### Access Application

```
http://localhost:8080
```

---

## ⚙️ How It Works

- On startup, the application creates 10 parking slots if none exist  
- Dashboard shows available and occupied slots  
- Vehicles are assigned to the first available slot  
- Releasing a slot removes the vehicle and frees the slot  

---

## 🔗 Endpoints

| Method | Endpoint | Description |
|--------|---------|-------------|
| GET    | `/` | Dashboard |
| POST   | `/park` | Park vehicle |
| POST   | `/remove/{id}` | Release slot |

---

## 🧪 Testing

```bash
./mvnw test
```

Windows:

```powershell
.\mvnw.cmd test
```

---

## 🚀 Future Improvements

- Duplicate plate validation  
- UI success/error messages  
- Authentication system  
- Configurable slot count  
- Search & filter vehicles  

---

## 📜 License

No license specified yet.

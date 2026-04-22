# Hospital Management System (HMS) - Backend

A comprehensive Hospital Management System built with Spring Boot microservices architecture using Java 21.

## 🏗️ Architecture

This project follows a microservices architecture with the following services:

### Core Infrastructure
- **Discovery Service** (Port: 8761) - Eureka Server for service discovery
- **Gateway Service** (Port: 8080) - API Gateway with circuit breaker and routing
- **Common Service** - Shared utilities, exceptions, and common DTOs

### Business Services
- **Patient Service** (Port: 8081) - Patient management and registration
- **Staff Service** (Port: 8082) - Staff, doctors, and professional details management
- **OPD Service** (Port: 8083) - Outpatient Department management
- **IPD Service** (Port: 8084) - Inpatient Department management
- **Billing Service** (Port: 8085) - Billing and invoice management
- **Reception Service** (Port: 8086) - Reception and front desk operations
- **Notification Service** (Port: 8087) - Notifications and alerts management
- **IT Service** (Port: 8088) - IT operations and system management

## 🚀 Quick Start

### Prerequisites
- Java 21+
- Maven 3.8+
- PostgreSQL 14+
- Node.js (for frontend, if applicable)

### Database Setup
1. Create PostgreSQL database named `th_hms_db`
2. Run the SQL scripts from `DB Scripts/` directory
3. Update database credentials in `application.yml` files

### Running Services

1. **Start Discovery Service**
   ```bash
   cd discovery-service
   mvn spring-boot:run
   ```

2. **Start Gateway Service**
   ```bash
   cd gateway-service
   mvn spring-boot:run
   ```

3. **Start Business Services** (in any order)
   ```bash
   cd patient-service
   mvn spring-boot:run
   
   cd staff-service
   mvn spring-boot:run
   
   # ... and so on for other services
   ```

## 📚 API Documentation

Each service provides Swagger/OpenAPI documentation:

- **Gateway**: http://localhost:8080/swagger-ui.html
- **Patient Service**: http://localhost:8081/swagger-ui.html
- **Staff Service**: http://localhost:8082/swagger-ui.html
- **OPD Service**: http://localhost:8083/swagger-ui.html
- **IPD Service**: http://localhost:8084/swagger-ui.html
- **Billing Service**: http://localhost:8085/swagger-ui.html

## 🗄️ Database Schema

The system uses the following main entities:

### Core Tables
- `patient_details` - Patient information and demographics
- `staff_details` - Staff and employee information
- `staff_professional_details` - Professional qualifications and details

### Medical Operations
- `opd_receipt_details` - Outpatient billing and receipts
- `ipd_admission_details` - Inpatient admissions and discharges
- `bed_details` - Bed management and status
- `ward_details` - Ward information and management

### Support Tables
- `department` - Hospital departments
- `doctor_charge_details` - Doctor consultation charges
- `bed_charges` - Bed pricing and charges
- `registration_fee_config` - Patient registration fees

## 🔧 Technology Stack

- **Java 21** - Latest Java LTS version
- **Spring Boot 3.2.5** - Modern Spring framework
- **Spring Cloud 2023.0.1** - Microservices support
- **PostgreSQL** - Primary database
- **Eureka Server** - Service discovery
- **Spring Cloud Gateway** - API Gateway
- **Swagger/OpenAPI 3** - API documentation
- **MapStruct** - Entity-DTO mapping
- **Lombok** - Code generation
- **Maven** - Build and dependency management

## 🌐 Service Communication

### Gateway Routes
- `/api/patients/**` → Patient Service
- `/api/staff/**` → Staff Service
- `/api/opd/**` → OPD Service
- `/api/ipd/**` → IPD Service
- `/api/billing/**` → Billing Service
- `/api/reception/**` → Reception Service
- `/api/notifications/**` → Notification Service
- `/api/it/**` → IT Service

### Service Discovery
All services register with Eureka Server at `http://localhost:8761`

## 🔒 Security

- JWT-based authentication (implemented in Staff Service)
- Role-based access control
- Global exception handling across all services

## 📊 Features

### Patient Management
- Patient registration and profile management
- UHID (Unique Hospital ID) generation
- Search by name, phone, email
- Medical history tracking

### Staff Management
- Staff registration and professional details
- Role and department assignment
- Doctor specialisation management
- Professional qualification tracking

### OPD Operations
- Patient consultation management
- Receipt generation and billing
- Token system for patient queue
- Payment status tracking

### IPD Operations
- Patient admission and discharge
- Bed and ward management
- Admission status tracking
- Doctor assignment

### Billing
- Automated billing calculations
- Multiple payment modes
- Discount and tax management
- Invoice generation

## 🔧 Development

### Building the Project
```bash
mvn clean install
```

### Running Tests
```bash
mvn test
```

### Code Quality
- MapStruct for type-safe mapping
- Comprehensive validation
- Global exception handling
- Swagger documentation
- Logging configuration

## 📝 Configuration

### Environment Variables
- `DB_URL` - Database connection URL
- `DB_USERNAME` - Database username
- `DB_PASSWORD` - Database password

### Service Ports
- Discovery: 8761
- Gateway: 8080
- Patient: 8081
- Staff: 8082
- OPD: 8083
- IPD: 8084
- Billing: 8085
- Reception: 8086
- Notification: 8087
- IT: 8088

## 🚀 Deployment

### Docker Deployment
```bash
# Build all services
mvn clean package

# Run with Docker Compose
docker-compose up -d
```

### Production Considerations
- Configure external database
- Set up load balancer for gateway
- Configure service monitoring
- Set up centralized logging

## 📈 Monitoring

### Health Checks
- Actuator endpoints enabled
- Service health monitoring
- Eureka service registration status

### Logging
- Structured logging with file output
- Service-specific log files in `logs/` directory
- Configurable log levels

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License.

## 📞 Support

For support and queries:
- Email: support@hms.com
- Documentation: Available in Swagger UI for each service

---

**Note**: This is a comprehensive HMS backend system designed for scalability and maintainability using modern microservices architecture.

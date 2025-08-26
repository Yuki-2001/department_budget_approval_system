# Budget Approval System

A Grails-based application to manage department budget requests, approvals, and rejections.  
It supports role-based access, audit logging, and validation rules for budget requests.

---

## Project Details

- **Project Name:** Budget Approval System  
- **Grails Version:** 6.2.3  
- **JVM Version:** 17.0.14  
- **Database:** MySQL 8.0  
- **Default Port:** 8080  

---

## Prerequisites

Before running the project, ensure you have the following installed:

- **Java 17 JDK**  
- **Grails 6.2.3**  
- **MySQL 8.0**  
- **Gradle** (optional, Grails uses embedded wrapper)  
- **Postman** (for API testing)  

---

## Setup Instructions

1. **Clone the repository**
```
git clone <repository-url>
cd department_budget_approval_system
```

2. **Import Database**
Navigate to the setup folder.
Import the provided MySQL backup file into your MySQL instance.

3. **Configure Database Connection**
Open grails-app/conf/application.yml (or DataSource.groovy) and update the datasource settings:
```
dataSource:
  username: <your-db-username>
  password: <your-db-password>
  dbCreate: update
  url: jdbc:mysql://localhost:3306/<your-db-name>?useSSL=false&serverTimezone=UTC
```

4. **Set Application Port (Optional)**
By default, the app runs on 8080. To change it, edit application.yml:
```
server:
  port: 8080
```

5. **Run the Application**
```
./gradlew bootRun
```
The application will start at http://localhost:8080


## Roles and Access Control

MANAGER: Can approve/reject budget requests.
USER: Can raise budget requests.

Certain endpoints are restricted to MANAGER role.

| Method | URL                                        | Description                         | Role         |
| ------ | ------------------------------------------ | ----------------------------------- | ------------ |
| Post   | `/api/login`                               | To Get JWT token to Authenticate Api| MANAGER/USER |
| GET    | `/api/budget-request/pending`              | List all pending budget requests    | MANAGER      |
| PUT    | `/api/budget-request/{id}/approve`         | Approve a budget request            | MANAGER      |
| PUT    | `/api/budget-request/{id}/reject`          | Reject a budget request             | MANAGER      |
| POST   | `/api/budget-request`                      | Create a new budget request         | MANAGER/USER |
| GET    | `/api/audit-logs?entityType=BudgetRequest` | List audit logs for budget requests | MANAGER/USER |

For Request Refer Postman Collection in set_up folder

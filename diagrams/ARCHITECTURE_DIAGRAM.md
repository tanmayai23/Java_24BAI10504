# System Architecture - Student Management System

## Architecture Diagram

```
+============================================================================+
|                         PRESENTATION LAYER                                  |
+============================================================================+
|                                                                            |
|                           +------------------+                             |
|                           |   ConsoleUI      |                             |
|                           |  - User Interface |                            |
|                           |  - Menu Display   |                            |
|                           |  - Input Handling |                            |
|                           +------------------+                             |
|                                    |                                       |
+====================================|========================================+
                                     |
                                     | calls
                                     v
+============================================================================+
|                          SERVICE LAYER (Business Logic)                    |
+============================================================================+
|                                                                            |
|  +------------------+  +------------------+  +------------------+          |
|  | StudentService   |  |  CourseService   |  |AttendanceService |          |
|  |                  |  |                  |  |                  |          |
|  | - Validation     |  | - Validation     |  | - Validation     |          |
|  | - Business Rules |  | - Business Rules |  | - Business Rules |          |
|  | - Enrollment     |  | - Capacity Mgmt  |  | - % Calculation  |          |
|  +------------------+  +------------------+  +------------------+          |
|           |                     |                      |                   |
+===========|=====================|======================|====================+
            |                     |                      |
            |          uses       |          uses        |         uses
            v                     v                      v
+============================================================================+
|                     DATA ACCESS LAYER (DAO)                                |
+============================================================================+
|                                                                            |
|  +------------------+  +------------------+  +------------------+          |
|  |   StudentDAO     |  |    CourseDAO     |  |  AttendanceDAO   |          |
|  |                  |  |                  |  |                  |          |
|  | - CRUD Ops       |  | - CRUD Ops       |  | - CRUD Ops       |          |
|  | - Search         |  | - Search         |  | - Filtering      |          |
|  | - Filter         |  | - Filter         |  | - Aggregation    |          |
|  +------------------+  +------------------+  +------------------+          |
|           |                     |                      |                   |
+===========|=====================|======================|====================+
            |                     |                      |
            |     manages         |      manages         |      manages
            v                     v                      v
+============================================================================+
|                       DATA STORAGE LAYER                                   |
+============================================================================+
|                                                                            |
|  +-----------------+  +-----------------+  +----------------------+        |
|  | Map<String,     |  | Map<String,     |  | List<Attendance>     |        |
|  |     Student>    |  |     Course>     |  |                      |        |
|  |                 |  |                 |  |                      |        |
|  | In-Memory       |  | In-Memory       |  | In-Memory            |        |
|  | HashMap         |  | HashMap         |  | ArrayList            |        |
|  +-----------------+  +-----------------+  +----------------------+        |
|                                                                            |
+============================================================================+


+============================================================================+
|                          DOMAIN MODEL LAYER                                |
+============================================================================+
|                                                                            |
|  +------------------+  +------------------+  +------------------+          |
|  |     Student      |  |      Course      |  |   Attendance     |          |
|  |                  |  |                  |  |                  |          |
|  | - studentId      |  | - courseCode     |  | - studentId      |          |
|  | - name           |  | - courseName     |  | - courseCode     |          |
|  | - email          |  | - credits        |  | - date           |          |
|  | - phone          |  | - faculty        |  | - isPresent      |          |
|  | - department     |  | - maxCapacity    |  | - remarks        |          |
|  | - semester       |  | - enrolledCount  |  +------------------+          |
|  | - cgpa           |  +------------------+                                |
|  | - enrolledCourses|                                                      |
|  +------------------+                                                      |
|                                                                            |
+============================================================================+


+============================================================================+
|                          UTILITY LAYER                                     |
+============================================================================+
|                                                                            |
|  +------------------+                  +------------------+                |
|  | ValidationUtil   |                  |   DataSeeder     |                |
|  |                  |                  |                  |                |
|  | - isValidEmail() |                  | - seedData()     |                |
|  | - isValidPhone() |                  | - seedCourses()  |                |
|  | - isValidStudentId|                 | - seedStudents() |                |
|  | - isValidCourseCode|                +------------------+                |
|  +------------------+                                                      |
|                                                                            |
+============================================================================+
```

## Layered Architecture Pattern

### 1. Presentation Layer (UI Layer)
**Purpose**: Handle user interaction and display
**Components**: ConsoleUI
**Responsibilities**:
- Display menus and prompts
- Accept user input
- Format output for display
- Handle navigation flow
- Delegate business logic to Service layer

### 2. Service Layer (Business Logic Layer)
**Purpose**: Implement business rules and validation
**Components**: StudentService, CourseService, AttendanceService
**Responsibilities**:
- Input validation using ValidationUtil
- Business rule enforcement
- Transaction coordination
- Exception handling
- Delegate data operations to DAO layer

**Key Business Rules**:
- Email and phone validation
- Semester range (1-8)
- CGPA range (0.0-10.0)
- Course capacity management
- Enrollment constraints
- Attendance percentage calculation

### 3. Data Access Layer (DAO Layer)
**Purpose**: Abstract data access operations
**Components**: StudentDAO, CourseDAO, AttendanceDAO
**Responsibilities**:
- CRUD operations
- Data retrieval and filtering
- Search operations
- Data structure management
- Isolate data access logic from business logic

**Design Pattern**: DAO Pattern
- Provides abstraction
- Enables easy migration to database in future
- Separates concerns

### 4. Data Storage Layer
**Purpose**: Store and manage data
**Components**: In-memory collections (HashMap, ArrayList)
**Current Implementation**:
- HashMap<String, Student> for students (key: studentId)
- HashMap<String, Course> for courses (key: courseCode)
- ArrayList<Attendance> for attendance records

**Future Enhancement**:
- Can be replaced with JDBC + MySQL
- Minimal changes required in DAO layer only

### 5. Domain Model Layer
**Purpose**: Represent business entities
**Components**: Student, Course, Attendance
**Responsibilities**:
- Encapsulate entity data
- Provide getters/setters
- Implement entity-specific behaviors
- Maintain data integrity

### 6. Utility Layer
**Purpose**: Provide cross-cutting concerns and helpers
**Components**: ValidationUtil, DataSeeder
**Responsibilities**:
- Common validation functions
- Data initialization
- Helper methods
- Reusable utilities

## Data Flow

### Request Flow (Top to Bottom)
```
User Input → ConsoleUI → Service Layer → DAO Layer → Data Storage
```

### Response Flow (Bottom to Top)
```
Data Storage → DAO Layer → Service Layer → ConsoleUI → User Output
```

## Architecture Characteristics

### 1. Separation of Concerns
Each layer has distinct responsibility:
- UI handles presentation
- Service handles business logic
- DAO handles data access
- Model represents entities

### 2. Loose Coupling
- Layers communicate through interfaces/methods
- Changes in one layer minimally affect others
- Dependencies flow downward only

### 3. High Cohesion
- Related functionality grouped together
- Each class has single, well-defined purpose
- Methods within classes serve common goal

### 4. Testability
- Each layer can be tested independently
- Service layer can be tested with mock DAOs
- DAO layer can be tested with test data

### 5. Maintainability
- Clear structure makes code easy to understand
- Modular design allows isolated changes
- Well-organized package structure

### 6. Scalability
- Easy to add new features
- Can migrate to database without major refactoring
- Can add new services as needed

## Design Principles Applied

### SOLID Principles

**Single Responsibility Principle (SRP)**
- Each class has one reason to change
- StudentDAO only handles student data operations
- ValidationUtil only handles validation

**Open/Closed Principle (OCP)**
- Classes open for extension, closed for modification
- Can add new features without changing existing code

**Dependency Inversion Principle (DIP)**
- High-level modules (Services) don't depend on low-level modules (DAO)
- Both depend on abstractions (method contracts)

### Additional Principles

**DRY (Don't Repeat Yourself)**
- Validation logic centralized in ValidationUtil
- Common operations in base classes

**KISS (Keep It Simple, Stupid)**
- Simple, straightforward design
- No unnecessary complexity
- Clear naming conventions

## Component Interaction

### Initialization Flow
```
Main
  ├─> Creates StudentDAO
  ├─> Creates CourseDAO
  ├─> Creates AttendanceDAO
  ├─> Seeds initial data (DataSeeder)
  ├─> Creates StudentService (injects DAOs)
  ├─> Creates CourseService (injects DAO)
  ├─> Creates AttendanceService (injects DAOs)
  ├─> Creates ConsoleUI (injects Services)
  └─> Starts ConsoleUI
```

### Request Processing Flow
```
1. User enters command in ConsoleUI
2. ConsoleUI collects required inputs
3. ConsoleUI calls appropriate Service method
4. Service validates inputs (using ValidationUtil)
5. Service calls DAO method(s)
6. DAO performs operation on data structures
7. DAO returns result to Service
8. Service processes result (if needed)
9. Service returns to ConsoleUI
10. ConsoleUI displays result to User
```

## Error Handling Strategy

### Layer-wise Error Handling

**UI Layer (ConsoleUI)**
- Try-catch blocks around service calls
- Display user-friendly error messages
- Allow retry on errors
- Handle invalid input gracefully

**Service Layer**
- Validate all inputs
- Throw meaningful exceptions
- Use custom exception messages
- Coordinate exception handling

**DAO Layer**
- Return null for not-found cases
- Return boolean for operation success
- No business logic exceptions

### Error Propagation
```
DAO Layer: Returns null/false
     ↓
Service Layer: Throws Exception with message
     ↓
UI Layer: Catches Exception & displays message
     ↓
User: Sees error and can retry
```

## Security Considerations

### Input Validation
- All inputs validated at Service layer
- Regex patterns for email, phone
- Range checks for numeric inputs
- Null and empty checks

### Data Integrity
- Unique constraints (studentId, courseCode)
- Referential integrity (enrollment checks)
- Capacity constraints (course enrollment)
- Business rule enforcement

## Performance Characteristics

### Strengths
- In-memory operations are fast
- HashMap provides O(1) lookup
- No network/disk latency

### Limitations
- Data lost on application termination
- Limited by available RAM
- No concurrent access support
- Single-user system

## Future Architecture Enhancements

### Database Integration
```
Current: DAO → In-Memory Collections
Future:  DAO → JDBC → MySQL Database
```
Only DAO layer changes needed!

### Multi-tier Architecture
```
Presentation Tier: Web UI (HTML/CSS/JS)
Application Tier: REST API (Spring Boot)
Data Tier: MySQL Database
```

### Microservices (Advanced)
```
Student Service (Port 8081)
Course Service (Port 8082)
Attendance Service (Port 8083)
API Gateway (Port 8080)
```

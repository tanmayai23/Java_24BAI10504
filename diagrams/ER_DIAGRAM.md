# Entity-Relationship Diagram - Student Management System

## ER Diagram (Text Representation)

```
+------------------+                +------------------+
|     STUDENT      |                |      COURSE      |
+------------------+                +------------------+
| PK: studentId    |                | PK: courseCode   |
|     name         |                |     courseName   |
|     email        |                |     credits      |
|     phone        |                |     faculty      |
|     department   |                |     maxCapacity  |
|     semester     |                |     enrolledCount|
|     cgpa         |                +------------------+
+------------------+                         |
         |                                   |
         |                                   |
         |         +------------------+      |
         |         |   ENROLLMENT     |      |
         +---------|(Relationship)    |------+
                   +------------------+
                   | FK: studentId    |
                   | FK: courseCode   |
                   | enrollmentDate   |
                   +------------------+
                            |
                            |
         +------------------+------------------+
         |                                     |
+------------------+                +------------------+
|     STUDENT      |                |      COURSE      |
+------------------+                +------------------+
         |                                     |
         |         +------------------+        |
         |         |   ATTENDANCE     |        |
         +---------|(Relationship)    |--------+
                   +------------------+
                   | FK: studentId    |
                   | FK: courseCode   |
                   |     date         |
                   |     isPresent    |
                   |     remarks      |
                   +------------------+
```

## Detailed ER Model

### Entities

#### 1. STUDENT
**Description**: Represents a student enrolled in the institution
**Attributes**:
- **studentId** (PK): Unique identifier, VARCHAR(10)
- **name**: Student's full name, VARCHAR(100), NOT NULL
- **email**: Email address, VARCHAR(100), UNIQUE, NOT NULL
- **phone**: Contact number, VARCHAR(10), NOT NULL
- **department**: Academic department, VARCHAR(50), NOT NULL
- **semester**: Current semester, INTEGER (1-8), NOT NULL
- **cgpa**: Cumulative GPA, DECIMAL(3,2) (0.00-10.00), NOT NULL

**Constraints**:
- PRIMARY KEY: studentId
- UNIQUE: email
- CHECK: semester BETWEEN 1 AND 8
- CHECK: cgpa BETWEEN 0.00 AND 10.00
- CHECK: email LIKE '%@%.%'
- CHECK: phone LIKE '[6-9][0-9]{9}'

#### 2. COURSE
**Description**: Represents an academic course offered
**Attributes**:
- **courseCode** (PK): Unique course identifier, VARCHAR(6)
- **courseName**: Course name, VARCHAR(100), NOT NULL
- **credits**: Credit hours, INTEGER (1-6), NOT NULL
- **faculty**: Instructor name, VARCHAR(100), NOT NULL
- **maxCapacity**: Maximum enrollment, INTEGER, NOT NULL
- **enrolledCount**: Current enrollment count, INTEGER, DEFAULT 0

**Constraints**:
- PRIMARY KEY: courseCode
- CHECK: credits BETWEEN 1 AND 6
- CHECK: maxCapacity > 0
- CHECK: enrolledCount >= 0
- CHECK: enrolledCount <= maxCapacity
- CHECK: courseCode LIKE '[A-Z]{3}[0-9]{3}'

#### 3. ATTENDANCE
**Description**: Records daily attendance for students in courses
**Attributes**:
- **attendanceId** (PK): Auto-generated ID, INTEGER
- **studentId** (FK): Reference to Student, VARCHAR(10), NOT NULL
- **courseCode** (FK): Reference to Course, VARCHAR(6), NOT NULL
- **date**: Attendance date, DATE, NOT NULL
- **isPresent**: Present/Absent flag, BOOLEAN, NOT NULL
- **remarks**: Optional notes, VARCHAR(200)

**Constraints**:
- PRIMARY KEY: attendanceId
- FOREIGN KEY: studentId REFERENCES Student(studentId)
- FOREIGN KEY: courseCode REFERENCES Course(courseCode)
- UNIQUE: (studentId, courseCode, date)

### Relationships

#### 1. ENROLLMENT (Student - Course)
**Type**: Many-to-Many
**Description**: Students can enroll in multiple courses, and courses can have multiple students

**Relationship Attributes** (if implemented as separate table):
- studentId (FK)
- courseCode (FK)
- enrollmentDate (DATE)
- status (ENUM: 'Active', 'Dropped')

**Business Rules**:
- A student can enroll in multiple courses
- A course can have multiple students (up to maxCapacity)
- Enrollment requires checking course capacity
- Student cannot enroll in same course twice

**Cardinality**: M:N (Many-to-Many)

#### 2. ATTENDS (Student - Course through Attendance)
**Type**: Many-to-Many (through Attendance entity)
**Description**: Students attend courses, tracked through attendance records

**Business Rules**:
- One attendance record per student per course per day
- Attendance can only be marked for enrolled students
- Historical attendance cannot be deleted (for audit)

**Cardinality**: M:N (Many-to-Many)

## ER Diagram with Cardinality

```
                    enrolls in
    STUDENT   -------------------- COURSE
      (M)                           (N)
      |                              |
      | 1                            | 1
      |                              |
      |         has                  |
      +------------|------------------+
                   |
                   | M
                   |
              ATTENDANCE
                 (P)
```

## Relational Schema

### Converted to Relational Tables

#### STUDENT Table
```sql
CREATE TABLE Student (
    studentId VARCHAR(10) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(10) NOT NULL,
    department VARCHAR(50) NOT NULL,
    semester INTEGER CHECK (semester BETWEEN 1 AND 8),
    cgpa DECIMAL(3,2) CHECK (cgpa BETWEEN 0.00 AND 10.00)
);
```

#### COURSE Table
```sql
CREATE TABLE Course (
    courseCode VARCHAR(6) PRIMARY KEY,
    courseName VARCHAR(100) NOT NULL,
    credits INTEGER CHECK (credits BETWEEN 1 AND 6),
    faculty VARCHAR(100) NOT NULL,
    maxCapacity INTEGER CHECK (maxCapacity > 0),
    enrolledCount INTEGER DEFAULT 0,
    CHECK (enrolledCount >= 0 AND enrolledCount <= maxCapacity)
);
```

#### ENROLLMENT Table (Junction Table)
```sql
CREATE TABLE Enrollment (
    enrollmentId INTEGER AUTO_INCREMENT PRIMARY KEY,
    studentId VARCHAR(10) NOT NULL,
    courseCode VARCHAR(6) NOT NULL,
    enrollmentDate DATE DEFAULT CURRENT_DATE,
    status ENUM('Active', 'Dropped') DEFAULT 'Active',
    FOREIGN KEY (studentId) REFERENCES Student(studentId) ON DELETE CASCADE,
    FOREIGN KEY (courseCode) REFERENCES Course(courseCode) ON DELETE CASCADE,
    UNIQUE(studentId, courseCode)
);
```

#### ATTENDANCE Table
```sql
CREATE TABLE Attendance (
    attendanceId INTEGER AUTO_INCREMENT PRIMARY KEY,
    studentId VARCHAR(10) NOT NULL,
    courseCode VARCHAR(6) NOT NULL,
    date DATE NOT NULL,
    isPresent BOOLEAN NOT NULL,
    remarks VARCHAR(200),
    FOREIGN KEY (studentId) REFERENCES Student(studentId) ON DELETE CASCADE,
    FOREIGN KEY (courseCode) REFERENCES Course(courseCode) ON DELETE CASCADE,
    UNIQUE(studentId, courseCode, date)
);
```

## Indexes for Performance

```sql
-- Speed up student searches by name
CREATE INDEX idx_student_name ON Student(name);

-- Speed up student filtering by department
CREATE INDEX idx_student_dept ON Student(department);

-- Speed up course searches by name
CREATE INDEX idx_course_name ON Course(courseName);

-- Speed up attendance queries by date
CREATE INDEX idx_attendance_date ON Attendance(date);

-- Composite index for attendance percentage calculation
CREATE INDEX idx_attendance_student_course ON Attendance(studentId, courseCode);
```

## Sample Queries

### Query 1: Get all students enrolled in a course
```sql
SELECT s.studentId, s.name, s.email, s.department
FROM Student s
JOIN Enrollment e ON s.studentId = e.studentId
WHERE e.courseCode = 'CSE101' AND e.status = 'Active';
```

### Query 2: Calculate attendance percentage
```sql
SELECT
    s.name,
    COUNT(*) as totalClasses,
    SUM(CASE WHEN a.isPresent = true THEN 1 ELSE 0 END) as attended,
    (SUM(CASE WHEN a.isPresent = true THEN 1 ELSE 0 END) * 100.0 / COUNT(*)) as percentage
FROM Student s
JOIN Attendance a ON s.studentId = a.studentId
WHERE s.studentId = 'VIT001' AND a.courseCode = 'CSE101'
GROUP BY s.studentId, s.name;
```

### Query 3: Find courses with available capacity
```sql
SELECT courseCode, courseName, faculty,
       (maxCapacity - enrolledCount) as availableSeats
FROM Course
WHERE enrolledCount < maxCapacity
ORDER BY availableSeats DESC;
```

### Query 4: Get students with low attendance
```sql
SELECT s.studentId, s.name, c.courseCode, c.courseName,
       (SUM(CASE WHEN a.isPresent = true THEN 1 ELSE 0 END) * 100.0 / COUNT(*)) as percentage
FROM Student s
JOIN Attendance a ON s.studentId = a.studentId
JOIN Course c ON a.courseCode = c.courseCode
GROUP BY s.studentId, s.name, c.courseCode, c.courseName
HAVING percentage < 75.0;
```

## Normalization

### Current Normal Form: 3NF (Third Normal Form)

**1NF (First Normal Form)**:
- All attributes contain atomic values
- No repeating groups
- Each table has a primary key

**2NF (Second Normal Form)**:
- Meets 1NF requirements
- No partial dependencies
- All non-key attributes fully dependent on primary key

**3NF (Third Normal Form)**:
- Meets 2NF requirements
- No transitive dependencies
- All attributes depend only on primary key

### Why 3NF is Sufficient
- Eliminates data redundancy
- Prevents update anomalies
- Maintains data integrity
- Good balance between normalization and performance

## Data Integrity Constraints

### Entity Integrity
- Every entity has a unique primary key
- Primary key cannot be NULL

### Referential Integrity
- Foreign keys reference valid primary keys
- Cascade on delete for dependent records
- Prevent orphaned records

### Domain Integrity
- Data types enforce valid values
- CHECK constraints validate ranges
- NOT NULL constraints prevent missing data

### Business Rules
- Students cannot enroll beyond course capacity
- Attendance date cannot be future date
- Enrollment count matches actual enrollments
- CGPA must be realistic (0-10 scale)

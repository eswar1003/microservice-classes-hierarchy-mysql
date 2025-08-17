# microservice-classes-hierarchy-mysql

Spring Boot (2.7.x, Java 8) microservice using **MySQL** + **Hibernate** to store flat rows, and an **O(n)** algorithm to build the nested hierarchy at read-time (no ORM relationships).
It also includes a custom method-level annotation `@LogMethodParam` to log parameters.

## Requirements
- Java 8
- Maven 3.6+
- MySQL running locally (or change JDBC URL for AWS RDS)

Create DB:
```sql
CREATE DATABASE microservice_classes_db;
```

Update credentials in `src/main/resources/application.yml` if needed.

## Run
```bash
mvn spring-boot:run
```

## REST Endpoints
- **POST** `/api/classes` – insert one row (logs params via @LogMethodParam)
- **GET** `/api/classes/{id}` – fetch by id
- **GET** `/api/classes/nested` – fetch full nested hierarchy

### Sample seed SQL (optional)
```sql
INSERT INTO classes (id, parent_id, name, color) VALUES
(1,0,'Warrior','red'),
(2,0,'Wizard','green'),
(3,0,'Priest','white'),
(4,0,'Rogue','yellow'),
(5,1,'Fighter','blue'),
(6,1,'Paladin','lightblue'),
(7,1,'Ranger','lightgreen'),
(8,2,'Mage','grey'),
(9,2,'Specialist wizard','lightgrey'),
(10,3,'Cleric','red'),
(11,3,'Druid','green'),
(12,3,'Priest of specific mythos','white'),
(13,4,'Thief','yellow'),
(14,4,'Bard','blue'),
(15,13,'Assassin','lightblue');
```

### cURL
```bash
curl -X POST http://localhost:8081/api/classes   -H "Content-Type: application/json"   -d '{"parentId":0,"name":"Wizard","color":"green"}'

curl http://localhost:8081/api/classes/1
curl http://localhost:8081/api/classes/nested
```

## Notes
- No `@OneToMany`/`@ManyToOne`. Relationships are built via code after fetching rows.
- Algorithm uses a HashMap of id→DTO and single pass to attach children to parents; roots are those with `parentId = 0`.

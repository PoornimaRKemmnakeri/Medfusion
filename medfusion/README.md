# MedFusion - Demo Fullstack Project

This is a demo full-stack Java (Spring Boot) project with static HTML/CSS/JS frontend for the MedFusion platform.

## Quick setup
1. Unzip the project and import into Eclipse: File -> Import -> Maven -> Existing Maven Projects.
2. Update `src/main/resources/application.properties` with your MySQL credentials.
3. Create the database and tables by running `dataset.sql` in MySQL Workbench, or let JPA create tables (ddl-auto=update).
4. Run the application (Run As -> Spring Boot App) or `mvn spring-boot:run`.
5. Open http://localhost:8080

Notes: This is a demo with simplified models and static frontend pages. For production use add authentication, validation, file storage for reports, and security.

# AI-Powered Smart Placement & Career Guidance Portal

A full-stack web application built with **Java 21, Spring Boot, Spring Data JPA, MySQL, HTML5, CSS3, and JavaScript** to help engineering students evaluate and improve their campus placement readiness.

## Key Features
- **Student Authentication:** Secure student registration and login backed by a **MySQL** relational database.
- **AI Resume & Skill Gap Analyzer:** Parses student skills/resumes to calculate a **Placement Readiness Score (%)**, identify missing industry skills, and suggest suitable IT job roles.
- **Personalized Learning Roadmap:** Recommends step-by-step skills to master next based on individual skill gaps.
- **Java & Aptitude Placement Quiz:** Interactive assessment module that saves test scores directly into MySQL via RESTful APIs.
- **Top IT Interview Q&A:** Quick-reference technical interview preparation guide.

## Tech Stack
- **Backend:** Java 21, Spring Boot, Spring Web (REST APIs), Spring Data JPA, Lombok
- **Database:** MySQL (`placement_db`)
- **Frontend:** HTML5, CSS3, Vanilla JavaScript (`Fetch API`)
- **Build Tool:** Maven

## How to Run Locally
1. Start **MySQL** in XAMPP and create a database named `placement_db`.
2. Configure `src/main/resources/application.properties` with your MySQL credentials.
3. Run the application using Maven:
   `./mvnw spring-boot:run`
4. Open `http://localhost:8080` in your browser.

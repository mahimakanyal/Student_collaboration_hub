# Student Collaboration Hub - Team CODESPARK

Spring Boot + Thymeleaf + MySQL + WebSocket (STOMP/SockJS) + Gemini AI + Apache Tika.

## Run
1. Install Java 17+ and MySQL, start MySQL (database `student_hub` is created automatically).
2. Check `src/main/resources/application.properties` (DB username/password; default root/root).
3. Set your Gemini key (free from https://aistudio.google.com):
   - PowerShell: `$env:GEMINI_API_KEY="your_key"`
   - Linux/Mac:  `export GEMINI_API_KEY=your_key`
4. `./mvnw spring-boot:run` (Windows: `mvnw.cmd spring-boot:run`)
5. Open http://localhost:8080

If the Gemini model name `gemini-2.5-flash` stops working, change it in `gemini.api.url`.
If the Tika version in `pom.xml` is not found, use the version from your old pom.

## Structure
- `*Controller.java` - request handling (login, projects, tasks, notes, chat, AI, admin)
- `model/` - entities (tables), `repository/` - database access, `service/` - logic (Gemini, Tika text extraction ...)
- `templates/` - Thymeleaf pages; `fragments.html` = shared navbar; `static/css/app.css` = shared design

## Known gaps (next work)
Plain-text passwords, most pages not login-protected, chat sender taken from browser,
project owner/members + task-project link missing, smart team suggestions, notes approval.

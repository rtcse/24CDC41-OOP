# Shared servlet project — Lectures 41–45
The syllabus explicitly names **javax.servlet** and **javax.servlet.http**. Use **Tomcat 9** (Servlet 4.0) rather than Tomcat 10+ (which uses jakarta.servlet). Install a full JDK 17 or 21, Maven 3, and Tomcat 9; set JAVA_HOME and add Maven's bin directory to PATH. A first build may require internet access for Maven dependencies.

## Build and deploy on Windows PowerShell
Run from this folder, after setting CATALINA_HOME to your Tomcat 9 installation (for example, D:\apache-tomcat-9.x).
```powershell
mvn clean package
Copy-Item target\oopdemo.war "$env:CATALINA_HOME\webapps\oopdemo.war"
& "$env:CATALINA_HOME\bin\startup.bat"
```
Open http://localhost:8080/oopdemo/ in a browser. If port 8080 is already in use, configure a free HTTP connector port in Tomcat's server.xml and adjust the URLs. To see lifecycle logs, examine Tomcat's logs folder or use catalina.bat run instead of startup.bat. Stop Tomcat using shutdown.bat.

| Lecture | Endpoint |
|---|---|
| 41 | /oopdemo/lifecycle |
| 42 | /oopdemo/hello?name=Anu |
| 43 | /oopdemo/login (student / classroom) |
| 44 | /oopdemo/cookie |
| 45 | /oopdemo/session (reset: /oopdemo/session?reset=1) |

These examples intentionally use minimal local HTTP and a mock login. They are classroom demos, not production-ready authentication. Real applications require HTTPS, secure cookies, password hashing, session protections and robust validation. Tomcat and Maven dependencies were not available for a live build/deployment in the preparation environment.

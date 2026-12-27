# 24CDC41 – Object Oriented Programming
**Kongu Engineering College | II B.E. CSD | R2024 | 26 Dec 2026–31 Mar 2027**

## Start teaching
1. Extract the ZIP so that the package root is D:\24CDC41 (not D:\24CDC41\24CDC41).
2. Open Lecture_Plan.html in Chrome or Edge. It contains a complete 45-period plan and source-file links. Print in landscape or save as PDF if needed. Lecture_Plan.md is an editable text version.
3. Open the unit and lecture folder for today's demonstration. Read its README.md for a runnable command, expected observation and student activity.
4. Use Practical_Guide.md for the 12 prescribed experiments and three consolidation sessions (total 30 hours).

## Windows setup and first lecture
Install a full JDK 17 or 21, then reopen PowerShell. Confirm:
```powershell
java -version
javac -version
```
For tomorrow's first lecture:
```powershell
Set-Location D:\24CDC41\Unit01\L01_JavaBasics
New-Item -ItemType Directory -Force out | Out-Null
javac -d out JavaBasics.java
java -cp out JavaBasics
```
Expected:
```text
Area = 78.54
int division = 2
double division = 2.50
In range? true
```
For a simple single-file demo you can also run `java JavaBasics.java` with a JDK 11+.
All examples target Java 11 or newer; JDK 17 or 21 recommended. If compiling for Java 11 use `javac --release 11 -d out File.java`.

## Other kinds of demonstration
- L15 and L16: packages involve multiple files. Use the exact compile command in the lecture README; run from the lecture folder.
- L09: pass command-line values as documented. L28 accepts input from the console. L29 and L30 write sample files into their current working directory (marks.txt and student.dat; existing same-name files will be replaced). 
- L23–L26: thread interleaving can vary. The synchronization and producer-consumer invariants remain deterministic.
- L37–L40: Swing demos need a graphical desktop. Run on Windows rather than a headless Linux playground.
- L41–L45: build and deploy Unit05\ServletLab using Tomcat 9 and Maven. Read its README first. The servlet class files are in the shared project, not copied into each lecture folder.
- If you use Killercoda Linux, change paths to forward slashes and install a full JDK; Swing still requires a GUI and servlet deployment requires Tomcat and Maven.

## Scope & assessment
The course has 5 units at 9 lecture hours each; each lecture has an associated CO, live example, and application task. The planned dates are not a confirmed KEC timetable and must be adjusted for holidays, CATs and actual periods. Assessment is 30% K2 and 70% K3 (syllabus allows ±3 percentage points). The preamble refers to Spring Boot and Gradle; these are suggested self-learning extensions rather than extra timetabled topics.

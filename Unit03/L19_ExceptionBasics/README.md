# Lecture 19: Exception handling: try, catch, finally

**Outcome:** Handle arithmetic errors and explain finally execution.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out ExceptionBasics.java
java -cp out ExceptionBasics
```

**Expected observation:** Cannot divide by zero; cleanup always executes.

**Classroom task:** Replace divisor with 2; explain the two control paths.

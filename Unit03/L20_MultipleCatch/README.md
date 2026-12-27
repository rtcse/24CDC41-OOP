# Lecture 20: Multiple catch clauses; ordering of handlers

**Outcome:** Handle alternative runtime failures using specific exception types.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out MultipleCatch.java
java -cp out MultipleCatch
```

**Expected observation:** Input not an integer; zero divisor; result=2.

**Classroom task:** Try input "0", "abc", and "7"; predict the chosen handler.

# Lecture 11: super keyword; superclass constructor and method

**Outcome:** Invoke a superclass constructor and method from a subclass.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out SuperKeyword.java
java -cp out SuperKeyword
```

**Expected observation:** Base = 20000; total = 25000.

**Classroom task:** Add a bonus and use super to reuse the base calculation.

# Lecture 06: Objects as parameters, argument passing, returning objects

**Outcome:** Demonstrate pass-by-value for primitive values and references; return a new object.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out ArgumentPassing.java
java -cp out ArgumentPassing
```

**Expected observation:** n remains 10; point x becomes 7; new point x = 10.

**Classroom task:** Try assigning another object to p inside change and explain why caller reference is unchanged.

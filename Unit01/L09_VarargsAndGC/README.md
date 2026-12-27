# Lecture 09: Command-line arguments, variable-length arguments, garbage collection

**Outcome:** Process command-line input with varargs and identify unreachable objects.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out VarargsAndGC.java
java -cp out VarargsAndGC 10 20 30
```

**Expected observation:** Sum = 60 with 10 20 30; no claim about GC timing.

**Classroom task:** Pass 3 4 9; explain why System.gc() cannot guarantee collection.

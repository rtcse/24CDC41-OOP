# Lecture 23: Java thread model; creating a thread (Thread and Runnable)

**Outcome:** Start two workers and wait for completion with join.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out ThreadCreation.java
java -cp out ThreadCreation
```

**Expected observation:** Both workers print three messages in variable order; Done appears last.

**Classroom task:** Replace start() with run() in a copy; compare the thread names.

# Lecture 24: Multiple threads, thread priorities, states and scheduling

**Outcome:** Set priorities and recognize that execution order is not guaranteed.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out ThreadPriorities.java
java -cp out ThreadPriorities
```

**Expected observation:** Priority values 1 and 10; both threads terminate; order may vary.

**Classroom task:** Run several times; compare order without assuming high priority always wins.

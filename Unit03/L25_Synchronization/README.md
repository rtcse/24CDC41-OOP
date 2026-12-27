# Lecture 25: Synchronization; race conditions and shared state

**Outcome:** Protect a shared counter using a synchronized method.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out Synchronization.java
java -cp out Synchronization
```

**Expected observation:** Final counter = 20000.

**Classroom task:** Remove synchronized in a copy and run repeatedly; explain why incorrect results may occur.

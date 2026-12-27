# Lecture 21: Nested try statements; propagation of exceptions

**Outcome:** Trace inner versus outer catch blocks.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out NestedTry.java
java -cp out NestedTry
```

**Expected observation:** Inner: arithmetic error; outer: index error.

**Classroom task:** Remove the inner catch in a copy and catch ArithmeticException in outer try.

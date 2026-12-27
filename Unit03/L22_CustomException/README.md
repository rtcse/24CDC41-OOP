# Lecture 22: Exception types; checked/unchecked; throw and throws; user-defined exception

**Outcome:** Declare a checked application exception and handle it at caller.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out CustomException.java
java -cp out CustomException
```

**Expected observation:** Rejected: insufficient balance; balance=500.

**Classroom task:** Add validation for amount <= 0 using IllegalArgumentException.

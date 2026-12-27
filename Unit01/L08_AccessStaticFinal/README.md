# Lecture 08: Access control, encapsulation, static and final

**Outcome:** Build an encapsulated account; differentiate class and instance state.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out AccessStaticFinal.java
java -cp out AccessStaticFinal
```

**Expected observation:** A1 balance=250; accounts=2; minimum=100.

**Classroom task:** Reject invalid deposits; create a third account and verify the static count.

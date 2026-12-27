# Lecture 14: Abstract classes; final methods and final classes

**Outcome:** Implement abstract methods and explain restrictions imposed by final.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out AbstractAndFinal.java
java -cp out AbstractAndFinal
```

**Expected observation:** ID: 101; Pay: 30000.

**Classroom task:** Create a ContractEmployee subclass; try overriding the final method separately to observe compilation error.

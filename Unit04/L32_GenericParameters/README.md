# Lecture 32: Multiple type parameters; bounded type parameters; generic interfaces

**Outcome:** Implement a generic interface and use bounds for numeric behavior.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out GenericParameters.java
java -cp out GenericParameters
```

**Expected observation:** Anu -> 85; sum = 7.5.

**Classroom task:** Use Pair<String,Double>; test sum for two integer values.

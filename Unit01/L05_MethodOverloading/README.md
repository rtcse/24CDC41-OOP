# Lecture 05: Method overloading and parameter lists

**Outcome:** Choose suitable overloads and predict compile-time method resolution.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out MethodOverloading.java
java -cp out MethodOverloading
```

**Expected observation:** Square=16; rectangle=24; circle=12.57.

**Classroom task:** Add area(double base, double height, boolean triangle) and test it.

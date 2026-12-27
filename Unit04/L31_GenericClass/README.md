# Lecture 31: Generics introduction; type parameter, generic class general form

**Outcome:** Create a parameterized class to avoid unsafe casts.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out GenericClass.java
java -cp out GenericClass
```

**Expected observation:** Integer: 42; String: Java.

**Classroom task:** Create Box<Double>; in a copy attempt to assign a String to Box<Integer>.

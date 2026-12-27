# Lecture 13: Method overriding; dynamic method dispatch

**Outcome:** Use superclass references to invoke subclass methods at runtime.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out DynamicDispatch.java
java -cp out DynamicDispatch
```

**Expected observation:** Circle area=12.57; Rectangle area=12.00.

**Classroom task:** Add a Triangle class and compute its area through Shape reference.

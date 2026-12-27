# Lecture 27: Wrapper classes, autoboxing, unboxing

**Outcome:** Convert strings and primitives using wrapper classes; recognize null-unboxing risk.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out WrapperBoxing.java
java -cp out WrapperBoxing
```

**Expected observation:** 30; parsed = 42; equal = true.

**Classroom task:** Parse a double, add boxed integers and compare using equals.

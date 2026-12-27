# Lecture 04: Methods, constructors, this keyword; constructor chaining

**Outcome:** Initialize objects and disambiguate parameters from fields.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out ConstructorsThis.java
java -cp out ConstructorsThis
```

**Expected observation:** Notebook: 40.0; Pen: 10.0.

**Classroom task:** Add a constructor taking only a product name; call it using this(...).

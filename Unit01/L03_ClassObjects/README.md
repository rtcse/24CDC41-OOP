# Lecture 03: Classes, objects, reference variable assignment

**Outcome:** Model a student; distinguish aliasing from creating a new object.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out ClassObjects.java
java -cp out ClassObjects
```

**Expected observation:** Both a and b show 95; a == b is true.

**Classroom task:** Create a second independent student and contrast its marks with the alias.

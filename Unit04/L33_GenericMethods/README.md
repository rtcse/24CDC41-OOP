# Lecture 33: Generic methods; type inference and bounded comparison

**Outcome:** Write a reusable generic method for finding a maximum.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out GenericMethods.java
java -cp out GenericMethods
```

**Expected observation:** Maximum number=9; maximum word=Zoo.

**Classroom task:** Test with Double and String; explain why non-Comparable types fail.

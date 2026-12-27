# Lecture 29: Reading and writing files; character streams

**Outcome:** Use buffered readers/writers and try-with-resources to process text.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out TextFileIO.java
java -cp out TextFileIO
```

**Expected observation:** Creates marks.txt and prints Anu,85 / Ravi,90.

**Classroom task:** Add another student record and count the lines.

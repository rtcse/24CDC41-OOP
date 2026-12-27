# Lecture 30: Byte streams and binary file I/O

**Outcome:** Read and write primitive binary values using data streams.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out BinaryFileIO.java
java -cp out BinaryFileIO
```

**Expected observation:** Record: 101, Anu, 85.

**Classroom task:** Add a double field and read it in exactly the same order.

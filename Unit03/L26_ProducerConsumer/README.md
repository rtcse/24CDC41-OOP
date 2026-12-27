# Lecture 26: Inter-thread communication: wait, notifyAll

**Outcome:** Coordinate producer and consumer with a one-slot buffer and guarded loops.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out ProducerConsumer.java
java -cp out ProducerConsumer
```

**Expected observation:** Consumes 1, 2, 3 in order; production and consumption interleave.

**Classroom task:** Change production count to five; preserve equal consumption count.

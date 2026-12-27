# Lecture 12: Multilevel hierarchy and constructor execution

**Outcome:** Construct a three-level inheritance hierarchy.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out MultilevelHierarchy.java
java -cp out MultilevelHierarchy
```

**Expected observation:** Device -> Computer -> Laptop, then Laptop starts.

**Classroom task:** Insert a Vehicle subclass and trace constructor order.

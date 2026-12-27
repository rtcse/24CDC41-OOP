# Lecture 16: Packages and member access: public, protected, package-private, private

**Outcome:** Distinguish accessibility within and across packages.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out PackageAccess.java core/Base.java core/SamePackage.java client/Subclass.java
java -cp out PackageAccess
```

**Expected observation:** Same package sees 1,2,3; subclass sees 1,2; outsider sees 1.

**Classroom task:** Uncomment the marked inaccessible member in a copy; describe the compile error.

# Lecture 15: Defining/importing packages; public member access

**Outcome:** Organize a reusable class in a named package and import it.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out PackageDemo.java payroll/Employee.java
java -cp out PackageDemo
```

**Expected observation:** Gross pay = 25000.

**Classroom task:** Add a netPay method and test with different salaries.

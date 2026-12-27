# Lecture 40: Swing menu bar, menu items and tooltips

**Outcome:** Create menus and connect menu actions and helpful tooltips.

**Run (from this folder):**

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out SwingMenus.java
java -cp out SwingMenus
```

**Expected observation:** File menu contains New and Exit; status updates when New is clicked.

**Classroom task:** Add a Help menu with About dialog and a keyboard mnemonic.

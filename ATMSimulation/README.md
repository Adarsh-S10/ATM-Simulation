# ATMSimulation

This small Java project demonstrates an ATM simulation with packages.

Project structure (after reorganization):
- `app/` - contains `ATMApp.java` (main class)
- `atm/` - contains account related classes (`Account`, `SavingsAccount`, `ATMService`)
- `user/` - contains `User.java`

How to build & run (Windows PowerShell):

1. Compile all sources (this will create package directories under the current folder):

```powershell
cd "C:\Users\singh\OneDrive\Desktop\ATMSimulation\"
javac -d . *.java
```

2. Run the application (use the fully-qualified main class name):

```powershell
java -cp . app.ATMApp
```

Quick run script:

Run `./run.ps1` in PowerShell from the project root to compile and start the app.

Notes
- If you see errors like `wrong name: atm/Account`, that means you're running a class that declares a package without matching directory layout; compiling with `-d .` fixes that by creating appropriate folders.
- Keep source files in directories matching their `package` declarations for easier development.

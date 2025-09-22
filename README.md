# Week2-User-Story-2

This is a small Java Swing inventory management example. It provides a main window with buttons to add products, list inventory, buy a product, view statistics, search products, and exit. The project is plain Java source files under the `src/` directory.

## Prerequisites

- Java Development Kit (JDK) 8 or later installed and `javac` / `java` available on your PATH.
- Windows PowerShell (instructions below use PowerShell syntax).

## Compile & Run

Follow these steps in PowerShell from the project root (the folder that contains `src/`). The instructions will check your Java version and choose the right workflow:

1) Check Java version:

```powershell
java -version
```

2) If your Java version is 11 or newer you can run directly from source (no explicit compile step):

```powershell
java src/Main.java
```

3) If your Java version is older than 11 (for example Java 8), compile then run with the traditional workflow:

```powershell
# compile all .java files into the `out` folder
javac -d out src\\*.java

# run the Main class from the compiled output
java -cp out Main
```

Notes:
- Running from source requires JDK 11+. The compile+run workflow works with JDK 8 and newer.
- If compilation (`javac`) reports errors, fix the source files the compiler indicates and re-run the compile step.

The application opens a Swing window titled "MiniTienda". The main window is centered on the screen. Clicking "Agregar Producto" will open a smaller window to add a product.

## Notes

- The project uses simple in-memory storage (ArrayList and HashMap). Data is not persisted between runs.

## Troubleshooting

- "javac" not found: ensure JDK is installed and the `bin` directory is on your PATH.
- Runtime errors: run the `java` command from the same directory where you compiled the classes (`out` is on the classpath above).


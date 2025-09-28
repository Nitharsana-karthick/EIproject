# Design Patterns - Java Examples

This repository demonstrates **six** use-cases covering design patterns:

- Behavioral: **Observer**, **Strategy**
- Creational: **Factory Method**, **Builder**
- Structural: **Adapter**, **Decorator**

Each class is placed in its own file, organized under `src/com/example/designpatterns/...`.

## How to run

Requires Java 8+.

### Compile (Unix/macOS)
```bash
mkdir -p out
find src -name "*.java" > sources.txt
javac -d out @sources.txt
java -cp out com.example.designpatterns.demo.DemoApp
```

### Compile (Windows - PowerShell)
```powershell
mkdir out
Get-ChildItem -Recurse -Filter *.java | % { $_.FullName } > sources.txt
javac -d out @sources.txt
java -cp out com.example.designpatterns.demo.DemoApp
```

### Notes
- The demo menu avoids `while(true)` infinite loops and uses a defensive `do-while` loop.
- Logging is provided via `java.util.logging` (configured in `LoggerFactory`).
- A `RetryPolicy` demonstrates transient error handling (used by the Strategy example).
- Defensive programming checks and validation are sprinkled across classes.
- Each pattern demo has an entry point method; see `DemoApp` for the menu.

## To upload to GitHub

If you'd like this project on GitHub, run these commands locally:

```bash
cd design-patterns-java-examples
git init
git add .
git commit -m "Add design patterns java examples"
# create repo on GitHub (use web UI or `gh` cli)
# example with GitHub CLI:
gh repo create <your-username>/design-patterns-java-examples --public --source=. --remote=origin
git push -u origin main
```

> I cannot push to your GitHub account for you. I prepared this repo for you to upload locally.


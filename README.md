Smart Cafe - Design Pattern Integration (Java)

Patterns used:

1. Creational: Abstract Factory
2. Structural: Decorator
3. Behavioral: Observer

Additional pattern:

- Strategy (for payment methods)

How to run (PowerShell):

1. javac -d out (Get-ChildItem -Recurse -Path .\src -Filter \*.java | ForEach-Object { $\_.FullName })
2. java -cp out app.Main

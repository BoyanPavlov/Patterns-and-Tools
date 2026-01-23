# Decorator Pattern - Text Formatting Example

## Overview

The **Decorator Pattern** is a structural design pattern that allows you to attach new behaviors to objects dynamically by placing them inside wrapper objects. This example demonstrates the pattern using **text formatting** - a classic use case where you can combine multiple formatting styles (bold, italic, underline, colors) dynamically.

## Core Purpose

**Add formatting behavior to text dynamically without modifying existing code or creating numerous subclasses.**

The pattern follows the **Open/Closed Principle**: classes should be open for extension but closed for modification.

---

## Key Components

### 1. **Component Interface** (`TextFormatter`)
- Defines the common interface for both concrete components and decorators
- In our example: `format(String text)` method

### 2. **Concrete Component** (`PlainText`)
- The base object that can be decorated
- Implements the component interface with basic functionality
- In our example: Returns text without any formatting

### 3. **Decorator** (`TextDecorator`)
- Abstract class that implements the component interface
- Holds a reference to a `TextFormatter` object (composition)
- Delegates calls to the wrapped component
- Can add formatting before or after delegation

### 4. **Concrete Decorators**
- `BoldDecorator`: Adds bold formatting (`**text**`)
- `ItalicDecorator`: Adds italic formatting (`*text*`)
- `UnderlineDecorator`: Adds underline formatting (`__text__`)
- `ColorDecorator`: Adds ANSI color codes to text

---

## Structure Diagram

```
        ┌───────────────┐
        │ TextFormatter │ (Component Interface)
        └───────────────┘
              ▲
              │
    ┌─────────┴─────────┐
    │                   │
┌──────────┐    ┌──────────────┐
│PlainText │    │TextDecorator │ (Abstract Decorator)
└──────────┘    └──────────────┘
                       ▲
                       │
        ┌──────────────┼──────────────┬──────────────┐
        │              │              │              │
┌──────────────┐ ┌──────────────┐ ┌──────────────┐ ┌──────────────┐
│BoldDecorator │ │ItalicDecorator│ │UnderlineDecor│ │ColorDecorator│
└──────────────┘ └──────────────┘ └──────────────┘ └──────────────┘
```

---

## How It Works

1. **Start with a base component**: `PlainText`
2. **Wrap it with decorators**: Each decorator wraps the previous formatter
3. **Stack decorators**: You can add multiple decorators in any order
4. **Each decorator adds formatting**: Modifies the text output

### Example Flow

```java
// Start with plain text
TextFormatter formatter = new PlainText();
// Output: "Hello, World!"

// Add bold decorator
formatter = new BoldDecorator(formatter);
// Output: "**Hello, World!**"

// Add italic decorator
formatter = new ItalicDecorator(formatter);
// Output: "***Hello, World!**" (nested formatting)

// Add underline decorator
formatter = new UnderlineDecorator(formatter);
// Output: "__***Hello, World!**" (multiple nested formats)
```

---

## Benefits

✅ **Flexibility**: Add or remove formatting at runtime  
✅ **Single Responsibility**: Each decorator handles one formatting style  
✅ **Open/Closed Principle**: Extend functionality without modifying existing code  
✅ **Composition over Inheritance**: Avoid class explosion  
✅ **Dynamic Behavior**: Combine decorators in any order  
✅ **Reusability**: Use the same decorators with different text formatters  

---

## When to Use

### ✅ Use Decorator Pattern when:

1. **You need to add formatting/styles to objects dynamically**
   - Example: Text formatting (bold, italic, underline)
   - Example: UI component styling (borders, shadows, gradients)
   - Example: Stream processing (compression, encryption, buffering)

2. **You want to avoid class explosion**
   - Instead of: `PlainText`, `BoldText`, `ItalicText`, `BoldItalicText`, etc.
   - Use: `PlainText` + decorators that can be combined

3. **You can't use inheritance**
   - Classes are final or you don't control the class hierarchy
   - You need to add behavior to multiple unrelated classes

4. **You want runtime flexibility**
   - Formatting can be added/removed based on user input or configuration
   - Different combinations of formatting are needed

### ❌ Don't use when:

- The number of decorators would be very small (overhead not worth it)
- The behavior is fundamental to the object (should be in the base class)
- You need to remove decorators easily (pattern doesn't support easy removal)

---

## Real-World Examples

### Java Standard Library
- `java.io` package: `BufferedReader`, `InputStreamReader`, `FileInputStream`
  ```java
  BufferedReader reader = new BufferedReader(
      new InputStreamReader(
          new FileInputStream("file.txt")
      )
  );
  ```

### Text Processing
- Markdown processors (combining bold, italic, code, links)
- Rich text editors (combining formatting styles)
- HTML/CSS generators

### UI Frameworks
- Adding scrollbars, borders, tooltips to UI components
- CSS decorators (padding, margin, border, shadow)

### Web Development
- Middleware in web frameworks (Express.js, Spring)
- Request/Response decorators
- Authentication/Authorization decorators

---

## Running the Example

### Prerequisites
- Java JDK 8 or higher
- Gradle (included via wrapper)

### Build and Run

From the project root:
```bash
.\gradlew :Patterns:wrapper:build :Patterns:wrapper:run
```

Or navigate to the wrapper directory:
```bash
cd Patterns/wrapper
..\..\gradlew build run
```

### Expected Output

```
=== Decorator Pattern Example - Text Formatting ===

Plain text: Hello, World!

Bold: **Hello, World!**

Bold + Italic: ***Hello, World!***

Bold + Italic + Underline: __***Hello, World!***__

=== Another Formatting Combination ===
Red + Bold: [ANSI red]**Hello, World!**[reset]

Blue + Italic: [ANSI blue]*Hello, World!*[reset]

Green + Bold + Italic + Underline: [ANSI green]__***Hello, World!***__[reset]
```

*Note: Color output will appear in actual colors in the terminal if ANSI colors are supported.*

---

## Code Structure

```
wrapper/
├── src/
│   └── main/
│       └── java/
│           └── org/
│               └── example/
│                   ├── TextFormatter.java           (Component Interface)
│                   ├── PlainText.java               (Concrete Component)
│                   ├── TextDecorator.java           (Abstract Decorator)
│                   ├── BoldDecorator.java           (Concrete Decorator)
│                   ├── ItalicDecorator.java         (Concrete Decorator)
│                   ├── UnderlineDecorator.java      (Concrete Decorator)
│                   ├── ColorDecorator.java          (Concrete Decorator)
│                   └── Main.java                    (Demo)
└── build.gradle.kts
```

---

## Extending the Example

### Adding a New Decorator

To add a new decorator (e.g., `StrikethroughDecorator`):

1. Create a new class extending `TextDecorator`:
```java
public class StrikethroughDecorator extends TextDecorator {
    public StrikethroughDecorator(TextFormatter textFormatter) {
        super(textFormatter);
    }
    
    @Override
    public String format(String text) {
        return "~~" + textFormatter.format(text) + "~~";
    }
}
```

2. Use it in your code:
```java
TextFormatter formatter = new StrikethroughDecorator(
    new BoldDecorator(
        new PlainText()
    )
);
```

**No need to modify existing code!** This demonstrates the Open/Closed Principle.

### Adding More Colors

The `ColorDecorator` can be extended to support more colors by adding cases to the `getColorCode()` method:

```java
case "magenta": return "\u001B[35m";
case "white": return "\u001B[37m";
case "black": return "\u001B[30m";
```

---

## Comparison with Other Patterns

### Decorator vs. Inheritance

| Aspect | Inheritance | Decorator |
|--------|-------------|-----------|
| **Flexibility** | Fixed at compile time | Dynamic at runtime |
| **Class Explosion** | Creates many classes | Reuses decorators |
| **Combinations** | Limited | Unlimited |
| **Modification** | Need to modify base class | No modification needed |

### Decorator vs. Strategy

- **Decorator**: Adds behavior by wrapping objects (structural)
- **Strategy**: Changes behavior by swapping algorithms (behavioral)

### Decorator vs. Adapter

- **Decorator**: Adds new functionality to an object
- **Adapter**: Changes the interface of an object to match another interface

---

## Use Cases in This Example

### Scenario 1: User-Selected Formatting
```java
// User selects: bold + italic
TextFormatter formatter = new PlainText();
if (userWantsBold) formatter = new BoldDecorator(formatter);
if (userWantsItalic) formatter = new ItalicDecorator(formatter);
```

### Scenario 2: Configuration-Based Formatting
```java
// From config file: format = "bold,italic,red"
TextFormatter formatter = new PlainText();
for (String format : config.getFormats()) {
    switch (format) {
        case "bold": formatter = new BoldDecorator(formatter); break;
        case "italic": formatter = new ItalicDecorator(formatter); break;
        case "red": formatter = new ColorDecorator(formatter, "red"); break;
    }
}
```

### Scenario 3: Conditional Formatting
```java
// Format error messages in red and bold
TextFormatter errorFormatter = new ColorDecorator(
    new BoldDecorator(new PlainText()),
    "red"
);
System.out.println(errorFormatter.format("Error: Invalid input"));
```

---

## Summary

The Decorator Pattern is perfect when you need to:
- ✅ Add formatting/styles dynamically
- ✅ Avoid class explosion
- ✅ Follow the Open/Closed Principle
- ✅ Compose objects at runtime
- ✅ Combine multiple behaviors flexibly

**Key Takeaway**: Instead of creating many subclasses for every combination of formatting, create small, reusable decorators that can be combined in any way you need.

---

## References

- [Design Patterns: Elements of Reusable Object-Oriented Software](https://en.wikipedia.org/wiki/Design_Patterns) (Gang of Four)
- [Refactoring Guru - Decorator Pattern](https://refactoring.guru/design-patterns/decorator)
- [Java I/O Streams](https://docs.oracle.com/javase/tutorial/essential/io/streams.html) - Real-world example of decorator pattern


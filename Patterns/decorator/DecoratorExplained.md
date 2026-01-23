# Decorator Pattern

## Overview

The **Decorator Pattern** is a structural design pattern that allows you to attach new behaviors to objects dynamically by placing them inside wrapper objects. It provides a flexible alternative to subclassing for extending functionality.

## Core Purpose

**Add behavior to objects dynamically without modifying their structure or creating subclasses.**

The pattern follows the **Open/Closed Principle**: classes should be open for extension but closed for modification.

---

## Key Components

### 1. **Component Interface** (`Coffee`)
- Defines the common interface for both concrete components and decorators
- In our example: `getDescription()` and `getCost()`

### 2. **Concrete Component** (`SimpleCoffee`)
- The base object that can be decorated
- Implements the component interface with basic functionality
- In our example: A simple coffee costing $2.00

### 3. **Decorator** (`CoffeeDecorator`)
- Abstract class that implements the component interface
- Holds a reference to a `Coffee` object (composition)
- Delegates calls to the wrapped component
- Can add behavior before or after delegation

### 4. **Concrete Decorators** (`MilkDecorator`, `SugarDecorator`, `WhippedCreamDecorator`)
- Extend the base decorator
- Add specific functionality to the component
- Modify the behavior of the wrapped object

---

## Structure Diagram

```
        ┌─────────────┐
        │   Coffee    │ (Component Interface)
        └─────────────┘
              ▲
              │
    ┌─────────┴─────────┐
    │                   │
┌───────────┐    ┌──────────────┐
│SimpleCoffee│    │CoffeeDecorator│ (Abstract Decorator)
└───────────┘    └──────────────┘
                       ▲
                       │
        ┌──────────────┼──────────────┐
        │              │              │
┌──────────────┐ ┌──────────────┐ ┌──────────────────┐
│MilkDecorator │ │SugarDecorator│ │WhippedCreamDecor │
└──────────────┘ └──────────────┘ └──────────────────┘
```

---

## How It Works

1. **Start with a base component**: `SimpleCoffee`
2. **Wrap it with decorators**: Each decorator wraps the previous object
3. **Stack decorators**: You can add multiple decorators in any order
4. **Each decorator adds behavior**: Modifies description and cost

### Example Flow

```java
// Start with base coffee
Coffee coffee = new SimpleCoffee();
// Output: "Simple Coffee" - $2.00

// Add milk decorator
coffee = new MilkDecorator(coffee);
// Output: "Simple Coffee, Milk" - $2.50

// Add sugar decorator
coffee = new SugarDecorator(coffee);
// Output: "Simple Coffee, Milk, Sugar" - $2.70

// Add whipped cream decorator
coffee = new WhippedCreamDecorator(coffee);
// Output: "Simple Coffee, Milk, Sugar, Whipped Cream" - $3.40
```

---

## Benefits

✅ **Flexibility**: Add or remove features at runtime  
✅ **Single Responsibility**: Each decorator has one job  
✅ **Open/Closed Principle**: Extend functionality without modifying existing code  
✅ **Composition over Inheritance**: Avoid class explosion  
✅ **Dynamic Behavior**: Combine decorators in any order  

---

## When to Use

### ✅ Use Decorator Pattern when:

1. **You need to add responsibilities to objects dynamically**
   - Example: Adding features to a text editor (bold, italic, underline)
   - Example: Adding toppings to a pizza or coffee

2. **You want to avoid class explosion**
   - Instead of: `Coffee`, `CoffeeWithMilk`, `CoffeeWithSugar`, `CoffeeWithMilkAndSugar`, etc.
   - Use: `Coffee` + decorators that can be combined

3. **You can't use inheritance**
   - Classes are final or you don't control the class hierarchy
   - You need to add behavior to multiple unrelated classes

4. **You want runtime flexibility**
   - Features can be added/removed based on user input or configuration
   - Different combinations of features are needed

### ❌ Don't use when:

- The number of decorators would be very small (overhead not worth it)
- The behavior is fundamental to the object (should be in the base class)
- You need to remove decorators (pattern doesn't support easy removal)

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

### UI Frameworks
- Adding scrollbars, borders, tooltips to UI components
- CSS decorators (padding, margin, border)

### Web Development
- Middleware in web frameworks (Express.js, Spring)
- Request/Response decorators

---

## Running the Example

### Prerequisites
- Java JDK 8 or higher
- Gradle (included via wrapper)

### Build and Run

From the project root:
```bash
.\gradlew :Patterns:decorator:build :Patterns:decorator:run
```

Or navigate to the decorator directory:
```bash
cd Patterns/decorator
..\..\gradlew build run
```

### Expected Output

```
=== Decorator Pattern Example ===

Order: Simple Coffee
Cost: $2.00

Order: Simple Coffee, Milk
Cost: $2.50

Order: Simple Coffee, Milk, Sugar
Cost: $2.70

Order: Simple Coffee, Milk, Sugar, Whipped Cream
Cost: $3.40

=== Another Order ===
Order: Simple Coffee, Sugar, Whipped Cream
Cost: $2.90
```

---

## Code Structure

```
decorator/
├── src/
│   └── main/
│       └── java/
│           └── org/
│               └── example/
│                   ├── Coffee.java                    (Component Interface)
│                   ├── SimpleCoffee.java              (Concrete Component)
│                   ├── CoffeeDecorator.java           (Abstract Decorator)
│                   ├── MilkDecorator.java             (Concrete Decorator)
│                   ├── SugarDecorator.java            (Concrete Decorator)
│                   ├── WhippedCreamDecorator.java     (Concrete Decorator)
│                   └── Main.java                      (Demo)
└── build.gradle.kts
```

---

## Extending the Example

### Adding a New Decorator

To add a new decorator (e.g., `CaramelDecorator`):

1. Create a new class extending `CoffeeDecorator`:
```java
public class CaramelDecorator extends CoffeeDecorator {
    public CaramelDecorator(Coffee coffee) {
        super(coffee);
    }
    
    @Override
    public String getDescription() {
        return coffee.getDescription() + ", Caramel";
    }
    
    @Override
    public double getCost() {
        return coffee.getCost() + 0.6; // Add $0.60 for caramel
    }
}
```

2. Use it in your code:
```java
Coffee coffee = new CaramelDecorator(new SimpleCoffee());
```

**No need to modify existing code!** This demonstrates the Open/Closed Principle.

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

---

## Summary

The Decorator Pattern is perfect when you need to:
- ✅ Add features dynamically
- ✅ Avoid class explosion
- ✅ Follow the Open/Closed Principle
- ✅ Compose objects at runtime

**Key Takeaway**: Instead of creating many subclasses, create small, reusable decorators that can be combined in any way you need.

---

## References

- [Design Patterns: Elements of Reusable Object-Oriented Software](https://en.wikipedia.org/wiki/Design_Patterns) (Gang of Four)
- [Refactoring Guru - Decorator Pattern](https://refactoring.guru/design-patterns/decorator)


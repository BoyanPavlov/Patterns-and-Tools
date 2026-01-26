# Patterns and Tools

This repository contains examples and implementations of various design patterns and development tools.

## Overview

This is a collection of practical examples demonstrating different software patterns and tooling approaches. Each pattern or tool is implemented as a separate module to provide clear, focused examples with working code and comprehensive documentation.

## Implemented Patterns

### Design Patterns

#### 1. Abstract Factory Pattern
**Location:** `Patterns/abstract_factory`

Creates families of related objects that are designed to work together. This example demonstrates a car factory system where different factories (Europe, North America) create compatible cars and specifications.

**Key Features:**
- Factory interfaces for creating related products
- Regional factories (Europe, North America)
- Compatible product families (Cars + Specifications)

**Run:**
```bash
.\gradlew :Patterns:abstract_factory:run
```

#### 2. Builder Pattern
**Location:** `Patterns/builder_pattern`

Constructs complex objects step by step with flexible configuration. This example shows how to build different types of computers (Gaming, Office) with various components.

**Key Features:**
- Step-by-step object construction
- Director pattern for common build sequences
- Flexible component configuration

**Run:**
```bash
.\gradlew :Patterns:builder_pattern:run
```

#### 3. Decorator Pattern
**Location:** `Patterns/decorator` and `Patterns/decorator2`

Adds behavior to objects dynamically without modifying their structure. Two examples demonstrate different use cases:

**Decorator (Coffee Shop Example):**
- Base coffee with dynamic toppings (milk, sugar, whipped cream)
- Demonstrates cost calculation and description building
- Shows how decorators can be stacked in any order

**Decorator2 (Text Formatting Example):**
- Plain text with dynamic formatting (bold, italic, underline, colors)
- Demonstrates visual formatting combinations
- Shows ANSI color code integration

**Key Features:**
- Runtime behavior modification
- Composition over inheritance
- Open/Closed Principle compliance

**Run:**
```bash
.\gradlew :Patterns:decorator:run
.\gradlew :Patterns:decorator2:run
```

### Development Tools

#### Manual Dependency Injection
**Location:** `Tools/manual-di`

Demonstrates how to implement dependency injection without relying on external frameworks, providing full control over object creation and dependency management.

**Key Features:**
- Manual dependency wiring
- No external framework dependencies
- Full control over object lifecycle

**Run:**
```bash
.\gradlew :Tools:manual-di:run
```

## Project Structure

```
PatternsAndTools/
├── Patterns/                    # Design pattern examples
│   ├── abstract_factory/        # Abstract Factory pattern
│   ├── builder_pattern/         # Builder pattern
│   ├── decorator/               # Decorator pattern (Coffee example)
│   ├── decorator2/              # Decorator pattern (Text formatting example)
│   └── ABSTRACT_FACTORY_VS_BUILDER.md  # Pattern comparison guide
└── Tools/                       # Development tooling examples
    └── manual-di/               # Manual dependency injection
```

## Getting Started

This is a Gradle-based project. To build and run:

### Build All Projects
```bash
.\gradlew build
```

### Run a Specific Pattern/Tool
```bash
# Abstract Factory
.\gradlew :Patterns:abstract_factory:run

# Builder Pattern
.\gradlew :Patterns:builder_pattern:run

# Decorator Pattern (Coffee)
.\gradlew :Patterns:decorator:run

# Decorator Pattern (Text Formatting)
.\gradlew :Patterns:decorator2:run

# Manual Dependency Injection
.\gradlew :Tools:manual-di:run
```

## Documentation

Each pattern includes:
- **README.md** - Comprehensive documentation with:
  - Pattern overview and purpose
  - Component explanations
  - Code structure
  - Usage examples
  - When to use the pattern
  - Real-world examples
  - Extension guides

- **Working Code** - Complete, runnable examples
- **Comments** - Inline documentation explaining key concepts

## Pattern Comparison

See `Patterns/ABSTRACT_FACTORY_VS_BUILDER.md` for a detailed comparison between Abstract Factory and Builder patterns, including when to use each one.

## Future Additions

This repository will continue to grow with additional patterns and tools as they are implemented. Planned additions include:
- More creational patterns (Factory Method, Prototype, Singleton)
- More structural patterns (Adapter, Facade, Proxy)
- More behavioral patterns (Observer, Strategy, Command)
- Additional development tools and techniques

## Contributing

Each pattern is self-contained and can be studied independently. Feel free to explore the code, run the examples, and experiment with modifications.





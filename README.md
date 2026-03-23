# Pen System Design

This project implements an Object-Oriented design for a generic Pen System in Java. It models the core attributes of physical pens and effectively handles concepts like refillability, interchangeable ink components, and different pen mechanics.

## Class Diagram

```mermaid
classDiagram
    direction TB

    class Pen {
        <<interface>>
        +write() void
        +getColor() Color
        +getBrand() String
        +getName() String
    }

    class BasePen {
        <<abstract>>
        #String brand
        #String name
        +getBrand() String
        +getName() String
    }

    class Refillable {
        <<interface>>
        +getRefill() Refill
        +setRefill(Refill) void
        +canRefill() boolean
    }

    class Ink {
        -Color color
        -int density
        +getColor() Color
    }

    class Nib {
        -double radius
        -NibType type
    }
    
    class Refill {
        -Ink ink
        -Nib nib
        -boolean isReplaceable
    }

    class InkCartridge {
        -Ink ink
        -boolean isReplaceable
    }

    class BallPen {
        -Refill refill
        +write() void
        +getColor() Color
    }

    class GelPen {
        -Refill refill
        +write() void
        +getColor() Color
    }

    class FountainPen {
        -InkCartridge cartridge
        -Nib nib
        +write() void
        +getColor() Color
    }

    class Marker {
        -Ink ink
        -MarkerType type
        +write() void
        +getColor() Color
    }

    Pen <|.. BasePen
    BasePen <|-- BallPen
    BasePen <|-- GelPen
    BasePen <|-- FountainPen
    BasePen <|-- Marker
    
    Refillable <|.. BallPen
    Refillable <|.. GelPen

    Refill *-- Ink
    Refill *-- Nib
    InkCartridge *-- Ink
    
    BallPen *-- Refill
    GelPen *-- Refill
    FountainPen *-- InkCartridge
    FountainPen *-- Nib
    Marker *-- Ink
```

## Explanation of Design & Approach

1. **Simplicity Over Complexity:**
   - Instead of over-engineering behavior using the Strategy Pattern, each pen fundamentally knows how to write based on its physical design. Thus, `BallPen`, `GelPen`, `FountainPen`, and `Marker` directly implement their own `write()` mechanics, keeping the code highly readable and traceable.

2. **Composition for Physical Parts:**
   - The design closely models reality. A Ball or Gel pen is composed of a `Refill`, which in turn contains both `Ink` and a `Nib`. A `FountainPen`, however, has a fixed `Nib` attached to the pen body and a swappable `InkCartridge` (which contains only `Ink`). A `Marker` has its ink built directly into the pen. 

3. **Behavioral Interfaces:**
   - Not all pens are refillable (like standard markers). We extract the refill behavior into a segregated `Refillable` interface. `BallPen` and `GelPen` implement this so clients know they can swap out the core component.

4. **Factory Creation:**
   - Pens require configuring multiple nested objects (`Color` -> `Ink` -> `Refill` -> `BallPen`). The `PenFactory` simplifies client interactions by securely returning properly constructed pens based on simple type requests.

---
 in my Object-Oriented Design for a Pen System. My main goal was to model physical reality closely while keeping the design simple and utilizing OOP principles like Composition and Interface Segregation. 

Here is the step-by-step breakdown of how I designed the system from the ground up:

1. **Defining the Base Components:**
   - I started by defining the smallest physical building blocks. I created Enums for `Color`, `NibType`, and `MarkerType` to keep the properties standardized and type-safe.
   - Then, I created simple data classes for `Ink` (holding color and density) and `Nib` (holding radius and type).

2. **Setting up the Core Pen Abstraction:**
   - I created a `Pen` interface that guarantees every pen can `write()`, and return its `color()`, `brand()`, and `name()`. 
   - Since every pen shares the concept of having a brand and a name, I created an abstract class `BasePen` to avoid rewriting that core boilerplate data for every specific pen class.

3. **Handling the Ink Mechanics via Composition:**
   - This was a crucial design choice. Instead of using complex inheritance, I leaned heavily into Composition because different pens handle ink completely differently.
   - For Ball Pens and Gel Pens, I created a `Refill` class. A Refill is composed of both an `Ink` object and a `Nib` object.
   - For a Fountain Pen, the real-world nib is permanently attached to the pen body, and you only change the ink cartridge. So, my `FountainPen` class takes a fixed `Nib` directly, and holds an `InkCartridge` class—which strictly contains `Ink`.

4. **Designing the Concrete Pens:**
   - Next, I created the specific concrete pen classes: `BallPen`, `GelPen`, `FountainPen`, and `Marker`. 
   - Each pen implements its own `write()` behavior directly so that the core writing logic remains simple and straightforward.

5. **Applying Interface Segregation:**
   - Not all pens in the real world are refillable (like standard Markers). If I put a `setRefill()` method in the main `Pen` interface, Markers would be forced to implement a method they don't use.
   - To solve this, I applied the Interface Segregation Principle by creating a standalone `Refillable` interface. Only `BallPen` and `GelPen` implement this interface, allowing clients to know safely if a pen can be refilled.

**Conclusion:**
By organizing the system this way from the ground up, I avoided over-engineering. The code clearly mimics real-world pens, remains easy to read, and introducing new pen types in the future will be highly extensible. Thank you, I can take any questions now."

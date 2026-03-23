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

my Object-Oriented Design for a generic Pen System. My main goal with this architecture was to closely model physical reality while adhering to the principles of simplicity, composition, and interface segregation.

**Core Entities & Hierarchy:**
"At the top of the hierarchy is the `Pen` interface, which guarantees four actions: you can `write` with it, ask for its `color`, `brand`, and `name`. To avoid code duplication for basic properties, I introduced an abstract `BasePen` class that handles the static fields like brand and name. 
Then, I branched out into specific concrete classes: `BallPen`, `GelPen`, `FountainPen`, and `Marker`."

**Designing the Mechanics (Composition):**
"The most interesting part of designing a pen is figuring out how the ink and the nib fit together, because it's different for every pen. Early on, I realized inheritance wouldn't work well here, so I leaned heavily into Composition. 
A Ball Pen and a Gel Pen both take a `Refill`. So I created a `Refill` class that holds two instances: an `Ink` object and a `Nib` object. 
A Fountain Pen, however, is structurally different! In reality, its nib is permanently attached to the pen body, and you only swap the cartridge. So, my `FountainPen` class takes a fixed `Nib` directly, and holds an `InkCartridge` object—which only contains `Ink`."

**Interface Segregation:**
"To handle swapping ink safely, I implemented a `Refillable` interface. Instead of putting a `setRefill()` method directly into the `Pen` interface—which would have forced non-refillable pens like markers to implement a useless method—I separated it. Only `BallPen` and `GelPen` implement `Refillable`."

**Conclusion:**
"By avoiding over-engineering and sticking to clear, direct composition, this design mimics real life nicely. Each pen natively executes its own writing logic, and replacing a color is as simple as constructing a new component and calling `setRefill()`. Thank you, I can take questions now."

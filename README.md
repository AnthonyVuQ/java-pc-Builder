# PC Build Planner

A Java console app that lets you pick PC parts from a catalog, checks that they're compatible, and totals the price.

## Features
- Pick a CPU, GPU, PSU, and motherboard from a parts catalog
- Socket compatibility check (CPU vs. motherboard)
- PSU wattage check: PSU watts ≥ (CPU + GPU watts) × 1.2
- Total build price
- Input validation for letters and out-of-range numbers

## Sample Output

**Compatible build:**
```
====Your Build====
MotherBoard: ASUS ROG Crosshair x870E | $699.99 | AM5
Cpu: Ryzen 9 9950X | $699.99 | AM5 | 170W
Gpu: GeForce RTX 4090 | $2299.99 | 450W
Psu: ASUS ROG STRIX | $199.99 | 1000W
Total price is $3899.96
Sockets match [ PASS ]
There is enough watts [ PASS ]
```

**Incompatible build (PSU too weak):**
```
====Your Build====
MotherBoard: ASUS ROG Crosshair x870E | $699.99 | AM5
Cpu: Ryzen 9 9950X | $699.99 | AM5 | 170W
Gpu: GeForce RTX 4090 | $2299.99 | 450W
Psu: MSI MAG A650 | $150.99 | 650W
Total price is $3850.96
Sockets match [ PASS ]
Not enough watts [ FAIL ]
```

## How to Run
1. Clone this repo
2. Open it in IntelliJ IDEA
3. Run `Main.java` (built with JDK 27)

## Project Structure
| Class | Role |
|---|---|
| `Part` | Abstract parent class (name, price, `getDetails()`) |
| `Cpu`, `Gpu`, `Psu`, `Motherboard` | Subclasses of `Part` |
| `Socket` | Enum: AM5, AM4, LGA1700 |
| `Build` | Holds one of each part, total price, compatibility checks |
| `Catalog` | Stores parts in a `HashMap<String, Part>` |
| `Main` | Menu loop and user input |

## Concepts Used
Abstract classes, inheritance, polymorphism, enums, composition, HashMap, `instanceof` and casting, exception handling (try/catch)

## What I Learned
- **Parameters vs. fields:** I capitalized my constructor parameters (`Name`, `Price`), so `this.name = name` copied the empty field onto itself and the values never saved. That taught me how `this` separates the object's field from the parameter, and that Java is case-sensitive.
- **`instanceof` and casting:** My catalog returns every item as a `Part`, but a build needs a `Cpu`, `Gpu`, and so on. I learned to check the real type with `instanceof` first, then cast it safely.
- **DRY (Don't Repeat Yourself):** My four part-picking menu options were almost identical, so I moved the shared code into one `pickPart` helper method. Adding parts or fixing bugs now happens in one place, not four.

## Future Plans (Version 2)
- Save and load builds to a file
- Budget limit
- RAM and storage parts
- Create custom parts

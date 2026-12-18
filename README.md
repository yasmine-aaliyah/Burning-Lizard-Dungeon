# Burning Lizard Dungeon

A text-based, dungeon crawler inspired by DnD and written in Java

You wake up on a cold stone floor in the dark dungeon with a pounding headache and no memory of how you got there. Pick a class, survive the traps, fight (or bribe) your way past the dungeon's residents, and escape.

- **Video demo:** https://drive.google.com/file/d/1Oiwe4g-Mvt8_2qyPv_X8nNs-Q5YYtx8v/view?usp=drive_link
- **Author:** Yasmine Nur Shafa Aaliyah, GH1039027

---

## How to Run

### Requirements
- Java JDK 21 or newer
- IntelliJ IDEA (recommended), or any terminal with Java installed

### Option 1: IntelliJ IDEA
1. Copy this repository, or download it as a ZIP and extract it.
2. Open the project folder in IntelliJ IDEA.
3. Open `src/Main.java`.
4. Click the green ▶ next to `main` and choose **Run 'Main.main()'**.
5. The game runs in the Run panel at the bottom. Click inside it to type.

### Option 2: Terminal
From the project's root folder:

```bash
javac -d out src/*.java
java -cp out Main
```

---

## How to Play

Everything is controlled by typing a number and pressing **Enter**. If you type anything that isn't on the menu, the game simply asks again.

1. **Create your character:** enter your name and choose one of the four classes
2. **Explore:** each room has its own description, some don't have enemy, some have traps waiting for you
3. **In a room, you can:**
    - Search the room for gold and items
    - Check your bag
    - Use an item (drink potions, equip weapons and armor)
    - Choose a door to another room
4. **Fight or Negotiate:** when you meet an enemy, you can attack, use your class ability, use an item, or try to run away. Some enemies are open to a negotiation...
5. **Goal:** escape the dungeon alive

---

## Features

### Playable Classes

| Class | Playstyle | Ability |
|---|---|---|
| **Paladin** | Tanky, heavy-hitting knight | **Smite**: a powerful bludgeoning strike (limited charges) |
| **Mage** | Fragile glass cannon | **Fireball**: the strongest hit in the game (limited spell slots) |
| **Rogue** | Quick, sneaky, and charming | **Sneak Attack**: weaker, but unlimited |
| **Priest** | Holy support with a very tired god | **Healing Prayer**: heals themselves, burns undead (limited charges) |

### Enemies

| Enemy | Description |
|---|---|
| **Gobi the Goblin** | It stabs, shrieks, and can steals gold from your pockets, it can also be bribed |
| **Soki the Skeleton** | It can reassembles its bones after dying unless its bones are crushed (bludgeoning), burned (fire), or purified (radiant) |
| **Zizi the Zombie** | Mindless zombie who cannot be reasoned with. It bites you, and heals by eating your flesh |
| **Fifi the Fire Dragon** | The final boss. It breathes fire, claws at you, roars, and sometimes gets distracted counting her gold. Sometimes your audacity amuses it |

### Other Mechanics
- **Damage types:** bludgeoning, piercing, fire and radiant damage matter against certain enemies.
- **Items:** health potions (small, medium, big), weapons and armor
- **Traps:** rooms can hold several traps that trigger in order, deal damage, and make you lose gold
- **Negotiation:** a d20 persuasion roll plus a charisma bonus, against a difficulty based on the enemy's wisdom
- **Branching map:** multiple doors leading to different rooms in the dungeon
- **Running away:** a 50% chance to flee back to the previous room
- **Input validation:** every menu rejects invalid input instead of crashing

---

## OOP Concepts Used

| Concept | Where |
|---|---|
| **Inheritance** | `GameCharacter` → `Player` / `Enemy` → `Paladin`, `Mage`, `Rogue`, `Priest`, `Goblin`, `Skeleton`, `Zombie`, `Dragon`. `Item` → `Potion`, `Weapon`, `Armor`. `Room` → `Exit` |
| **Abstraction** | `GameCharacter`, `Player`, `Enemy` and `Item` are abstract. They represent general ideas that should never exist on their own |
| **Polymorphism (overriding)** | `useAbility()`, `takeTurn()`, `use()`, `getAbilityName()` and `announceDeath()` behave differently per class. The `Skeleton` overrides `takeDamage()` to reassemble, the `Priest` overrides `dealDamage()` for holy attacks, and `Exit` overrides `enter()` for the ending |
| **Overloading** | `takeDamage(int)` and `takeDamage(int, String)` in `GameCharacter` |
| **Encapsulation** | All fields are private and can be accessed through getters and setters. Helper methods in `GameManager` are private |
| **Interfaces** | `Negotiable` (enemies that can be talked to) and `Undead`, a marker interface checked with `instanceof` |
| **Composition** | A `Player` has an inventory, a weapon and armor. A `Room` has loot, traps, doors and most of the time; an enemy |

---

## Project Structure

| Class | Purpose |
|---|---|
| `Main` | Start the game |
| `GameManager` | Runs the game: character creation, building the dungeon, the main loop, menus and combat |
| `GameCharacter` | Abstract base for everything that fights: HP, stats, taking and dealing damage, healing |
| `Player` | Abstract base for playable classes: gold, inventory, equipment, persuasion rolls |
| `Paladin`, `Mage`, `Rogue`, `Priest` | The four playable classes and their abilities |
| `Enemy` | Abstract base for enemies, they each decide their own turn |
| `Goblin`, `Skeleton`, `Zombie`, `Dragon` | The dungeon's residents |
| `Negotiable` | Marker Interface for enemies that can be talked to/negotiated with |
| `Undead` | Marker interface for undead enemies |
| `Item` | Abstract base for usable items |
| `Potion`, `Weapon`, `Armor` | Item types |
| `Room` | A location with a description, enemy, loots, traps and doors |
| `Exit` | The final room and ending |
| `Trap` | A trap with damage, a gold change and a description of what happened |
| `Door` | To connect a room to another room, it comes with a description on how it looks |

---

## Class Diagram

<img width="745" height="618" alt="Screenshot (530)" src="https://github.com/user-attachments/assets/9e52da90-99dc-4f6e-954e-8c44147cec07" />

---

## Future Work
- An indication to show which weapon & armor are equipped
- Remove equipped weapon/armor from inventory list to lessen confusion
- A choice to unequip armor or weapon and put it back into inventory
- Non-combat classes (Blacksmith, Cook, Healer) 
- NPCs/quest givers
- More Player class
- More rooms to explore (and ones without traps/enemy, just loot)
- More enemy types (Sirens, Krakens, humans, robots)
- An ice dragon and the Freezing Mountain Range as a second area
- More damage types (cold, acid, lightning)
- Weapon and armor durability
- Spell and scrolls for spellcasters
- A skeleton that can track you between rooms and multi-enemy combat
- Multiplayer

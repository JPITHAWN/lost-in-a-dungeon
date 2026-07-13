# Lost in a Dungeon

A DnD-like text-based game with a simple GUI, built with Java object-oriented programming — get summoned into a dungeon with no warning and escape by collecting 3 keys and reaching the portal.

## Table of Contents

- [Features](#features)
- [Requirements](#requirements)
- [How to Run](#how-to-run)
- [How to Play](#how-to-play)
- [Project Structure](#project-structure)
- [Built With](#built-with)
- [Assumptions Made](#assumptions-made)
- [Unit Testing](#unit-testing)

## Features

- Character customisation
- Dungeon exploration on a 2D grid world moveable system
- Turn-based combat with a type effective system
- Obtainable items and inventory storage
- Random generation of dungeon layouts, enemies, and items
- Random chance used in combat and exploration

## Requirements

- Java (JDK) to compile and run the game
- JUnit Platform Console Standalone `1.9.3` (bundled in `lib/`) — only required if you want to run the unit tests

## How to Run

### Option 1: Run from an IDE

Open and run the `Main.java` file inside the `src` folder.

### Option 2: Compile and run manually

```bash
javac -d out src/*.java
java -cp out Main
```

## How to Play

The game uses a text-based player input system. The main in-game layout will look like this:

```
1. Explore
2. Inventory
3. Stats
4. Map
Enter digit of choice 1-4:
```

Simply type in the digit of your chosen action and press ENTER. Other features like combat, player movement, and inventory follow the same layout. The game catches invalid input errors to keep gameplay smooth. Let your imagination take over as you try to escape the dungeon!

## Project Structure

```
lost-in-a-dungeon/
├── src/               # Game source code (entry point: Main.java)
├── tests/             # Unit tests
├── lib/               # External libraries (JUnit Platform Console Standalone)
├── documentation/     # Project documentation, including unit test results
└── README.md
```

## Built With

- **Java** — core language
- **JUnit Platform Console Standalone 1.9.3** — unit testing

## Assumptions Made

- The game does not have a save feature. If you quit or stop running while in-game, progress will not be saved.
- An external library, `junit-platform-console-standalone-1.9.3.jar`, was used to conduct unit testing.

## Unit Testing

Unit testing was conducted using an external library, `junit-platform-console-standalone-1.9.3.jar`.

To run the unit tests yourself, open the project folder, compile the code, then run the tests:

```bash
cd cs1op-textgame
javac -cp "lib\*" -d out src\*.java tests\*.java
java -jar lib\junit-platform-console-standalone-1.9.3.jar --classpath out --scan-classpath
```

A total of 22 unit tests were created and run, covering all game logic including combat, player creation, dungeon creation, item creation, and player movement. All tests passed in 109ms, with edge cases included in at least one test to ensure functionality. Results can be seen in [Unit Test Results](documentation/Unit_Test_Results.pdf).

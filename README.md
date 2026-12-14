# Petri Lab

A small console simulation of a microbe colony. A `Microbe` eats, spends energy, divides and dies.
A `PetriDish` stores microbes in an array and moves time forward one tick at a time.
Both classes keep their fields private, so invalid values are replaced or rejected.

This is a reference solution prepared to check the assignment specification.

## Compile and run

Java 17 or newer:

    javac -d out src/*.java
    java -cp out Main
    java -cp out PetriTests

## Class diagram

classes.png

## Output

Images rendered from the real console output.

![Main, ticks 0-4](docs/screenshots/main-1.png)
![Main, ticks 5-9](docs/screenshots/main-2.png)
## 3. Screenshots

### Test Results

![Test 1](docs/screenshots/test1.png)

![Test 2](docs/screenshots/test2.png)

![Test 3](docs/screenshots/test3.png)

![Test 4](docs/screenshots/test4.png)

![Test 5](docs/screenshots/test5.png)

![Test 6](docs/screenshots/test6.png)

![Test 7](docs/screenshots/test7.png)

![Test 8](docs/screenshots/test8.png)

![Test 9](docs/screenshots/test9.png)

![Test 10](docs/screenshots/test10.png)
## Questions

**Why is there no setter for species, energy and generation?**
Species never changes, so the field is `final`. Energy may only change through the rules of life
(`eat`, `live`, `divide`); a setter would let any code skip them, for example by reviving a dead
microbe's energy. Generation records ancestry and is set only when a daughter is created.

**Why does `tick()` save `before`?**
`count` grows while daughters are added. `before` fixes which microbes existed at the start of the
tick, so newborns wait until the next one even if the division rule changes. It also gives the
return value: `count - before`.

**One bug and its fix.**
Have been using for each cycle, while working with count, which lead to reading a null slot, fixed it by using for (int i =0; i < count; i++) cycle.

## AI use

Claude for README>MD (not for the questions though), also used it to write PetriTests and Factor Main.java(not fully for main.java, only to factor). Used gemini for the class diagrams, but I drew a rough diagram by hand.


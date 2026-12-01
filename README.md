# Advent of Code 2026

Java 21 project built with Maven. Maven Wrapper is included, so Maven does not need to be installed globally.

## Structure

```text
src/main/java/pl/aoc/
  common/Inputs.java
  day01/part1/Main.java
  day01/part2/Main.java
  ...
  day12/part1/Main.java
  day12/part2/Main.java
src/main/resources/dayXX/
  input.txt
  example.txt
```

Each day and part has its own `Main` class. Shared input-reading code is in `common/Inputs.java`.

## Inputs

Add your personal puzzle input to `src/main/resources/dayXX/input.txt`. These files are ignored by Git and won't be committed. Example files (`example.txt`) are not ignored.

## Run a specific day and part

From the project directory, run the fully qualified `Main` class for the day and part you want. For example, Day 7, Part 2:

```powershell
.\mvnw.cmd -q compile exec:java "-Dexec.mainClass=pl.aoc.day07.part2.Main"
```

Replace `day07` with `day01`–`day12` and `part2` with `part1` or `part2`. For example, Day 1, Part 1 uses `pl.aoc.day01.part1.Main`.

The `-q` option hides Maven's usual log output so the program's output is easier to see. The first run requires internet access to download Maven and dependencies.

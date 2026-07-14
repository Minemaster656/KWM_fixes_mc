# KWM Fixes

Fixes a vanilla `ArrayIndexOutOfBoundsException` in `LeveledPriorityQueue.removeFirstLong()` that occurs when the chunk distance manager's priority queue becomes desynchronized.

## Requirements

- Java 21+
- NeoForge 21.1+

## Build

```bash
JAVA_HOME=/usr/lib/jvm/java-21-openjdk ./gradlew build
```

Jar will be in `build/libs/kwmfixes.jar`.

## Install

Copy the jar to the server's `mods/` directory. Client-side installation is **not** required (`side="SERVER"`).

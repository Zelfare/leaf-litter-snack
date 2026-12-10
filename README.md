# Leaf Litter Snack (Fabric, Minecraft Java 26.3)

Leaf litter is edible: half a hunger icon, 0 saturation.
Right click = eat. Shift + right click = place. Eating while your hunger is full kills you with a (block-safe) explosion.

## Build the jar
1. Install Java 25.
2. Copy gradlew, gradlew.bat and the gradle/ folder from the official Fabric example mod into this folder
   (or run `gradle wrapper --gradle-version 9.6.0` if you have Gradle installed).
3. Run `./gradlew build` (Windows: `gradlew.bat build`).
4. Your mod is `build/libs/leaf-litter-snack-1.0.0.jar` (NOT the -sources jar).

## Use it in Lunar Client
1. Open the Lunar launcher, click the version selector (puzzle icon) and pick Minecraft 26.3.
2. Choose the Fabric add-on.
3. Open its Mods tab and drag `leaf-litter-snack-1.0.0.jar` into the window.
4. If Fabric API isn't already listed there, drag in the Fabric API jar for 26.3 too (0.165.0+26.3 from Modrinth).
5. Launch the game.

## Easiest way
Install Java 25 and Gradle 9.6 (gradle.org/install), then double-click build.bat (Windows) or run ./build.sh (Mac/Linux).
It makes DRAG-THIS-INTO-LUNAR.jar in this folder.

## No installs: let GitHub build it
1. Make a free GitHub account, create a new empty repository.
2. Upload everything in this folder (including the hidden .github folder) to it.
3. Open the repo's Actions tab, wait for "Build mod jar" to go green (a few minutes).
4. Click the run, download the DRAG-THIS-INTO-LUNAR artifact, unzip it, drag the .jar into Lunar.

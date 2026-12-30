# Pro Parking Challenge

A JavaFX driving and parking simulator where you steer vehicles through 8 progressively harder levels, including tighter spaces, diagonal parking spots, and varied starting angles while avoiding obstacles and tracking your completion time, built on a Maven JavaFX template.

<img src="docs/ProParkingChallengeTitlePage.png" alt="Pro Parking Challenge gameplay" width="600" /> 

## Features

- 8 levels with level-specific starting coordinates, angles, and parking zones
- 4 selectable vehicles (`Red Truck`, `Urban Glide`, `Titan Hauler`, `Suncrest Breeze`) with different dimensions, speeds, and turning rates
- Trigonometric steering and movement paired with 8-point pixel-color collision detection (`detect`)
- Per-level `MM:SS` stopwatch, looping background music, and completion/failure sound effects
- Overlay navigation via `ScreenManager` (start, settings, level select, instructions, vehicle info overlays, completed, and failed) 

## Controls

- **Drive / Reverse**: `W` / `S` or `Up` / `Down`
- **Steer**: `A` / `D` or `Left` / `Right` (angle updates relative to forward or reverse motion)
- **Return to Start**: On-screen back button 
## How It Works

1. **Setup & Overlays (`start`)**: Loads audio, level backgrounds, custom font, vehicle sprite, and overlay screens into `ScreenManager`.
2. **Game Loop (`AnimationTimer`)**: Repositions the stopwatch for `currentLevel`, evaluates 8 collision check points (4 corners and 4 midpoints) rotated around the vehicle center, checks whether all 4 corners are inside the active parking spot, and applies keyboard movement when unobstructed.
3. **Level & Vehicle Management (`loadLevel`, `selectLevel`, `selectVehicle`)**: Resets coordinates, rotation, corner flags, stopwatch state, and sound triggers, or swaps vehicle sprite dimensions and handling stats 

<table>
  <thead>
    <tr>
      <th align="center">Gameplay</th>
      <th align="center">Garage</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><img src="docs/ProParkingChallengeLevel6.png" alt="Parking level" /></td>
      <td><img src="docs/ProParkingChallengeGarage.png" alt="Vehicle selection screen" /></td>
    </tr>
  </tbody>
</table>

## Prerequisites & Specs

You need **Apache Maven** and **JavaFX** to build and run this project:

- **JDK**: Java 17+ (`maven.compiler.source` and `maven.compiler.target` are set to `17` in `pom.xml`)
- **JavaFX**: JavaFX 20 modules configured in `pom.xml` (`javafx-controls`, `javafx-fxml`, `javafx-media`) via `javafx-maven-plugin` (`0.0.8`)
- **Build Tool**: Apache Maven (`mvn`)
- **Display & Audio**: Desktop windowing (`953x536` viewport) and audio output for WAV/media playback
- **Optional IDE / Runtime Notes**: VS Code configs in the workspace reference JavaFX 25 SDK paths and `--enable-native-access=javafx.graphics,javafx.media` 

## Project Structure

- `ParkingGame.java` - Main JavaFX `Application`, loop, collision/parking checks, and level/vehicle helpers
- `pom.xml` - Maven build configuration (`org.openjfx:hellofx`, `1.0-SNAPSHOT`), Java 17 compiler settings, JavaFX 20 dependencies, and `mainClass` set to `ParkingGame`
- `.gitignore` - Excludes macOS/Windows system files, compiled classes, logs, IDE metadata, Maven `target/` and `log/` folders, and archives 

## Usage

Run with the Maven JavaFX plugin:

```bash
mvn javafx:run
```

Or build a JAR:

```bash
mvn package
```


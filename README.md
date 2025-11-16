# SpareBB – Production-Ready Outline

Chosen theme: **SpareBB** – accommodation booking for flats, hotel rooms, and villas with rich facilities.

## Structure
- Java sources: `src/main/java/com/university/sparebb/`
- Documentation: `docs/` (UML, user stories, wireframe, sprint notes)
- JavaFX GUI: `GuiApp` (expects data supplied via `DataProvider`)

## Running
### Console/library usage
Use your own bootstrap code to register users and accommodations with `BookingManager.instance()`. A default `InMemoryDataProvider` is present for local runs; replace it with your own provider in production. A console demo is available via `com.university.sparebb.ConsoleDemo`.

### JavaFX GUI
1. Ensure a `DataProvider` implementation is on the classpath (one is bundled: `InMemoryDataProvider`). To override, add your provider and corresponding `META-INF/services/com.university.sparebb.DataProvider` ahead of the bundled one on the classpath.
2. Compile with JavaFX on the module path:
```bash
export PATH_TO_FX=/Users/abdulraheem/Downloads/javafx-sdk-21.0.2/lib  # adjust
javac --module-path \"$PATH_TO_FX\" --add-modules javafx.controls -d out $(find src/main/java -name \"*.java\")
cp -r src/main/resources/* out  # ensure service files are on the classpath
```
3. Run the GUI:
```bash
java --module-path \"$PATH_TO_FX\" --add-modules javafx.controls -cp out com.university.sparebb.GuiApp
```
If no provider is found, the GUI shows a warning and disables booking actions.

### Console demo (sprint 1/2 showcase)
```bash
java --module-path \"$PATH_TO_FX\" --add-modules javafx.controls -cp out com.university.sparebb.ConsoleDemo
```
This uses the bundled provider, attempts bookings, and prints statuses to the console.

## Persistence
- Booking allocations are persisted to `~/.sparebb/bookings.txt` via `FileBookingPersistence` when using the GUI. Format: one line per booking `accommodationId|userId`.
- To plug in a different persistence mechanism, call `BookingManager.instance().setPersistence(...)` with your implementation before performing bookings.

## Key design choices
- **Core domain:** `Accommodation` abstract base with concrete `Flat`, `HotelRoom`, `Villa`; composition with `Facility`; `User` holds loyalty.
- **Booking:** `BookingManager` Singleton coordinates availability, prevents double-booking, and reports statistics.
- **Pluggable data:** `DataProvider` interface allows production code to supply inventory/users without demo seeders.
- **GUI:** JavaFX front end delegates booking to the manager; actions are disabled when no data is supplied.

## Documentation index
- `docs/class-diagram.puml` – UML relationships
- `docs/user-stories.md` – sprint stories and acceptance hints
- `docs/design-rationale.md` – OOP/pattern choices and sprint mapping
- `docs/gui-wireframe.md` – JavaFX screen sketch with interactions
- `docs/conclusion.md` – paradigm reflections

## Academic note
No bundled demo data. Provide your own `DataProvider` and cite any external sources you use in IEEE style. AI assistance recorded in commit history. Review before submission.

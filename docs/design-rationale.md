# Design Rationale

## Theme selection
SpareBB was chosen to showcase varied accommodation types (urban flats, serviced hotel rooms, villas) and to make composition via facilities meaningful.

## OOP and patterns
- **Abstraction/Polymorphism:** `Accommodation` defines booking API; `Flat`, `HotelRoom`, `Villa` override `listing()` and `type()` for specialised behaviour.
- **Encapsulation:** All fields are private, exposed via accessors; booking state is guarded and thread-safe (`synchronized`) inside `Accommodation`.
- **Composition:** Facilities are injected as a `List<Facility>` so the same facility can be shared or private per item; this illustrates association without deep inheritance.
- **Singleton pattern:** `BookingManager` centralises inventory and booking state so backends and GUI reuse one source of truth. It returns small `BookingResult` objects for user-friendly feedback.
- **Pluggable data:** `DataProvider` (ServiceLoader) lets production wiring supply inventory/users from any source without shipping demo seed data in production code.
- **Persistence:** `BookingPersistence` abstraction with a default file-backed implementation persists booking allocations between runs; GUI wires it in.

## Sprint mapping
- **Sprint 1:** Domain classes, constructors, properties, listing methods, plus console demo via `Main`.
- **Sprint 2:** Booking logic, unavailability messaging, three users/items, loyalty counter, central manager (Singleton) as required design pattern.
- **Sprint 3:** JavaFX `GuiApp` presents items, buttons for booking/release, and dynamic status label. The GUI delegates to the same booking manager to avoid duplication and disables booking actions when no data is supplied.

## Functional constructs
- Streams filter and sort availability, aggregate loyalty points, and build printable summaries. The GUI uses the same manager outputs to stay declarative.

## Extensibility considerations
- Loyalty points enable a future rewards scheme (discount tiers, bonus facilities).
- Facilities are reusable or private, allowing new item types (e.g., sofa bed) without changing booking logic.
- Booking state is thread-safe on the accommodation instance, allowing future REST or multi-threaded controllers.

## Testing ideas
- Unit: booking success/failure, release guard, facility immutability, statistics aggregation.
- Integration: GUI buttons should update status label and list cell text; console demo outputs expected unavailability message.

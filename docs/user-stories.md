# User Stories (Sprints 1–3)

1. As a **traveller**, I want to view available accommodation with clear facilities so that I can pick a place that fits my needs.  
   - Acceptance: `Main` prints listings with facilities; GUI shows title and status per item.

2. As a **traveller**, I want to book an item and be told if it is unavailable so that I can choose an alternative quickly.  
   - Acceptance: booking the same item twice returns an “already booked” message.

3. As a **traveller**, I want to release my booking so that I can free it for someone else or change plans.  
   - Acceptance: release only works for the booking owner; status returns to “Available.”

4. As a **platform owner**, I want accurate counts of availability and loyalty points so I can measure engagement.  
   - Acceptance: `BookingManager.statistics()` shows available inventory and total loyalty points.

5. As a **user**, I want simple buttons in a GUI to book or release items so that I do not need to use the console.  
   - Acceptance: JavaFX `GuiApp` buttons book/release the selected item for the chosen user and update status text.

6. Advanced idea: As a **loyal guest**, I want to earn points per booking so that I feel rewarded.  
   - Acceptance: points increment automatically on each booking.

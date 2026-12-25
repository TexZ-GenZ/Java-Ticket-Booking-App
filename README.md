# Java Ticket Booking App

A small console-based train ticket booking application written in Java.

## Functional requirements

- Sign up with a username and password, then log in and log out.
- Search trains by source and destination station. The source must come before the destination on the route.
- View the seat layout and book an available seat.
- View booking history, including active and cancelled tickets.
- Cancel a ticket and make its seat available again.
- Save train, user, and ticket data as JSON files under `app/src/main/java/ticketBooking/localDb/`.

Each train has 8 rows and 4 seats per row. In the seat grid, `0` means available and `1` means booked. Usernames and station names are entered as single words.

## Requirements

- JDK 21 or a compatible Gradle Java toolchain.
- PowerShell on Windows (commands below use the Gradle wrapper).
****
## Run in VS Code

1. Open the repository root folder in VS Code.
2. Open `app/src/main/java/ticketBooking/App.java`.
3. Run its `main` method.

The JSON paths used by the app are relative to the repository root, so the launch configuration must use the repository root as its working directory. If the app reports that it cannot find a JSON file, check the working directory.

To run with Gradle, configure the `:app:run` task to use the repository root as its working directory, then run `.\gradlew.bat :app:run` from the repository root.

## Use

1. Choose **Sign Up** to create an account, then **Login**.
2. Choose **Search Trains**, enter the source and destination, and select a train.
3. Choose **Book a Seat**, then enter the row and seat numbers shown in the seat grid.
4. Use **Fetch Bookings** to view booking history or **Cancel a Booking** to cancel a ticket.
5. Choose **Exit** to log out and close the application.

## Tests

Run the app tests from the repository root:

```powershell
.\gradlew.bat :app:test
```

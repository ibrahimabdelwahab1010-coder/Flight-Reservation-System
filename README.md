# Flight Reservation System (Java + Swing)

## Run
    cd src
    javac *.java
    java MainFrame

## OOP concepts map (for the exam form)
| Concept          | Where                                                                 |
|------------------|-----------------------------------------------------------------------|
| Classes & Objects| Flight, Passenger, Booking, ReservationSystem                         |
| Encapsulation    | private fields + getters/setters with validation (Person, Flight)     |
| Inheritance      | Passenger/Agent extend Person; Economy/Business/FirstClass extend Ticket |
| Abstraction      | abstract Person, abstract Ticket, interface Priced                    |
| Polymorphism     | calculatePrice() / getTicketClass() / getRole() overridden            |
| GUI (Bonus)      | MainFrame (Swing, 4 tabs)                                             |

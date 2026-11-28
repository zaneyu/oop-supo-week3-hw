# Class diagram

```mermaid
classDiagram
    class Game {
        -Pet pet
        -PetView view
        +run() void
        +createPet(PetView view)$ Pet
        +main(String[] args) void
    }

    class PetView {
        <<interface>>
        +showStatus(Pet p) void
        +showMessage(String msg) void
        +ask(String prompt) String
    }

    class TextView {
        -Scanner in
        +showStatus(Pet p) void
        +showMessage(String msg) void
        +ask(String prompt) String
    }

    class Pet {
        <<abstract>>
        -String name
        -int hunger
        -int energy
        -int happiness
        -int health
        +create(String type, String name)$ Pet
        +feed() String
        +play() String
        +sleep() String
        +tick() void
        #change(int dHunger, int dEnergy, int dHappy, int dHealth) void
        +isAlive() boolean
        +mood() String
        +getName() String
        +getHunger() int
        +getEnergy() int
        +getHappiness() int
        +getHealth() int
        +special()* String
        +toString() String
    }

    class PetException {
        +PetException(String message)
    }

    class TooTiredException {
        +TooTiredException(String message)
    }

    class Dog {
        +special() String
    }

    class Fish {
        +feed() String
        +special() String
    }

    class Ninja {
        +special() String
    }

    Game --> Pet : looks after
    Game --> PetView : uses
    TextView ..|> PetView
    Dog --|> Pet
    Fish --|> Pet
    Ninja --|> Pet
    Pet ..> Dog : creates
    Pet ..> Fish : creates
    Pet ..> Ninja : creates
    Game ..> PetException : catches
    Pet ..> PetException : throws
    PetException --|> Exception
    TooTiredException --|> PetException
```

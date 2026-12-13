# Zambeze Restaurant
A restaurant management system made in Java. A simple app that takes orders, sends to the kitchen and shows the status and the payment situation.

## Features included
- It shows the menu with food and drinks;
- Creates an order and adds items to it;
- Pay for an order;
- Sends the order to the kitchen, that prepares it and updates the current status in the background;
- Saves receipts to a file

## App Screenshot
![App screenshot](screenshot.png)
## Technologies used
- Java [JDK 27];
- JavaFX;
- Maven;
- IntelliJ IDEA;

## Project Structure

| Class  | Purpose |
| ------------- | ------------- |
| `MenuItem`  | It is the parent class for everything inside the menu. It stores name and price and requires that every class provide a description  |
| `Food`  | This class contains a menu item that describes the food available. It also indicates whether a specific meal is gluten-free or not|
| `Beverages` | A menu item that stores drinks size and describes itself with it.|
| `Order` | This class holds the the menu item the user has chosen, calculates the total and can be paid. It will reject a new item from the same user if this has paid already.|
| `Payable`  | It is an Interface that requires a class to provide `pay` and `isPaid` which is implemented by `Order`|
| `ZambezeRestaurant`  | Manages the restaurant menu and creates and keeps tracks of orders. |
|`Kitchen` | Prepare an order item in the background and reports its status|
|`ReceiptManager`| Save finished orders as receipts in a file called `receipts.txt` and reads them back|
|`InvalidOrder` |It is an exception thrown when an order change is not allowed, such as adding a item after paying for the order|
| `RestaurantApp` |The JavaFX window where the user views the menu, adds an order, send to the kitchen, pays and saves the receipt. |

## OOP concepts used
- **Encapsulation**: it was used for ``name``, ``price``, `ìtems` and `paid`. All of these fields are private and can only be accessed through methods.
- **Inheritance**: ``Food``, `Beverages` extend `MenuItem` and reuse its name and price.
- **Polymorphism**: `Order` and `ZambezeRestaurant` hold items from `MenuItem` and each calles their own "getDescription()"
- **Abstraction**: `MenuItem` is an abstract class with an abstract method and an `Interface` named `Payable`.
- **Exception Handling**: `InvalidOrder` exception is thrown and handled with a `try/catch`.
- **Fileo I/O**: `ReceiptManager` writes and reads receipts inside of `receipts.txt`
- **Concurrency**: `Kitchen` runs simultaneously with `ExecutorService` thread pool, with a thread-safe counter `AtomicInteger`
- **GUI**: `RestaurantApp`is built with JavaFX.
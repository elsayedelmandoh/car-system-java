# car-system-java

A Java exercise in classes and inheritance: a car agency that lists its cars and rents or sells them, with employees and customers modelled as people.

## What is in it
`CarAgency.java` holds the whole program, with every class in the one file:
- `Car` - model, price, availability, and `rentCar()`, `buyCar()`, `displayCarInfo()`
- `Person` - a name
- `Employee extends Person` - adds `employeeID`
- `Customer extends Person` - adds `customerID`
- `CarAgency` - the three lists and the console menu

## Run it
```bash
javac CarAgency.java
java CarAgency
```
The `.class` files in the repo are compiled from the same source.

## The menu
The agency starts with two cars (Sedan 25000, SUV 35000), one employee (John, 101) and one customer (Alice, 201):

```
Welcome to the Car Agency!
1. Display Cars
2. Buy/Rent a Car
3. Exit
```

Option 2 asks for the car number, then offers Rent / Buy / Back. Renting marks the car unavailable, and a second rent attempt is refused because `rentCar()` checks the flag first.

## Other files
| file | what it is |
|---|---|
| `documentation.docx` | write-up of the classes |
| `source code.docx` | the source as a document |
| `source code and output.docx`, `source code and output.pdf` | source plus the console output |
| `output1.png`, `output2.png` | screenshots of the running menu |

## Author

Elsayed Elmandoh - NLP/LLM Engineer - [elsayedelmandoh.github.io](https://elsayedelmandoh.github.io/)

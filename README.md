# 🏭 Mechanical Management System

**Group Name:** ICasiDUso  
**Group Members:** Coldani Andrea, Colonetti Fabio

Development of a **Spring Boot** application for managing a mechanic workshop, with the ability to perform operations on vehicles (cars or motorcycles), along with their respective owners and parts.

All business logic is exposed through a **Facade** layer that coordinates: validation, factories, services, entity and relationships.



## 1️⃣ - 🛠️ Technologies Used and Requirements

- Java 17
- Spring Boot
- Spring Data JPA (Hibernate)
- Maven 3.8
- Relational Database (H2)


## 2️⃣ - 🚀 Installation & Execution

#### 1️. Clone the project

```bash
git clone https://gitlab.com/f.colonetti/2025_assignment3_orm_officina

cd <project-folder>
```
#### 2. Build the project

```bash
mvn clean install
```

#### 3. Run the application

```bash
mvn spring-boot:run
```


## 3️⃣ - ⚙️ Functionalities

### 📌 Notes about values
- ```licensePlate```, ```phoneNumber```, ```id``` as **primary keys** must be unique.

- ```licensePlate``` for **car** must be like "AA111AA"

- ```licensePlate``` for **motorcycle** must be like "AA111AA" or "AA1111"

- ```phoneNumber``` must contain exactly 10 digits.

- ```Price```, ```kilometers```, ```engineCapacity``` must be > 0.

- Required ```enum``` values cannot be **null**.

- ```Enums.CarType``` can be: ***{SUV, SEDAN, SPORT}***

- ```Enums.MotorcycleNeededLicence``` can be: ***{AM, A1, A2, A}***

- ```Enums.MotorcycleType``` can be: ***{NAKED, CRUISER, OFFROAD, SPORT}***

- ```Enums.VehiclePowerSupply``` can be: ***{DIESEL, GASOLINE, HYBRID, ELECTRIC}***

### 🛠️ Create

#### Create Car

```java
createCar(
  String licensePlate,
  String model,
  String brand,
  int engineCapacity,
  int regYear,
  int kilometers,
  float price,
  Enums.VehiclePowerSupply powerSupply,
  byte doorsNumber,
  byte seatsNumber,
  Enums.CarType carType,
  String phoneNumber,
  String name,
  String surname
)
```

#### Create Motorcycle
```java
createMotorcycle(
  String licensePlate,
  String model,
  String brand,
  int engineCapacity,
  int regYear,
  int kilometers,
  float price,
  Enums.VehiclePowerSupply powerSupply,
  Boolean hasTrunk,
  Boolean hasRearSeat,
  Enums.MotorcycleNeededLicence neededLicence,
  Enums.MotorcycleType motorcycleType,
  String phoneNumber,
  String name,
  String surname
)

```

#### Create Piece
```java
createPiece(int id, String name, float price, int inStock)
```
### 🔍 Read

#### Read Vehicle
```java
readVehicle(String licensePlate)
```

#### Read Owner
```java
readOwner(String phoneNumber)
```

#### Read Piece
```java
readPiece(int id)
```

### ✏️ ️️Update
Primary keys are never modified during updates.

#### Update Car
```java
updateCar(
  String licensePlate,
  String model,
  String brand,
  int engineCapacity,
  int regYear,
  int kilometers,
  float price,
  Enums.VehiclePowerSupply powerSupply,
  byte doorsNumber,
  byte seatsNumber,
  Enums.CarType carType
)
```

#### Update Motorcycle
```java
updateMotorcycle(
  String licensePlate,
  String model,
  String brand,
  int engineCapacity,
  int regYear,
  int kilometers,
  float price,
  Enums.VehiclePowerSupply powerSupply,
  boolean hasTrunk,
  boolean hasRearSeat,
  Enums.MotorcycleNeededLicence neededLicence,
  Enums.MotorcycleType motorcycleType
)

```

#### Update Owner
```java
updateOwner(String phoneNumber, String name, String surname)
```

#### Update Piece
```java
updatePiece(int id, String name, float price, int inStock)
```

### ❌ Delete

#### Delete Vehicle
```java
deleteVehicle(String licensePlate)
```

#### Delete Piece
```java
deletePiece(int id)
```

### 🔗 Relationship operations

Relationships are explicitly cleaned before delete operations.

#### Piece-Vehicle
```java
associatePieceToVehicle(String licensePlate, int pieceID)
```

#### Piece-Piece
```java
associatePieceToPiece(int pieceID1, int pieceID2)
```

### 🧐 Search Operations

#### Owner and Piece from Vehicle
```java
searchOwnerAndPieces(String licensePlate)
```

## 4️⃣ - 🌱 Possible Extensions

- Add REST controllers

- Connect a React frontend

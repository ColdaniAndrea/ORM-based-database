package it.ICasiDUso.mechanical.cli;

import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.data.util.Pair;
import org.springframework.stereotype.Component;

import it.ICasiDUso.mechanical.entity.OwnerEntity;
import it.ICasiDUso.mechanical.entity.PieceEntity;
import it.ICasiDUso.mechanical.entity.VehicleEntity;
import it.ICasiDUso.mechanical.facade.Facade;
import it.ICasiDUso.mechanical.utils.Enums;

@Component
@Profile("!test")
public class Cli implements CommandLineRunner {

    private final Scanner scanner = new Scanner(System.in);

    @Autowired
    private Facade facade;

    public Cli() {
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("\n\nWELCOME TO MECHANICAL DATABASE!");

        System.out.println(
                "\nAVAILABLE COMMANDS:\n" +
                        "   create_car\n" +
                        "   create_motorcycle\n" +
                        "   create_piece\n" +
                        "   update_car\n" +
                        "   update_motorcycle\n" +
                        "   update_owner\n" +
                        "   update_piece\n" +
                        "   read_vehicle\n" +
                        "   read_owner\n" +
                        "   read_piece\n" +
                        "   delete_vehicle\n" +
                        "   delete_piece\n" +
                        "   search_owner_and_pieces\n" +
                        "   associate_piece_to_vehicle\n" +
                        "   associate_piece_to_piece\n" +
                        "   exit\n\n");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine();

            try {
                switch (input.toLowerCase()) {
                    case "create_car":
                        createCar();
                        break;
                    case "create_motorcycle":
                        createMotorcycle();
                        break;
                    case "create_piece":
                        createPiece();
                        break;
                    case "update_car":
                        updateCar();
                        break;
                    case "update_motorcycle":
                        updateMotorcycle();
                        break;
                    case "update_owner":
                        updateOwner();
                        break;
                    case "update_piece":
                        updatePiece();
                        break;
                    case "read_vehicle":
                        readVehicle();
                        break;
                    case "read_owner":
                        readOwner();
                        break;
                    case "read_piece":
                        readPiece();
                        break;
                    case "delete_vehicle":
                        deleteVehicle();
                        break;
                    case "delete_piece":
                        deletePiece();
                        break;
                    case "search_owner_and_pieces":
                        searchOwnerAndPieces();
                        break;
                    case "associate_piece_to_vehicle":
                        associatePieceToVehicle();
                        break;
                    case "associate_piece_to_piece":
                        associatePieceToPiece();
                        break;
                    case "exit":
                        System.out.println("Exit...");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Command not allowed");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void createCar() {
        System.out.println("Creating a new car...");

        System.out.print("License Plate: ");
        String licensePlate = scanner.nextLine();

        System.out.print("Model: ");
        String model = scanner.nextLine();

        System.out.print("Brand: ");
        String brand = scanner.nextLine();

        System.out.print("Engine Capacity (cc): ");
        int engineCapacity = Integer.parseInt(scanner.nextLine());

        System.out.print("Registration Year: ");
        int regYear = Integer.parseInt(scanner.nextLine());

        System.out.print("Kilometers: ");
        int kilometers = Integer.parseInt(scanner.nextLine());

        System.out.print("Price: ");
        float price = Float.parseFloat(scanner.nextLine());

        System.out.print("Power Supply (GASOLINE, DIESEL, ELECTRIC, HYBRID): ");
        Enums.VehiclePowerSupply powerSupply = Enums.VehiclePowerSupply.valueOf(scanner.nextLine().toUpperCase());

        System.out.print("Number of Doors: ");
        byte doorsNumber = Byte.parseByte(scanner.nextLine());

        System.out.print("Number of Seats: ");
        byte seatsNumber = Byte.parseByte(scanner.nextLine());

        System.out.print("Car Type (SEDAN, SUV, SPORT): ");
        Enums.CarType carType = Enums.CarType.valueOf(scanner.nextLine().toUpperCase());

        System.out.print("Owner Phone Number: ");
        String phoneNumber = scanner.nextLine();

        System.out.print("Owner Name: ");
        String name = scanner.nextLine();

        System.out.print("Owner Surname: ");
        String surname = scanner.nextLine();

        facade.createCar(licensePlate, model, brand, engineCapacity, regYear, kilometers,
                price, powerSupply, doorsNumber, seatsNumber, carType,
                phoneNumber, name, surname);

        System.out.println("Car created successfully!");
    }

    private void createMotorcycle() {
        System.out.println("Creating a new motorcycle...");

        System.out.print("License Plate: ");
        String licensePlate = scanner.nextLine();

        System.out.print("Model: ");
        String model = scanner.nextLine();

        System.out.print("Brand: ");
        String brand = scanner.nextLine();

        System.out.print("Engine Capacity (cc): ");
        int engineCapacity = Integer.parseInt(scanner.nextLine());

        System.out.print("Registration Year: ");
        int regYear = Integer.parseInt(scanner.nextLine());

        System.out.print("Kilometers: ");
        int kilometers = Integer.parseInt(scanner.nextLine());

        System.out.print("Price: ");
        float price = Float.parseFloat(scanner.nextLine());

        System.out.print("Power Supply (GASOLINE, DIESEL, ELECTRIC, HYBRID): ");
        Enums.VehiclePowerSupply powerSupply = Enums.VehiclePowerSupply.valueOf(scanner.nextLine().toUpperCase());

        System.out.print("Has Trunk? (true/false): ");
        Boolean hasTrunk = Boolean.parseBoolean(scanner.nextLine());

        System.out.print("Has Rear Seat? (true/false): ");
        Boolean hasRearSeat = Boolean.parseBoolean(scanner.nextLine());

        System.out.print("Needed Licence (A1, A2, A, AM): ");
        Enums.MotorcycleNeededLicence neededLicence = Enums.MotorcycleNeededLicence
                .valueOf(scanner.nextLine().toUpperCase());

        System.out.print("Motorcycle Type (SPORT, CRUISER, OFFROAD, NAKED): ");
        Enums.MotorcycleType motorcycleType = Enums.MotorcycleType.valueOf(scanner.nextLine().toUpperCase());

        System.out.print("Owner Phone Number: ");
        String phoneNumber = scanner.nextLine();

        System.out.print("Owner Name: ");
        String name = scanner.nextLine();

        System.out.print("Owner Surname: ");
        String surname = scanner.nextLine();

        facade.createMotorcycle(licensePlate, model, brand, engineCapacity, regYear, kilometers,
                price, powerSupply, hasTrunk, hasRearSeat, neededLicence,
                motorcycleType, phoneNumber, name, surname);

        System.out.println("Motorcycle created successfully!");
    }

    private void createPiece() {
        System.out.println("Creating a new piece...");

        System.out.print("ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Price: ");
        float price = Float.parseFloat(scanner.nextLine());

        System.out.print("In Stock: ");
        int inStock = Integer.parseInt(scanner.nextLine());

        facade.createPiece(id, name, price, inStock);

        System.out.println("Piece created successfully!");
    }

    private void updateCar() {
        System.out.println("Updating a car...");

        System.out.print("License Plate: ");
        String licensePlate = scanner.nextLine();

        System.out.print("Model: ");
        String model = scanner.nextLine();

        System.out.print("Brand: ");
        String brand = scanner.nextLine();

        System.out.print("Engine Capacity (cc): ");
        int engineCapacity = Integer.parseInt(scanner.nextLine());

        System.out.print("Registration Year: ");
        int regYear = Integer.parseInt(scanner.nextLine());

        System.out.print("Kilometers: ");
        int kilometers = Integer.parseInt(scanner.nextLine());

        System.out.print("Price: ");
        float price = Float.parseFloat(scanner.nextLine());

        System.out.print("Power Supply (GASOLINE, DIESEL, ELECTRIC, HYBRID): ");
        Enums.VehiclePowerSupply powerSupply = Enums.VehiclePowerSupply.valueOf(scanner.nextLine().toUpperCase());

        System.out.print("Number of Doors: ");
        byte doorsNumber = Byte.parseByte(scanner.nextLine());

        System.out.print("Number of Seats: ");
        byte seatsNumber = Byte.parseByte(scanner.nextLine());

        System.out.print("Car Type (SEDAN, SUV, SPORT): ");
        Enums.CarType carType = Enums.CarType.valueOf(scanner.nextLine().toUpperCase());

        facade.updateCar(licensePlate, model, brand, engineCapacity, regYear, kilometers,
                price, powerSupply, doorsNumber, seatsNumber, carType);

        System.out.println("Car updated successfully!");
    }

    private void updateMotorcycle() {
        System.out.println("Updating a motorcycle...");

        System.out.print("License Plate: ");
        String licensePlate = scanner.nextLine();

        System.out.print("Model: ");
        String model = scanner.nextLine();

        System.out.print("Brand: ");
        String brand = scanner.nextLine();

        System.out.print("Engine Capacity (cc): ");
        int engineCapacity = Integer.parseInt(scanner.nextLine());

        System.out.print("Registration Year: ");
        int regYear = Integer.parseInt(scanner.nextLine());

        System.out.print("Kilometers: ");
        int kilometers = Integer.parseInt(scanner.nextLine());

        System.out.print("Price: ");
        float price = Float.parseFloat(scanner.nextLine());

        System.out.print("Power Supply (GASOLINE, DIESEL, ELECTRIC, HYBRID): ");
        Enums.VehiclePowerSupply powerSupply = Enums.VehiclePowerSupply.valueOf(scanner.nextLine().toUpperCase());

        System.out.print("Has Trunk? (true/false): ");
        boolean hasTrunk = Boolean.parseBoolean(scanner.nextLine());

        System.out.print("Has Rear Seat? (true/false): ");
        boolean hasRearSeat = Boolean.parseBoolean(scanner.nextLine());

        System.out.print("Needed Licence (A1, A2, A, AM): ");
        Enums.MotorcycleNeededLicence neededLicence = Enums.MotorcycleNeededLicence
                .valueOf(scanner.nextLine().toUpperCase());

        System.out.print("Motorcycle Type (SPORT, CRUISER, OFFROAD, NAKED): ");
        Enums.MotorcycleType motorcycleType = Enums.MotorcycleType.valueOf(scanner.nextLine().toUpperCase());

        facade.updateMotorcycle(licensePlate, model, brand, engineCapacity, regYear, kilometers,
                price, powerSupply, hasTrunk, hasRearSeat, neededLicence, motorcycleType);

        System.out.println("Motorcycle updated successfully!");
    }

    private void updateOwner() {
        System.out.println("Updating an owner...");

        System.out.print("Phone Number: ");
        String phoneNumber = scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Surname: ");
        String surname = scanner.nextLine();

        facade.updateOwner(phoneNumber, name, surname);

        System.out.println("Owner updated successfully!");
    }

    private void updatePiece() {
        System.out.println("Updating a piece...");

        System.out.print("ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Price: ");
        float price = Float.parseFloat(scanner.nextLine());

        System.out.print("In Stock: ");
        int inStock = Integer.parseInt(scanner.nextLine());

        facade.updatePiece(id, name, price, inStock);

        System.out.println("Piece updated successfully!");
    }

    private void readVehicle() {
        System.out.print("License Plate: ");
        String licensePlate = scanner.nextLine();

        VehicleEntity vehicle = facade.readVehicle(licensePlate);

        if (vehicle != null) {
            System.out.println("Vehicle found: " + vehicle.toString());
        } else {
            System.out.println("Vehicle not found");
        }
    }

    private void readOwner() {
        System.out.print("Phone Number: ");
        String phoneNumber = scanner.nextLine();

        OwnerEntity owner = facade.readOwner(phoneNumber);

        if (owner != null) {
            System.out.println("Owner found: " + owner.toString());
        } else {
            System.out.println("Owner not found");
        }
    }

    private void readPiece() {
        System.out.print("ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        PieceEntity piece = facade.readPiece(id);

        if (piece != null) {
            System.out.println("Piece found: " + piece.toString());
        } else {
            System.out.println("Piece not found");
        }
    }

    private void deleteVehicle() {
        System.out.print("License Plate: ");
        String licensePlate = scanner.nextLine();

        facade.deleteVehicle(licensePlate);

        System.out.println("Vehicle deleted successfully!");
    }

    private void deletePiece() {
        System.out.print("ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        facade.deletePiece(id);

        System.out.println("Piece deleted successfully!");
    }
    
    private void searchOwnerAndPieces() {
        System.out.print("License Plate: ");
        String licensePlate = scanner.nextLine();

        Pair<OwnerEntity, List<PieceEntity>> result = facade.searchOwnerAndPieces(licensePlate);

        if (result != null) {
            System.out.println("Owner: " + result.getFirst().toString());
            System.out.println("Pieces: ");
            for (var piece : result.getSecond()) {
                System.out.println("    " + piece.toString());
            }
        } else {
            System.out.println("No data found");
        }
    }

    private void associatePieceToVehicle() {
        System.out.print("License Plate: ");
        String licensePlate = scanner.nextLine();

        System.out.print("Piece ID: ");
        int pieceID = Integer.parseInt(scanner.nextLine());

        facade.associatePieceToVehicle(licensePlate, pieceID);

        System.out.println("Piece associated to vehicle successfully!");
    }

    private void associatePieceToPiece() {
        System.out.print("First Piece ID: ");
        int pieceID1 = Integer.parseInt(scanner.nextLine());

        System.out.print("Second Piece ID: ");
        int pieceID2 = Integer.parseInt(scanner.nextLine());

        facade.associatePieceToPiece(pieceID1, pieceID2);

        System.out.println("Pieces associated successfully!");
    }
}
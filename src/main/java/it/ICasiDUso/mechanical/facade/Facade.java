package it.ICasiDUso.mechanical.facade;

import java.util.List;
import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Pair;
import org.springframework.stereotype.Component;
import it.ICasiDUso.mechanical.entity.CarEntity;
import it.ICasiDUso.mechanical.entity.MotorcycleEntity;
import it.ICasiDUso.mechanical.entity.OwnerEntity;
import it.ICasiDUso.mechanical.entity.PieceEntity;
import it.ICasiDUso.mechanical.entity.VehicleEntity;
import it.ICasiDUso.mechanical.factory.OwnerFactory;
import it.ICasiDUso.mechanical.factory.PieceFactory;
import it.ICasiDUso.mechanical.factory.VehicleFactory;
import it.ICasiDUso.mechanical.service.CarService;
import it.ICasiDUso.mechanical.service.MotorcycleService;
import it.ICasiDUso.mechanical.service.OwnerService;
import it.ICasiDUso.mechanical.service.PieceService;
import it.ICasiDUso.mechanical.service.VehicleService;
import it.ICasiDUso.mechanical.utils.Enums;
import jakarta.persistence.EntityExistsException;
import org.springframework.transaction.annotation.Transactional;
import it.ICasiDUso.mechanical.helper.LicensePlateValidator;
import it.ICasiDUso.mechanical.helper.PhoneNumberValidator;

@Component
public class Facade {

    @Autowired
    private VehicleService vehicleService;
    @Autowired
    private OwnerService ownerService;
    @Autowired
    private PieceService pieceService;
    @Autowired
    private CarService carService;
    @Autowired
    private MotorcycleService motorcycleService;

    // ---- CRUD OPERATIONS ----

    @Transactional
    public void createCar(String licensePlate, String model, String brand,
            int engineCapacity, int regYear, int kilometers, float price, Enums.VehiclePowerSupply powerSupply,
            byte doorsNumber, byte seatsNumber, Enums.CarType carType, String phoneNumber,
            String name, String surname) {

        validateOrderInput(licensePlate, model, brand, engineCapacity, regYear, kilometers, price, powerSupply);
        LicensePlateValidator.isValidLicensePlateCar(licensePlate);
        if (doorsNumber <= 2 || doorsNumber > 8)
            throw new IllegalArgumentException("Doors number must be between 2 and 8");
        if (seatsNumber <= 0 || seatsNumber > 10)
            throw new IllegalArgumentException("Seats number must between 2 and 10");
        Objects.requireNonNull(carType, "carType is required for car");

        CarEntity car = VehicleFactory.createCar(licensePlate, model, brand, engineCapacity,
                regYear, kilometers, price, powerSupply, doorsNumber, seatsNumber, carType);
        OwnerEntity owner = createOwner(phoneNumber, name, surname);

        // create the relationship beetween owner and vehicle
        car.setOwner(owner);
        owner.addVehicles(car);

        // saves also the vehicle with cascade
        ownerService.save(owner);
    }

    @Transactional
    public void createMotorcycle(String licensePlate, String model, String brand,
            int engineCapacity, int regYear, int kilometers, float price, Enums.VehiclePowerSupply powerSupply,
            Boolean hasTrunk, Boolean hasRearSeat, Enums.MotorcycleNeededLicence neededLicence,
            Enums.MotorcycleType motorcycleType, String phoneNumber, String name, String surname) {

        validateOrderInput(licensePlate, model, brand, engineCapacity, regYear, kilometers, price, powerSupply);
        LicensePlateValidator.isValidLicensePlateMotorcycle(licensePlate);
        Objects.requireNonNull(hasTrunk, "hasTrunk is required");
        Objects.requireNonNull(hasRearSeat, "hasRearSeat is required");
        Objects.requireNonNull(neededLicence, "neededLicence is required");
        Objects.requireNonNull(motorcycleType, "motorcycleType is required");

        MotorcycleEntity motorcycle = VehicleFactory.createMotorcycle(licensePlate, model, brand, engineCapacity,
                regYear, kilometers, price, powerSupply, hasTrunk, hasRearSeat, neededLicence, motorcycleType);

        OwnerEntity owner = readOwner(phoneNumber);
        if (owner == null)
            owner = createOwner(phoneNumber, name, surname);

        // Create the relationship beetween owner and vehicle
        motorcycle.setOwner(owner);
        owner.addVehicles(motorcycle);

        // saves also the vehicle with cascade
        ownerService.save(owner);
    }

    @Transactional
    public void createPiece(int id, String name, float price, int inStock) {
        Objects.requireNonNull(id, "id is required");
        Objects.requireNonNull(name, "name is required");
        Objects.requireNonNull(price, "price is required");
        Objects.requireNonNull(inStock, "inStock is required");

        PieceEntity piece = PieceFactory.createPiece(id, name, price, inStock);

        pieceService.save(piece);
    }

    @Transactional(readOnly = true)
    public VehicleEntity readVehicle(String licensePlate) {
        return vehicleService.findById(licensePlate);
    }

    @Transactional(readOnly = true)
    public OwnerEntity readOwner(String phoneNumber) {
        PhoneNumberValidator.validatePhoneNumber(phoneNumber);
        return ownerService.findById(phoneNumber);
    }

    @Transactional(readOnly = true)
    public PieceEntity readPiece(int id) {
        return pieceService.findById(id);
    }

    @Transactional
    public void updateCar(String licensePlate, String model, String brand,
            int engineCapacity, int regYear, int kilometers, float price, Enums.VehiclePowerSupply powerSupply,
            byte doorsNumber, byte seatsNumber, Enums.CarType carType) {

        carService.updateCar(licensePlate, model, brand, engineCapacity, regYear, kilometers, price, powerSupply,
                doorsNumber, seatsNumber, carType);
    }

    @Transactional
    public void updateMotorcycle(String licensePlate, String model, String brand,
            int engineCapacity, int regYear, int kilometers, float price, Enums.VehiclePowerSupply powerSupply,
            boolean hasTrunk, boolean hasRearSeat, Enums.MotorcycleNeededLicence neededLicence,
            Enums.MotorcycleType motorcycleType) {

        motorcycleService.updateMotorcycle(licensePlate, model, brand, engineCapacity, regYear, kilometers, price,
                powerSupply,
                hasTrunk, hasRearSeat, neededLicence, motorcycleType);
    }

    @Transactional
    public void updateOwner(String phoneNumber, String name, String surname) {
        ownerService.updateOwner(phoneNumber, name, surname);
    }

    @Transactional
    public void updatePiece(int id, String name, float price, int inStock) {
        pieceService.updateOwner(id, name, price, inStock);
    }

    @Transactional
    public void deleteVehicle(String licensePlate) {
        VehicleEntity deletingVehicle = readVehicle(licensePlate);
        OwnerEntity owner = deletingVehicle.getOwner();

        vehicleService.delete(deletingVehicle);

        if (owner.getVehicles().size() == 0)
            deleteOwner(owner.getPhoneNumber());
    }

    @Transactional
    public void deletePiece(int id) {
        PieceEntity deletingPiece = readPiece(id);

        pieceService.delete(deletingPiece);
    }

    @Transactional
    // Returns the owner and the pieces associated to the vehicle in input
    public Pair<OwnerEntity, List<PieceEntity>> searchOwnerAndPieces(String licensePlate) {
        return vehicleService.searchOwnerAndPieces(licensePlate);
    }

    // ---- RELATIONSHIP OPERATIONS ----

    @Transactional
    public void associatePieceToVehicle(String licensePlate, int pieceID) {
        vehicleService.associatePieceToVehicle(licensePlate, pieceID, pieceService);
    }

    @Transactional
    public void associatePieceToPiece(int pieceID1, int pieceID2) {
        pieceService.associatePieceToPiece(pieceID1, pieceID2);
    }

    // ---- HELPER OPERATIONS ----

    private OwnerEntity createOwner(String phoneNumber, String name, String surname) {
        PhoneNumberValidator.validatePhoneNumber(phoneNumber);
        Objects.requireNonNull(name, "Name is required");
        Objects.requireNonNull(surname, "Surname is required");

        return OwnerFactory.createOwner(phoneNumber, name, surname);
    }

    private void deleteOwner(String phoneNumber) {
        ownerService.delete(phoneNumber);
    }

    private void validateOrderInput(String licensePlate, String model, String brand,
            int engineCapacity, int regYear, int kilometers, float price, Enums.VehiclePowerSupply powerSupply) {
        Objects.requireNonNull(licensePlate, "License plate is required");
        Objects.requireNonNull(model, "Model is required");
        Objects.requireNonNull(brand, "Brand is required");
        if (engineCapacity <= 0)
            throw new IllegalArgumentException("Engine capacity must be > 0");
        if (regYear <= 1950 || regYear > java.time.Year.now().getValue())
            throw new IllegalArgumentException("Registration Year must between 1950 and current year");
        if (kilometers <= 0)
            throw new IllegalArgumentException("Kilometers must be > 0");
        if (price <= 0)
            throw new IllegalArgumentException("Price must be > 0");
        Objects.requireNonNull(powerSupply, "PowerSupply is required");

        VehicleEntity vehicle = readVehicle(licensePlate);
        if (vehicle != null)
            throw new EntityExistsException();
    }

    public VehicleService getVehicleService() {
        return vehicleService;
    }

    public OwnerService getOwnerService() {
        return ownerService;
    }

    public PieceService getPieceService() {
        return pieceService;
    }
}

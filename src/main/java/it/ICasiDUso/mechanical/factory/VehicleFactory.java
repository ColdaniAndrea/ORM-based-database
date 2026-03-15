package it.ICasiDUso.mechanical.factory;

import it.ICasiDUso.mechanical.entity.CarEntity;
import it.ICasiDUso.mechanical.entity.MotorcycleEntity;
import it.ICasiDUso.mechanical.utils.Enums;

public class VehicleFactory {
    public static CarEntity createCar(String licensePlate, String model,
            String brand, int engineCapacity, int regYear, int kilometers, float price, Enums.VehiclePowerSupply powerSupply,
            byte doorsNumber, byte seatsNumber, Enums.CarType carType) {

        return new CarEntity(licensePlate, model, brand, engineCapacity, regYear, kilometers, price, powerSupply,
                doorsNumber, seatsNumber, carType);
    }

    public static MotorcycleEntity createMotorcycle(String licensePlate, String model,
            String brand, int engineCapacity, int regYear, int kilometers, float price, Enums.VehiclePowerSupply powerSupply,
            boolean hasTrunk, boolean hasRearSeat, Enums.MotorcycleNeededLicence neededLicence, Enums.MotorcycleType type) {

        return new MotorcycleEntity(licensePlate, model, brand, engineCapacity, regYear, kilometers, price, powerSupply,
                hasTrunk, hasRearSeat, neededLicence, type);
    }
}

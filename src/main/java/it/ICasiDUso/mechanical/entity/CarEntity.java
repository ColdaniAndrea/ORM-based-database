package it.ICasiDUso.mechanical.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import it.ICasiDUso.mechanical.utils.Enums;

@Entity
@Table(name = "car")
public class CarEntity extends VehicleEntity {

    private byte doorsNumber, seatsNumber;
    private Enums.CarType carType;

    public CarEntity() {
    }

    public CarEntity(String licensePlate, String model, String brand, int engineCapacity, int regYear,
            int kilometers, float price, Enums.VehiclePowerSupply powerSupply, byte doorsNumber,
            byte seatsNumber, Enums.CarType carType) {
        super(licensePlate, model, brand, engineCapacity, regYear,
                kilometers, price, powerSupply);

        this.doorsNumber = doorsNumber;
        this.seatsNumber = seatsNumber;
        this.carType = carType;
    }

    public byte getDoorsNumber() {
        return doorsNumber;
    }

    public void setDoorsNumber(byte doorsNumber) {
        this.doorsNumber = doorsNumber;
    }

    public byte getSeatsNumber() {
        return seatsNumber;
    }

    public void setSeatsNumber(byte seatsNumber) {
        this.seatsNumber = seatsNumber;
    }

    public Enums.CarType getCarType() {
        return carType;
    }

    public void setCarType(Enums.CarType carType) {
        this.carType = carType;
    }

    @Override
    public String toString() {
        return  super.toString() +
                ", doorsNumber=" + doorsNumber +
                ", seatsNumber=" + seatsNumber +
                ", carType=" + carType +
                '}';
    }

}

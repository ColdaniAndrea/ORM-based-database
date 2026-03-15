package it.ICasiDUso.mechanical.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import it.ICasiDUso.mechanical.utils.Enums;
import it.ICasiDUso.mechanical.utils.Enums.MotorcycleType;

@Entity
@Table(name = "motorcycles")
public class MotorcycleEntity extends VehicleEntity {

    private boolean hasTrunk, hasRearSeat;
    private Enums.MotorcycleNeededLicence neededLicence;
    private Enums.MotorcycleType type;

    public MotorcycleEntity() {
    }

    public MotorcycleEntity(String licensePlate, String model, String brand, int engineCapacity, int regYear,
            int kilometers, float price, Enums.VehiclePowerSupply powerSupply, boolean hasTrunk,
            boolean hasRearSeat, Enums.MotorcycleNeededLicence neededLicence, Enums.MotorcycleType type) {
        super(licensePlate, model, brand, engineCapacity, regYear,
                kilometers, price, powerSupply);

        this.hasTrunk = hasTrunk;
        this.hasRearSeat = hasRearSeat;
        this.neededLicence = neededLicence;
        this.type = type;
    }

    public boolean getHasTrunk() {
        return hasTrunk;
    }

    public void setHasTrunk(boolean hasTrunk) {
        this.hasTrunk = hasTrunk;
    }

    public boolean getHasRearSeat() {
        return hasRearSeat;
    }

    public void setHasRearSeat(boolean hasRearSeat) {
        this.hasRearSeat = hasRearSeat;
    }

    public Enums.MotorcycleNeededLicence getNeededLicence() {
        return neededLicence;
    }

    public void setNeededLicence(Enums.MotorcycleNeededLicence neededLicence) {
        this.neededLicence = neededLicence;
    }

    public MotorcycleType getMotorcycleType() {
        return type;
    }

    public void setMotorcycleType(Enums.MotorcycleType type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return  super.toString() +
                ", hasTrunk=" + hasTrunk +
                ", hasRearSeat=" + hasRearSeat +
                ", neededLicence=" + neededLicence +
                ", type=" + type +
                '}';
    }

}

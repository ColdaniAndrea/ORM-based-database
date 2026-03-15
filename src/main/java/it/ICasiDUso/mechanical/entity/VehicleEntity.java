package it.ICasiDUso.mechanical.entity;

import it.ICasiDUso.mechanical.utils.Enums;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "vehicle")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class VehicleEntity {

    @Id
    private String licensePlate;

    @ManyToOne
    @JoinColumn(name = "owner_id", nullable = false)
    private OwnerEntity owner;

    // Many-to-Many relation with piece
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "vehicle_piece", joinColumns = @JoinColumn(name = "vehicle_license_plate", nullable = false), inverseJoinColumns = @JoinColumn(name = "piece_id"))
    private List<PieceEntity> pieces = new ArrayList<>();

    // Only the owner manages the tables
    public void addPiece(PieceEntity piece) {
        if (!pieces.contains(piece)) {
            pieces.add(piece);
            piece.getVehicles().add(this);
        }
    }

    public void removePiece(PieceEntity piece) {
        pieces.remove(piece);
        piece.getVehicles().remove(this);
    }

    private String model, brand;
    private int engineCapacity, regYear, kilometers;
    private float price;

    @Enumerated(EnumType.STRING)
    private Enums.VehiclePowerSupply powerSupply;

    public VehicleEntity() {
    }

    public VehicleEntity(String licensePlate, String model, String brand, int engineCapacity, int regYear,
            int kilometers, float price, Enums.VehiclePowerSupply powerSupply) {
        this.licensePlate = licensePlate;
        this.model = model;
        this.brand = brand;
        this.engineCapacity = engineCapacity;
        this.regYear = regYear;
        this.kilometers = kilometers;
        this.price = price;
        this.powerSupply = powerSupply;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getEngineCapacity() {
        return engineCapacity;
    }

    public void setEngineCapacity(int engineCapacity) {
        this.engineCapacity = engineCapacity;
    }

    public int getRegYear() {
        return regYear;
    }

    public void setRegYear(int regYear) {
        this.regYear = regYear;
    }

    public int getKilometers() {
        return kilometers;
    }

    public void setKilometers(int kilometers) {
        this.kilometers = kilometers;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public Enums.VehiclePowerSupply getPowerSupply() {
        return powerSupply;
    }

    public void setPowerSupply(Enums.VehiclePowerSupply powerSupply) {
        this.powerSupply = powerSupply;
    }

    public OwnerEntity getOwner() {
        return owner;
    }

    public void setOwner(OwnerEntity owner) {
        this.owner = owner;
    }

    public List<PieceEntity> getPieces() {
        return pieces;
    }

    public void setPieces(List<PieceEntity> pieces) {
        this.pieces = pieces;
    }

    @Override
    public String toString() {
        return "{" +
                "licensePlate='" + getLicensePlate() + '\'' +
                ", model='" + getModel() + '\'' +
                ", brand='" + getBrand() + '\'' +
                ", engineCapacity=" + getEngineCapacity() +
                ", regYear=" + getRegYear() +
                ", kilometers=" + getKilometers() +
                ", price=" + getPrice() +
                ", powerSupply=" + getPowerSupply();
    }

}

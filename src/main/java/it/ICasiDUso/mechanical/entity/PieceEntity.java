package it.ICasiDUso.mechanical.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Version;

@Entity
public class PieceEntity {

    @Id
    private int id;

    // Many-to-Many relation with Vehicle
    @ManyToMany(mappedBy = "pieces")
    private List<VehicleEntity> vehicles = new ArrayList<>();

    public void setVehicles(List<VehicleEntity> vehicles) {
        this.vehicles = vehicles;
    }

    public List<VehicleEntity> getVehicles() {
        return vehicles;
    }

    // Self-relation
    @ManyToMany
    @JoinTable(name = "piece_pair", joinColumns = @JoinColumn(name = "piece_id"), inverseJoinColumns = @JoinColumn(name = "paired_piece_id"))
    private List<PieceEntity> pairedPieces = new ArrayList<>();

    public void addPairedPiece(PieceEntity other) {
        pairedPieces.add(other);
        other.getPairedPieces().add(this);
    }

    public void removePairedPiece(PieceEntity other) {
        pairedPieces.remove(other);
        other.getPairedPieces().remove(this);
    }

    private String name;
    private float price;
    private int inStock;

    // Needed to manage concurrency
    @Version
    private Long version;

    public PieceEntity(int id, String name, float price, int inStock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.inStock = inStock;
    }

    public PieceEntity() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public int getInStock() {
        return inStock;
    }

    public void setInStock(int inStock) {
        this.inStock = inStock;
    }

    public void setPairedPieces(List<PieceEntity> pairedPieces) {
        this.pairedPieces = pairedPieces;
    }

    public List<PieceEntity> getPairedPieces() {
        return pairedPieces;
    }

    @Override
    public String toString() {
        return "{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", inStock=" + inStock +
                '}';
    }

}

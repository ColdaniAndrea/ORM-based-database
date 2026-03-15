package it.ICasiDUso.mechanical.service;

import it.ICasiDUso.mechanical.entity.OwnerEntity;
import it.ICasiDUso.mechanical.entity.PieceEntity;
import it.ICasiDUso.mechanical.entity.VehicleEntity;
import it.ICasiDUso.mechanical.repository.VehicleRepository;
import jakarta.persistence.EntityExistsException;
import jakarta.transaction.Transactional;

import org.springframework.data.util.Pair;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
@Transactional
public class VehicleService {

    private final VehicleRepository repository;

    public VehicleService(VehicleRepository repository) {
        this.repository = repository;
    }

    public List<VehicleEntity> findAll() {
        return repository.findAll();
    }

    public VehicleEntity save(VehicleEntity vehicle) {
        return repository.save(vehicle);
    }

    public void delete(VehicleEntity vehicle) {

        // remove MANY-TO-MANY relation 
        // with a new list to avoid concurrent modification
        for (PieceEntity piece : new ArrayList<>(vehicle.getPieces())) {
            vehicle.removePiece(piece);
        }

        // remove owner relation
        if (vehicle.getOwner() != null) {
            vehicle.getOwner().removeVehicle(vehicle);
        }

        repository.delete(vehicle);
    }

    public VehicleEntity findById(String licensePlate) {
        return repository.findById(licensePlate).orElse(null);
    }

    public boolean existsById(String licensePlate) {
        return repository.existsById(licensePlate);
    }

    public void update(VehicleEntity vehicle) {
        if (findById(vehicle.getLicensePlate()) != null) {
            repository.save(vehicle);
        }
    }

    public void associatePieceToVehicle(String licensePlate, int pieceID, PieceService pieceService) {
        VehicleEntity vehicle = findById(licensePlate);
        if (vehicle == null)
            throw new EntityExistsException("No vehicle found");

        PieceEntity piece = pieceService.findById(pieceID);
        if (piece == null) {
            throw new EntityExistsException("Piece not found");
        }
        vehicle.addPiece(piece);
    }

    public Pair<OwnerEntity, List<PieceEntity>> searchOwnerAndPieces(String licensePlate) {
        VehicleEntity vehicle = findById(licensePlate);
        if (vehicle == null)
            throw new EntityExistsException("No vehicle found");
        
        return Pair.of(vehicle.getOwner(), vehicle.getPieces());
    }

}
package it.ICasiDUso.mechanical.service;

import it.ICasiDUso.mechanical.entity.PieceEntity;
import it.ICasiDUso.mechanical.entity.VehicleEntity;
import it.ICasiDUso.mechanical.repository.PieceRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;

@Service
@Transactional
public class PieceService {

    private final PieceRepository repository;

    public PieceService(PieceRepository repository) {
        this.repository = repository;
    }

    public List<PieceEntity> findAll() {
        return repository.findAll();
    }

    public PieceEntity save(PieceEntity piece) {
        return repository.save(piece);
    }

    public PieceEntity findById(int id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(PieceEntity piece) {

        // Remove Vehicles (on a new list to avoid concurrent modification)
        for (VehicleEntity vehicle : new ArrayList<>(piece.getVehicles())) {
            vehicle.removePiece(piece);
        }

        // Paired pieces
        for (PieceEntity paired : new ArrayList<>(piece.getPairedPieces())) {
            piece.removePairedPiece(paired);
        }

        repository.delete(piece);
    }

    public void updateOwner(int id, String name, float price, int inStock) {
        PieceEntity piece = findById(id);
        if (piece == null)
            throw new InputMismatchException("Piece not found");

        piece.setName(name);
        piece.setPrice(price);
        piece.setInStock(inStock);
    }

    public void associatePieceToPiece(int pieceID1, int pieceID2) {
        PieceEntity piece1 = findById(pieceID1);
        PieceEntity piece2 = findById(pieceID2);
        if (piece1 == null)
            throw new InputMismatchException("Piece1 not found");
        if (piece2 == null)
            throw new InputMismatchException("Piece2 not found");

        piece1.addPairedPiece(piece2);
    }
}

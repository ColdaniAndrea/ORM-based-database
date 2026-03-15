package it.ICasiDUso.mechanical.factory;

import it.ICasiDUso.mechanical.entity.PieceEntity;

public class PieceFactory {
    public static PieceEntity createPiece(int id, String name, float price, int inStock) {
        return new PieceEntity(id, name, price, inStock);
    }
}

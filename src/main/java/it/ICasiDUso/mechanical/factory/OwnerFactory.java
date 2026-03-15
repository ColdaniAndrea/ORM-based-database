package it.ICasiDUso.mechanical.factory;

import it.ICasiDUso.mechanical.entity.OwnerEntity;

public class OwnerFactory {
    public static OwnerEntity createOwner(String phoneNumber, String name, String surname) {
        return new OwnerEntity(phoneNumber, name, surname);
    }
}

package it.ICasiDUso.mechanical.service;

import it.ICasiDUso.mechanical.entity.OwnerEntity;
import it.ICasiDUso.mechanical.repository.OwnerRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.InputMismatchException;
import java.util.List;

@Service
@Transactional
public class OwnerService {

    private final OwnerRepository repository;

    public OwnerService(OwnerRepository repository) {
        this.repository = repository;
    }

    public List<OwnerEntity> findAll() {
        return repository.findAll();
    }

    public OwnerEntity save(OwnerEntity owner) {
        return repository.save(owner);
    }

    public OwnerEntity findById(String phoneNumber) {
        return repository.findById(phoneNumber).orElse(null);
    }

    public void delete(String phoneNumber){
        repository.deleteById(phoneNumber);
    }

    public void updateOwner(String phoneNumber, String name, String surname) {
        OwnerEntity owner = findById(phoneNumber);
        if (owner == null)
            throw new InputMismatchException("Vehicle not found");

        owner.setName(name);
        owner.setSurname(surname);
    }
}

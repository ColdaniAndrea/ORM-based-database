package it.ICasiDUso.mechanical.service;

import it.ICasiDUso.mechanical.entity.MotorcycleEntity;
import it.ICasiDUso.mechanical.entity.VehicleEntity;
import it.ICasiDUso.mechanical.repository.MotorcycleRepository;
import it.ICasiDUso.mechanical.utils.Enums;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.InputMismatchException;
import java.util.List;

@Service
@Transactional
public class MotorcycleService {

    private final MotorcycleRepository repository;

    public MotorcycleService(MotorcycleRepository repository) {
        this.repository = repository;
    }

    public List<MotorcycleEntity> findAll() {
        return repository.findAll();
    }

    public MotorcycleEntity findById(String licensePlate) {
        return repository.findById(licensePlate).orElse(null);
    }

    public MotorcycleEntity save(MotorcycleEntity motorcycle) {
        return repository.save(motorcycle);
    }

    public void updateMotorcycle(String licensePlate, String model, String brand,
            int engineCapacity, int regYear, int kilometers, float price, Enums.VehiclePowerSupply powerSupply,
            Boolean hasTrunk, Boolean hasRearSeat, Enums.MotorcycleNeededLicence neededLicence, Enums.MotorcycleType motorcycleType) {

        VehicleEntity vehicle = findById(licensePlate);
        if (vehicle == null)
            throw new InputMismatchException("Vehicle not found");

        MotorcycleEntity motorcycle = (MotorcycleEntity) vehicle;

        motorcycle.setModel(model);
        motorcycle.setBrand(brand);
        motorcycle.setEngineCapacity(engineCapacity);
        motorcycle.setRegYear(regYear);
        motorcycle.setKilometers(kilometers);
        motorcycle.setPrice(price);
        motorcycle.setPowerSupply(powerSupply);
        motorcycle.setHasTrunk(hasTrunk);
        motorcycle.setHasRearSeat(hasRearSeat);
        motorcycle.setNeededLicence(neededLicence);
        motorcycle.setMotorcycleType(motorcycleType);
    }
}

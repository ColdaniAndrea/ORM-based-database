package it.ICasiDUso.mechanical.service;

import it.ICasiDUso.mechanical.entity.CarEntity;
import it.ICasiDUso.mechanical.entity.VehicleEntity;
import it.ICasiDUso.mechanical.repository.CarRepository;
import it.ICasiDUso.mechanical.utils.Enums;
import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

import java.util.InputMismatchException;
import java.util.List;

@Service
@Transactional
public class CarService {

    private final CarRepository repository;

    public CarService(CarRepository repository) {
        this.repository = repository;
    }

    public List<CarEntity> findAll() {
        return repository.findAll();
    }

    public CarEntity findById(String licensePlate) {
        return repository.findById(licensePlate).orElse(null);
    }

    public CarEntity save(CarEntity car) {
        return repository.save(car);
    }

    public void updateCar(String licensePlate, String model, String brand,
            int engineCapacity, int regYear, int kilometers, float price, Enums.VehiclePowerSupply powerSupply,
            byte doorsNumber, byte seatsNumber, Enums.CarType carType) {

        VehicleEntity vehicle = findById(licensePlate);
        if (vehicle == null)
            throw new InputMismatchException("Vehicle not found");

        CarEntity car = (CarEntity) vehicle;

        car.setModel(model);
        car.setBrand(brand);
        car.setEngineCapacity(engineCapacity);
        car.setRegYear(regYear);
        car.setKilometers(kilometers);
        car.setPrice(price);
        car.setPowerSupply(powerSupply);
        car.setDoorsNumber(doorsNumber);
        car.setSeatsNumber(seatsNumber);
        car.setCarType(carType);
    }

}

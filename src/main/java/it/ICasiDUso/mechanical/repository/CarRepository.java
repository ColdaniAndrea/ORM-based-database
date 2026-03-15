package it.ICasiDUso.mechanical.repository;

import it.ICasiDUso.mechanical.entity.CarEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarRepository extends JpaRepository<CarEntity, String> {
}

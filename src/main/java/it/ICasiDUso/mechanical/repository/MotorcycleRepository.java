package it.ICasiDUso.mechanical.repository;

import it.ICasiDUso.mechanical.entity.MotorcycleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MotorcycleRepository extends JpaRepository<MotorcycleEntity, String> {
}

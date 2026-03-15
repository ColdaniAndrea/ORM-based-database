package it.ICasiDUso.mechanical.repository;

import it.ICasiDUso.mechanical.entity.VehicleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<VehicleEntity, String> {
}

package it.ICasiDUso.mechanical.repository;

import it.ICasiDUso.mechanical.entity.OwnerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OwnerRepository extends JpaRepository<OwnerEntity, String> {
}

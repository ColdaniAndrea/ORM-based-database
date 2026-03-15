package it.ICasiDUso.mechanical.repository;

import it.ICasiDUso.mechanical.entity.PieceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PieceRepository extends JpaRepository<PieceEntity, Integer> {
}

package com.ejemplo_semestral.principal.repository;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ejemplo_semestral.principal.models.entity.InventarioEntity;
@Repository
public interface InventarioRepository extends JpaRepository<InventarioEntity, Long> { // PK Long
    Optional<InventarioEntity> findByProductoid(Long productoid);
    boolean existsByProductoid(Long productoid);
    void deleteByProductoid(Long productoid);
}

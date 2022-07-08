package br.com.takeFast.repository;

import br.com.takeFast.model.BabyBeef;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface BabyBeefRepository extends JpaRepository<BabyBeef, Long> {

    // UsandoNativeQuery
    @Query(value = "select id from petisco_baby_beef p where p.name = :name", nativeQuery = true)
    Long findByIdWhereName(String name);

    // UsandoNativeQuery
    @Transactional
    @Modifying
    @Query(value = "update petisco_baby_beef set disponibility = :disponibility, update_disponibility = :update_disponibility where id = :id", nativeQuery = true)
    void updateDisponibilityById(Boolean disponibility, Long id, LocalDateTime update_disponibility);

    @Transactional
    @Modifying
    @Query(value = "update petisco_baby_beef set value = :value where id = :id", nativeQuery = true)
    void updateValueById(BigDecimal value, Long id);
}
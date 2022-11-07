package br.com.takeFast.repository;

import br.com.takeFast.model.BabyBeef;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface BabyBeefRepository extends JpaRepository<BabyBeef, Long> {

    // UsandoNativeQuery
    @Query(value = "select id from baby_beef p where p.name like %:name%", nativeQuery = true)
    Long findByIdWhereName(String name);

    @Query(value = "select * from baby_beef order by specialty" , nativeQuery = true)
    List<BabyBeef> retrieveOrderBySpecialty(Pageable pageable);

    @Transactional
    @Modifying
    @Query(value = "update baby_beef set disponibility = :disponibility, update_disponibility = :update_disponibility where id = :id", nativeQuery = true)
    void updateDisponibilityById(String disponibility, Long id, LocalDateTime update_disponibility);

    @Transactional
    @Modifying
    @Query(value = "update baby_beef set value = :value where id = :id", nativeQuery = true)
    void updateValueById(BigDecimal value, Long id);

    @Transactional
    @Modifying
    @Query(value = "delete from baby_beef where id = :id", nativeQuery = true)
    void deleteById(Long id);
}
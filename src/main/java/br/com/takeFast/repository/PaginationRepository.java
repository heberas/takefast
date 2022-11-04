package br.com.takeFast.repository;

import br.com.takeFast.model.BabyBeef;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.List;

public interface PaginationRepository extends PagingAndSortingRepository<BabyBeef, Long> {
    @Query(value = "select * from baby_beef order by specialty", nativeQuery = true)
    List<BabyBeef> findAllBySpecialty(Pageable pageable);
}
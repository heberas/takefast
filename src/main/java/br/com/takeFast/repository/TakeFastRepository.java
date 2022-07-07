package br.com.takeFast.repository;

import br.com.takeFast.model.TakeFast;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TakeFastRepository extends JpaRepository<TakeFast, Long> {

}
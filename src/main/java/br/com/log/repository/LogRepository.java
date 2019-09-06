package br.com.log.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.log.model.Log;

public interface LogRepository extends JpaRepository<Log, Long> {

	
//	@Query(value = "select l from Log l where data between :dataInicio and :data1 and ip = :ip")
	
	@Query(value = "select l from Log l where data between :data and :data1 and ip = :ip")
	List<Log> findByDataBetweenAndIpOrderByDataDesc(Date data, Date data1, String ip);
	
//	List<Log> findByDataBetweenAndIp2(Date dataInicio, Date data1, String ip);
//	List<Log> findByDataBetweenAndIp2(Date data, Date data1, String ip);

}
package br.com.log.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.log.model.Log;

public interface LogRepository extends JpaRepository<Log, Long> {

	//UsandoJPQL
	//@Query("select l from Log l where data between :dataConvertDeLocDtTmIn and :dataConvertDeLocDtTmFm and ip = :ip"
	//	+ " order by data desc")
	List<Log> findByDataBetweenAndIpOrderByDataCriacaoDesc(Date dataConvertDeLocDtTmIn, Date dataConvertDeLocDtTmFm, String ip);
	
	//UsandoJPQL
	//@Query("select l from Log l where l.ip = :ip")
	//UsandoNativeQuery
	//@Query(value = "select * from log where ip = :ip", nativeQuery = true)
	Log findFirstByIp(String ip);

	//UsandoNativeQuery
	@Query(value = "select * from log l where l.data between :dataConvertDeLocDtTmIn and "
			+ ":dataConvertDeLocDtTmFm and l.ip = :ip order by data desc", nativeQuery = true)
	List<Log> findByDataBetweenAndIpForNativeQuery(Date dataConvertDeLocDtTmIn, Date dataConvertDeLocDtTmFm, String ip);
	
	//UsandoKeyWords(Palavra-chave)
    List<Log> findByDataBetweenAndIpOrderByDataAsc(Date dataConvertDeLocDtTmIn, Date dataConvertDeLocDtTmFm, String ip);
    
	Log findFirstByIpAndAmbiente(String ip, String ambiente);
	
}
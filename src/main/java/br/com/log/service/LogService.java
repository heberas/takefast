package br.com.log.service;

import java.io.IOException;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import javax.management.relation.RoleInfoNotFoundException;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;

import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.github.dozermapper.core.DozerBeanMapperBuilder;

import br.com.log.model.Log;
import br.com.log.repository.LogRepository;

@Service
public class LogService {

	@Autowired
	private LogRepository logRepository;

	@Autowired
	private EntityManager em;

	public void importFile(MultipartFile uploadfile) throws IOException {	

		System.out.println(uploadfile);

		List<String> lines = IOUtils.readLines(uploadfile.getInputStream(), "UTF-8");

		for (String lin : lines) {

			String[] columns = lin.split("\\|");
			System.out.println(Arrays.toString(columns));

			System.out.println(lin);
			Log log = new Log();

//			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSz");
			
			LocalDate localDate = LocalDate.parse(columns[0], formatter);

			log.setData(Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant()));
			log.setIp(columns[1]);
			log.setRequest(columns[2]);
			log.setStatus(columns[3]);
			log.setUseragent(columns[4]);

			logRepository.save(log);
		}
	}

	public Log createLog(Log log) throws RoleInfoNotFoundException {

		return logRepository.save(DozerBeanMapperBuilder.buildDefault().map(log, Log.class));

		/*
		 * Log log2 = new Log();
		 * 
		 * log2.setData(log.getData()); log2.setIp(log.getIp());
		 * log2.setRequest(log.getRequest()); log2.setStatus(log.getStatus());
		 * log2.setUseragent(log.getUseragent());
		 * 
		 * return logRepository.save(log);
		 */
	}

	public List<Log> retrieveLog() {
		return logRepository.findAll();
	}

	public void updateLogById(long id, Log log) throws RoleInfoNotFoundException {

		Optional<Log> updatelog = logRepository.findById(id);
		System.out.println(updatelog);

		if (updatelog.isPresent()) {

			log.setData(log.getData());
			log.setIp(log.getIp());
			log.setRequest(log.getRequest());
			log.setStatus(log.getStatus());
			log.setUseragent(log.getUseragent());

			logRepository.save(log);

		} else {
			throw new RoleInfoNotFoundException("No exist for given id");
		}
	}

	public void deleteLogById(Long id) throws RoleInfoNotFoundException {

		Optional<Log> deletelog = logRepository.findById(id);

		System.out.println(deletelog);

		if (deletelog.isPresent()) {
			logRepository.deleteById(id);
		} else {
			throw new RoleInfoNotFoundException("No employee record exist for given id");
		}
	}

	public List<Log> search(String dataIn, String dataFim, String ip) throws ParseException {

		// SQL DE REFERÊNCIA: select * from log where data between '2018-01-01 02:00:00' and '2019-01-01 02:00:00' and '192.168.234.82';
		TypedQuery<Log> query = em.createQuery("select l from Log l where data between :data and :data1 and ip = :ip",Log.class);
	
		DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		
		System.out.println("Formatador: " + format);
		
		LocalDateTime dataLocDtTmIn = LocalDateTime.parse(dataIn, format);
		LocalDateTime dataLocDtTmFm = LocalDateTime.parse(dataFim, format);	
		
		System.out.println("LocalDate: " + dataLocDtTmIn);
		
		Date dataConvertDeLocDtTmIn = Date.from(dataLocDtTmIn.atZone(ZoneId.systemDefault()).toInstant());
		Date dataConvertDeLocDtTmFm = Date.from(dataLocDtTmFm.atZone(ZoneId.systemDefault()).toInstant());
			
		System.out.println("Date: " + dataConvertDeLocDtTmIn);
		
		query.setParameter("data", dataConvertDeLocDtTmIn);
		query.setParameter("data1", dataConvertDeLocDtTmFm);
		query.setParameter("ip", ip);
		
		System.out.println("Query: " + dataLocDtTmIn);
		
		return query.getResultList();
	}
}

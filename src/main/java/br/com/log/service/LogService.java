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

import org.apache.commons.io.IOUtils;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.github.dozermapper.core.DozerBeanMapperBuilder;
import com.google.gson.Gson;

import br.com.log.model.Log;
import br.com.log.repository.LogRepository;
import ch.qos.logback.classic.Logger;

@Service
public class LogService {

	private static Logger logger = (Logger) LoggerFactory.getLogger(LogService.class);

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

			// DateTimeFormatter formatter =
			// DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSz");
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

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

			logger.info("log" + log.getRequest());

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

		DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

		LocalDateTime dataLocDtTmIn = LocalDateTime.parse(dataIn, format);
		LocalDateTime dataLocDtTmFm = LocalDateTime.parse(dataFim, format);

		Date dataConvertDeLocDtTmIn = Date.from(dataLocDtTmIn.atZone(ZoneId.systemDefault()).toInstant());
		Date dataConvertDeLocDtTmFm = Date.from(dataLocDtTmFm.atZone(ZoneId.systemDefault()).toInstant());

		// SQL DE REFERÊNCIA: select * from log l where l.data between '01-01-2019' and
		// '01-01-2021' and l.ip = '10.10.10.1';

		// Primeira forma de fazer:

		// TypedQuery<Log> query = em.
		// createQuery("select l from Log l where data between :data and :data1 and ip =
		// :ip", Log.class);

		// query.setParameter("data", dataConvertDeLocDtTmIn);
		// query.setParameter("data1", dataConvertDeLocDtTmFm);
		// query.setParameter("ip", ip);

		// return query.getResultList();
		return logRepository.findByDataBetweenAndIpOrderByDataCriacaoDesc(dataConvertDeLocDtTmIn, dataConvertDeLocDtTmFm, ip);
		// return
		// logRepository.findByDataBetweenAndIpForNativeQuery(dataConvertDeLocDtTmIn,
		// dataConvertDeLocDtTmFm, ip);
		// return
		// logRepository.findByDataBetweenAndIpOrderByDataDesc(dataConvertDeLocDtTmIn,
		// dataConvertDeLocDtTmFm, ip);
	}

	public Log searchIP(String ip) throws ParseException {
		logger.info("m=searchIP ip= " + ip);

		Log findByIp = logRepository.findFirstByIp(ip);
		Date dataByIpSearch = findByIp.getData();

		System.out.println("Data do IP pesquisado: " + dataByIpSearch);

		return logRepository.findFirstByIp(ip);
	}

	public String detail(String ip, String ambiente) throws ParseException {
		String ipMocado = "172.30.10.61";
		String ambienteMocado = "hml";
		
		Gson gson = new Gson();
		Log log = logRepository.findFirstByIpAndAmbiente(ipMocado, ambienteMocado);
		
		log.getUseragent();
		log.setRequest("testeMocado");
		
		//System.out.println(retornar);
		String ret = "ret";
		
		//String json = gson.toJson(retornar);
		//return gson.toJson(json);
		return gson.toJson(log.getUseragent());
	}
}

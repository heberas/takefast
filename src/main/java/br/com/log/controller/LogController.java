package br.com.log.controller;

import java.io.IOException;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.management.relation.RoleInfoNotFoundException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.google.gson.Gson;

import br.com.log.model.Log;
import br.com.log.model.ResponseFront;
import br.com.log.service.LogService;

@RestController
@RequestMapping("/api/log")
public class LogController {

	@Autowired
	private LogService logService;

	com.google.gson.Gson Gson;

	private final Logger logger = LoggerFactory.getLogger(LogController.class);

	@PostMapping("/upload/multi")
	public ResponseEntity<?> uploadFileMulti(@RequestParam("file") MultipartFile uploadfile) throws IOException {

		logger.debug("File upload!");
		try {
			logService.importFile(uploadfile);
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("exception do file upload");
		}
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@PostMapping("/create")
	public ResponseEntity<Log> createLog(@RequestBody Log log) throws RoleInfoNotFoundException {

		Calendar cal = Calendar.getInstance();
		Date todayDate = new Date();
		cal.setTime(todayDate);
		log.setDataCriacao(todayDate);

		return new ResponseEntity<Log>(logService.createLog(log), HttpStatus.OK);
	}

	@GetMapping("/retrieve")
	public ResponseEntity<List<Log>> listando() {

		return new ResponseEntity<List<Log>>(logService.retrieveLog(), new HttpHeaders(), HttpStatus.OK);

	}

	@PutMapping("/update/{id}")
	public ResponseEntity<HttpStatus> updateLog(@PathVariable("id") long id, @RequestBody Log log)
			throws RoleInfoNotFoundException {

		Calendar cal = Calendar.getInstance();
		Date todayDate = new Date();
		cal.setTime(todayDate);
		log.setDataCriacao(todayDate);

		logService.updateLogById(id, log);

		return new ResponseEntity<HttpStatus>(HttpStatus.OK);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<HttpStatus> deleteLogById(@PathVariable("id") long id) throws RoleInfoNotFoundException {

		logService.deleteLogById(id);

		return new ResponseEntity<HttpStatus>(HttpStatus.OK);
	}

	@GetMapping("/search")
	public ResponseEntity<List<Log>> searching(@RequestParam(required = true) String datai,
			@RequestParam(required = true) String dataf, @RequestParam(required = true) String ip)
			throws ParseException {

		return new ResponseEntity<List<Log>>(logService.search(datai, dataf, ip), new HttpHeaders(), HttpStatus.OK);
	}

	@GetMapping("/searchIP")
	public ResponseEntity<Log> searchingIP(@RequestParam(required = true) String ip) throws ParseException {

		return new ResponseEntity<Log>(logService.searchIP(ip), new HttpHeaders(), HttpStatus.OK);
	}

	@GetMapping("/details")
	public ResponseEntity<String> details(@RequestParam(required = true) String ip,
			@RequestParam(required = true) String ambiente) throws ParseException {

		return new ResponseEntity<String>(logService.detail(ip, ambiente), new HttpHeaders(), HttpStatus.OK);
	}

	@PostMapping("/header")
	public ResponseFront getHeader(@RequestHeader("device") String headerValue, @RequestParam Long creditAccountId,
			@RequestParam String product) throws ParseException {

		String device = headerValue;
		String typeCard = "BLACK";
		String atributteOne = "x";
		String atributteFive = "y";
		String cancatenad = ConcatExpression(product, typeCard, device);
		System.out.println(cancatenad);
		
		ResponseFront instance = new ResponseFront();
		instance.setAtributteOne(atributteOne);
		instance.setAtributteFive(atributteFive);
		
		instance.setJson(logService.detail(atributteOne, atributteFive));
		
		//Gson gson = new Gson();
		//instance.setJson(gson.toJson(jsonMarketing));

		return instance;
	}

	private String ConcatExpression(String product, String typeCard, String device) {
		String initConcat = "PRODUCT_";
		String concatValues = "_";

		return initConcat + product + concatValues + typeCard + concatValues + device;

	}

}
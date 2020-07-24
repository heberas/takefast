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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import br.com.log.model.Log;
import br.com.log.service.LogService;

@RestController
@RequestMapping("/api/log")
public class LogController {

	@Autowired
	private LogService logService;

	private final Logger logger = LoggerFactory.getLogger(LogController.class);

	@PostMapping("/upload/multi")
	public ResponseEntity<?> uploadFileMulti(@RequestParam("file") MultipartFile uploadfile) throws IOException {

		logger.debug("File upload!");

		logService.importFile(uploadfile);

		return new ResponseEntity<>(HttpStatus.OK);
	}

	@PostMapping("/create")
	public ResponseEntity<Log> createLog(@RequestBody Log log) throws RoleInfoNotFoundException {

		Calendar cal = Calendar.getInstance();
		Date todayDate = new Date();
		cal.setTime(todayDate);
		log.setData_criacao(todayDate);
		System.out.println(todayDate);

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
		log.setData_criacao(todayDate);
		System.out.println(todayDate);

		logService.updateLogById(id, log);

		return new ResponseEntity<HttpStatus>(HttpStatus.OK);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<HttpStatus> deleteLogById(@PathVariable("id") long id) throws RoleInfoNotFoundException {

		logService.deleteLogById(id);

		return new ResponseEntity<HttpStatus>(HttpStatus.OK);
	}

	@GetMapping("/search")
	public ResponseEntity<List<Log>> searching(String datai, String dataf, String ip) throws ParseException {

		return new ResponseEntity<List<Log>>(logService.search(datai, dataf, ip), new HttpHeaders(), HttpStatus.OK);
	}

}
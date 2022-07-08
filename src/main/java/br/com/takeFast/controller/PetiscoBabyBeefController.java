package br.com.takeFast.controller;

import br.com.takeFast.model.BabyBeef;
import br.com.takeFast.service.BabyBeefService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.management.relation.RoleInfoNotFoundException;
import java.util.List;


@RestController
@ApiResponses(value = {@ApiResponse(code = 200, message = "Success"), @ApiResponse(code = 201, message = "Created"),
        @ApiResponse(code = 401, message = "Unauthorized"), @ApiResponse(code = 403, message = "Forbidden"),
        @ApiResponse(code = 404, message = "Not Found"), @ApiResponse(code = 500, message = "Internal Server Error")})
@RequestMapping("/takeFast")
@Api(value = "API TAKE FAST")
public class PetiscoBabyBeefController {

    @Autowired
    private BabyBeefService babyBeefService;

    com.google.gson.Gson Gson;

    private final Logger logger = LoggerFactory.getLogger(PetiscoBabyBeefController.class);

    @ApiOperation(value = "Creating petisco for TakeFast")
    @PostMapping("/create/petiscoBabyBeef")
    public ResponseEntity<BabyBeef> createPetiscoBabyBeef(@RequestBody BabyBeef babyBeef) throws RoleInfoNotFoundException {

        return new ResponseEntity<BabyBeef>(babyBeefService.createPetiscoBabyBeef(babyBeef), HttpStatus.CREATED);
    }

    @ApiOperation(value = "Getting petisco for Client")
    @GetMapping("/retrieve/petiscoBabyBeef")
    public ResponseEntity<List<BabyBeef>> retrievePetiscoBabyBeefClient() {

        return new ResponseEntity<List<BabyBeef>>(babyBeefService.retrievePetiscoBabyBeefClient(), new HttpHeaders(), HttpStatus.OK);
    }

    @ApiOperation(value = "Getting petisco for Partner")
    @GetMapping("/petiscoBabyBeef")
    public ResponseEntity<List<BabyBeef>> retrievePetiscoBabyBeefPartner() {

        return new ResponseEntity<List<BabyBeef>>(babyBeefService.retrievePetiscoBabyBeefPartner(), new HttpHeaders(), HttpStatus.OK);
    }

    @ApiOperation(value = "Updating disponibility of petisco for Partner")
    @PutMapping("/update/disponibility/petiscoBabyBeef")
    public ResponseEntity<HttpStatus> updateDisponibilityPetiscoBabyBeef(@RequestParam(required = true) String name, @RequestParam(required = true) Boolean disponibility) throws RoleInfoNotFoundException {

        return new ResponseEntity<HttpStatus>(babyBeefService.updateDisponibilityPetiscoBabyBeef(name, disponibility), new HttpHeaders(), HttpStatus.OK);
    }

    @ApiOperation(value = "Updating value of petisco for Partner")
    @PutMapping("/update/value/petiscoBabyBeef")
    public ResponseEntity<HttpStatus> updateValuePetiscoBabyBeef(@RequestParam(required = true) Double value, @RequestParam(required = true) String name) throws RoleInfoNotFoundException {

        return new ResponseEntity<HttpStatus>(babyBeefService.updateValuePetiscoBabyBeef(value, name), new HttpHeaders(), HttpStatus.OK);
    }
}
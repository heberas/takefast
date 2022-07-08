package br.com.takeFast.controller;

import br.com.takeFast.model.PetiscoPartner;
import br.com.takeFast.service.TakeFastService;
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
public class PetiscoPartnerController {

    @Autowired
    private TakeFastService takeFastService;

    com.google.gson.Gson Gson;

    private final Logger logger = LoggerFactory.getLogger(PetiscoPartnerController.class);

    @ApiOperation(value = "Creating petiscoPartner")
    @PostMapping("/create/petiscoPartner")
    public ResponseEntity<PetiscoPartner> createPetiscoPartner(@RequestBody PetiscoPartner petiscoPartner) throws RoleInfoNotFoundException {

        return new ResponseEntity<PetiscoPartner>(takeFastService.createPetiscoPartner(petiscoPartner), HttpStatus.OK);
    }

    @ApiOperation(value = "Getting petiscoPartner")
    @GetMapping("/retrieve/petiscoPartner")
    public ResponseEntity<List<PetiscoPartner>> retrievePetiscoPartner() {

        return new ResponseEntity<List<PetiscoPartner>>(takeFastService.retrievePetiscoPartner(), new HttpHeaders(), HttpStatus.OK);
    }
}
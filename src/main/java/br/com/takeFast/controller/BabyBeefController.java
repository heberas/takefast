package br.com.takeFast.controller;

import br.com.takeFast.model.BabyBeef;
import br.com.takeFast.model.Calculate;
import br.com.takeFast.service.BabyBeefService;
import br.com.takeFast.service.CalculateService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.management.relation.RoleInfoNotFoundException;
import javax.validation.Valid;
import java.math.BigDecimal;
import java.util.List;


@RestController
@ApiResponses(value = {@ApiResponse(code = 200, message = "Success"), @ApiResponse(code = 201, message = "Created"),
        @ApiResponse(code = 401, message = "Unauthorized"), @ApiResponse(code = 403, message = "Forbidden"),
        @ApiResponse(code = 404, message = "Not Found"), @ApiResponse(code = 500, message = "Internal Server Error")})
@RequestMapping("/takeFast")
@Api(value = "API TAKE FAST")
public class BabyBeefController {

    @Autowired
    private BabyBeefService babyBeefService;

    @Autowired
    private CalculateService calculateService;

    private final Logger logger = LoggerFactory.getLogger(BabyBeefController.class);

    @ApiOperation(value = "Creating for TakeFast")
    @PostMapping("/create/babyBeef")
    public ResponseEntity<BabyBeef> createBabyBeef(@Valid @RequestBody BabyBeef babyBeef) throws RoleInfoNotFoundException {

        return new ResponseEntity<BabyBeef>(babyBeefService.createBabyBeef(babyBeef), HttpStatus.CREATED);
    }

    @ApiOperation(value = "Getting calculate")
    @PostMapping("/calculate")
    public BigDecimal calculate(@RequestBody List<Calculate> calculate) {

        return calculateService.calculate(calculate);
    }

    @ApiOperation(value = "Getting for Client true")
    @GetMapping("/retrieve/babyBeef")
    public ResponseEntity<List<BabyBeef>> retrieveBabyBeefClientTrue(@RequestParam(required = true) String specialty, @RequestParam(required = false) String disponibility,
                                                                     @PageableDefault(sort = "value", direction = Sort.Direction.ASC, page = 0, size = 100) Pageable pageable) {

        return new ResponseEntity<List<BabyBeef>>(babyBeefService.retrieveBabyBeefClient(specialty, disponibility, pageable), new HttpHeaders(), HttpStatus.OK);
    }

    @ApiOperation(value = "Getting for Client true paginated")
    @GetMapping("/retrieve/babyBeef/paginated")
    public Page<BabyBeef> retrieveBabyBeefClientTruePaginated(@RequestParam(required = true) String specialty, @RequestParam(required = false) String disponibility,
                                                              @PageableDefault(sort = "value", direction = Sort.Direction.ASC, page = 0, size = 100) Pageable pageable) {

        return babyBeefService.retrieveBabyBeefClientPaginated(specialty, disponibility, pageable);
    }


    @ApiOperation(value = "Getting for Partner")
    @GetMapping("/babyBeef")
    public ResponseEntity<List<BabyBeef>> retrieveBabyBeefPartner(@PageableDefault(sort = "value", direction = Sort.Direction.ASC, page = 0, size = 100) Pageable pageable) {

        return new ResponseEntity<List<BabyBeef>>(babyBeefService.retrieveBabyBeefPartner(pageable), new HttpHeaders(), HttpStatus.OK);
    }

    @ApiOperation(value = "Updating disponibility for Partner")
    @PutMapping("/update/disponibility/babyBeef")
    public ResponseEntity<HttpStatus> updateDisponibilityBabyBeef(@RequestParam(required = true) String name, @RequestParam(required = true) String disponibility) throws RoleInfoNotFoundException {

        return new ResponseEntity<HttpStatus>(babyBeefService.updateDisponibilityBabyBeef(name, disponibility), new HttpHeaders(), HttpStatus.OK);
    }

    @ApiOperation(value = "Updating value for Partner")
    @PutMapping("/update/value/babyBeef")
    public ResponseEntity<HttpStatus> updateValueBabyBeef(@RequestParam(required = true) Double value, @RequestParam(required = true) String name) throws RoleInfoNotFoundException {

        return new ResponseEntity<HttpStatus>(babyBeefService.updateValueBabyBeef(value, name), new HttpHeaders(), HttpStatus.OK);
    }
}
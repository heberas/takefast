
package br.com.takeFast.controller;

import br.com.takeFast.model.BabyBeef;
import br.com.takeFast.model.Calculate;
import br.com.takeFast.service.BabyBeefService;
import br.com.takeFast.service.CalculateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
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
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/takeFast")
@Tag(name = "API TAKE FAST", description = "API de gerenciamento TakeFast")

@ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Success"),
        @ApiResponse(responseCode = "201", description = "Created"),
        @ApiResponse(responseCode = "401", description = "Unauthorized"),
        @ApiResponse(responseCode = "403", description = "Forbidden"),
        @ApiResponse(responseCode = "404", description = "Not Found"),
        @ApiResponse(responseCode = "500", description = "Internal Server Error")
})

public class BabyBeefController {

    @Autowired
    private BabyBeefService babyBeefService;

    @Autowired
    private CalculateService calculateService;

    private final Logger logger =
            LoggerFactory.getLogger(BabyBeefController.class);

    @Operation(summary = "Creating for TakeFast")
    @PostMapping("/create/babyBeef")
    public ResponseEntity<BabyBeef> createBabyBeef(
            @Valid @RequestBody BabyBeef babyBeef)
            throws RoleInfoNotFoundException {

        return new ResponseEntity<>(
                babyBeefService.createBabyBeef(babyBeef),
                HttpStatus.CREATED
        );
    }

    @Operation(summary = "Getting calculate")
    @PostMapping("/calculate")
    public BigDecimal calculate(
            @RequestBody List<Calculate> calculate) {

        return calculateService.calculate(calculate);
    }

    @Operation(summary = "Getting for Client true")
    @GetMapping("/retrieve/babyBeef")
    public ResponseEntity<List<BabyBeef>> retrieveBabyBeefClientTrue(
            @RequestParam(required = true) String specialty,
            @RequestParam(required = false) String disponibility,
            @PageableDefault(
                    sort = "value",
                    direction = Sort.Direction.ASC,
                    page = 0,
                    size = 100
            ) Pageable pageable) {

        return new ResponseEntity<>(
                babyBeefService.retrieveBabyBeefClient(
                        specialty,
                        disponibility,
                        pageable
                ),
                new HttpHeaders(),
                HttpStatus.OK
        );
    }

    @Operation(summary = "Getting for Client true paginated")
    @GetMapping("/retrieve/babyBeef/paginated")
    public Page<BabyBeef> retrieveBabyBeefClientTruePaginated(
            @RequestParam(required = true) String specialty,
            @RequestParam(required = false) String disponibility,
            @PageableDefault(
                    sort = "value",
                    direction = Sort.Direction.ASC,
                    page = 0,
                    size = 100
            ) Pageable pageable) {

        return babyBeefService.retrieveBabyBeefClientPaginated(
                specialty,
                disponibility,
                pageable
        );
    }

    @Operation(summary = "Getting for Partner")
    @GetMapping("/babyBeef")
    public ResponseEntity<List<BabyBeef>> retrieveBabyBeefPartner(
            @PageableDefault(
                    sort = "value",
                    direction = Sort.Direction.ASC,
                    page = 0,
                    size = 100
            ) Pageable pageable) {

        return new ResponseEntity<>(
                babyBeefService.retrieveBabyBeefPartner(pageable),
                new HttpHeaders(),
                HttpStatus.OK
        );
    }

    @Operation(summary = "Updating disponibility for Partner")
    @PutMapping("/update/disponibility/babyBeef")
    public ResponseEntity<HttpStatus> updateDisponibilityBabyBeef(
            @RequestParam(required = true) String name,
            @RequestParam(required = true) String disponibility)
            throws RoleInfoNotFoundException {

        return new ResponseEntity<>(
                babyBeefService.updateDisponibilityBabyBeef(
                        name,
                        disponibility
                ),
                new HttpHeaders(),
                HttpStatus.OK
        );
    }

    @Operation(summary = "Updating value for Partner")
    @PutMapping("/update/value/babyBeef")
    public ResponseEntity<HttpStatus> updateValueBabyBeef(
            @RequestParam(required = true) Double value,
            @RequestParam(required = true) String name)
            throws RoleInfoNotFoundException {

        return new ResponseEntity<>(
                babyBeefService.updateValueBabyBeef(value, name),
                new HttpHeaders(),
                HttpStatus.OK
        );
    }
}

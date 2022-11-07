package br.com.takeFast.service;

import br.com.takeFast.model.BabyBeef;
import br.com.takeFast.repository.BabyBeefRepository;
import br.com.takeFast.repository.PaginationRepository;
import ch.qos.logback.classic.Logger;
import com.github.dozermapper.core.DozerBeanMapperBuilder;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.IncorrectResultSizeDataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.validation.Valid;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BabyBeefService {

    private static Logger logger = (Logger) LoggerFactory.getLogger(BabyBeefService.class);

    @Autowired
    private BabyBeefRepository babyBeefRepository;

    @Autowired
    private PaginationRepository paginationRepository;


    @Autowired
    private EntityManager em;

    private static final String SPECIALTY = "ENTRADA";

    public BabyBeef createBabyBeef(@Valid BabyBeef babyBeef) {

        babyBeef.setName(babyBeef.getName().trim());
        babyBeef.setCreated(LocalDateTime.now());
        babyBeef.setDisponibility("Sim");
        babyBeef.setUpdateDisponibility(LocalDateTime.now());


        return babyBeefRepository.save(DozerBeanMapperBuilder.buildDefault().map(babyBeef, BabyBeef.class));
    }

    public List<BabyBeef> retrieveBabyBeefClient(String specialty, String disponibility, Pageable pageable) {
        if (specialty.isEmpty() || specialty == null) {
            List<BabyBeef> listFiltered = babyBeefRepository.retrieveOrderBySpecialty().stream().filter(t -> t.getDisponibility().equals(disponibility))
                    .collect(Collectors.toList());
            List<BabyBeef> list = new ArrayList<>();
            listFiltered.forEach(l -> {
                BabyBeef babyBeef = new BabyBeef();
                babyBeef.setValue(toRoundCurrency(l.getValue()));
                babyBeef.setCreated(l.getCreated());
                babyBeef.setDisponibility(l.getDisponibility());
                babyBeef.setName(l.getName().trim());
                babyBeef.setSpecialty(l.getSpecialty());
                babyBeef.setUpdateDisponibility(l.getUpdateDisponibility());
                list.add(babyBeef);

            });

            final int START = pageable.getPageNumber();
            final int END = Math.min((START + pageable.getPageSize()), list.size());

            Page<BabyBeef> listBabybeef = new PageImpl<>(list.subList(validateSize(list.size(), START), validateSize(list.size(), END)), pageable, list.size());
            return listBabybeef.getContent();
        }

        //TODO (Filtrando parâmetro com allMatch em lista dentro de Objeto Lista)
        //List<TripDto> tripsFilteredBySeatsAvailable = new ArrayList<>();
        //trips.forEach(l -> {
        //if (l.getParts().stream().allMatch(t -> t.getAvailableSeats() != 0)) {
        //TripDto tripsEach = new TripDto();
        //tripsEach.setFrom(l.getFrom());
        //tripsEach.setTo(l.getTo());
        //tripsEach.setType(l.getType());
        //tripsEach.setPrice(l.getPrice());
        //tripsEach.setReferencePrice(l.getReferencePrice());
        //tripsEach.setOriginalPrice(l.getOriginalPrice());
        //tripsEach.setWaitingTime(l.getWaitingTime());
        //tripsEach.setDuration(l.getDuration());
        //tripsEach.setParts(l.getParts());
        //tripsFilteredBySeatsAvailable.add(tripsEach);
        //};

        //});
        //return tripsFilteredBySeatsAvailable;


        if (disponibility == null) {
            List<BabyBeef> listFiltered = babyBeefRepository.retrieveOrderBySpecialty().stream().filter(t -> t.getSpecialty().equals(specialty)).collect(Collectors.toList());
            List<BabyBeef> list = new ArrayList<>();
            listFiltered.forEach(l -> {
                BabyBeef babyBeef = new BabyBeef();
                babyBeef.setValue(toRoundCurrency(l.getValue()));
                babyBeef.setCreated(l.getCreated());
                babyBeef.setDisponibility(l.getDisponibility());
                babyBeef.setName(l.getName().trim());
                babyBeef.setSpecialty(l.getSpecialty());
                babyBeef.setUpdateDisponibility(l.getUpdateDisponibility());
                list.add(babyBeef);

            });
            final int START = pageable.getPageNumber();
            final int END = Math.min((START + pageable.getPageSize()), list.size());

            Page<BabyBeef> listBabybeef = new PageImpl<>(list.subList(validateSize(list.size(), START), validateSize(list.size(), END)), pageable, list.size());
            return listBabybeef.getContent();
        }

        List<BabyBeef> listFilteredForSpecialty = babyBeefRepository.retrieveOrderBySpecialty().stream().filter(s -> s.getSpecialty().equals(specialty)).collect(Collectors.toList());
        List<BabyBeef> listFilteredForTrue = listFilteredForSpecialty.stream().filter(d -> d.getDisponibility().equals(disponibility)).collect(Collectors.toList());

        List<BabyBeef> list = new ArrayList<>();
        listFilteredForTrue.forEach(l -> {
            BabyBeef babyBeef = new BabyBeef();
            babyBeef.setValue(toRoundCurrency(l.getValue()));
            babyBeef.setCreated(l.getCreated());
            babyBeef.setDisponibility(l.getDisponibility());
            babyBeef.setName(l.getName().trim());
            babyBeef.setSpecialty(l.getSpecialty());
            babyBeef.setUpdateDisponibility(l.getUpdateDisponibility());
            list.add(babyBeef);

        });
        final int START = pageable.getPageNumber();
        final int END = Math.min((START + pageable.getPageSize()), list.size());

        Page<BabyBeef> listBabybeef = new PageImpl<>(list.subList(validateSize(list.size(), START), validateSize(list.size(), END)), pageable, list.size());
        return listBabybeef.getContent();
    }

    public List<BabyBeef> retrieveBabyBeefPartner(Pageable pageable) {

        List<BabyBeef> response = babyBeefRepository.retrieveOrderBySpecialty();

        List<BabyBeef> list = new ArrayList<>();
        response.forEach(l -> {
            BabyBeef babyBeef = new BabyBeef();
            babyBeef.setValue(toRoundCurrency(l.getValue()));
            babyBeef.setCreated(l.getCreated());
            babyBeef.setDisponibility(l.getDisponibility());
            babyBeef.setName(l.getName().trim());
            babyBeef.setSpecialty(l.getSpecialty());
            babyBeef.setUpdateDisponibility(l.getUpdateDisponibility());
            list.add(babyBeef);

        });
        final int START = pageable.getPageNumber();
        final int END = Math.min((START + pageable.getPageSize()), list.size());

        Page<BabyBeef> listBabybeef = new PageImpl<>(list.subList(validateSize(list.size(), START), validateSize(list.size(), END)), pageable, list.size());
        return listBabybeef.getContent();
    }

    public HttpStatus updateDisponibilityBabyBeef(String name, String disponibility) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime update_disponibility = LocalDateTime.parse(LocalDateTime.now().format(formatter), formatter);

            Long id = babyBeefRepository.findByIdWhereName(name.trim());
            if (id == null) {
                logger.info("Nome de item não encontrado, portanto id nulo");
                return HttpStatus.NOT_FOUND;
            }
            babyBeefRepository.updateDisponibilityById(disponibility, id, update_disponibility);
        } catch (Exception ex) {
            logger.info("Existe duplicidade de nome de item, portanto existem dois ou mais id");
            throw ex;
        }
        return HttpStatus.OK;
    }

    public HttpStatus updateValueBabyBeef(Double value, String name) {
        try {
            Long id = babyBeefRepository.findByIdWhereName(name.trim());
            if (id == null) {
                logger.info("Nome de item não encontrado, portanto id nulo");
                return HttpStatus.NOT_FOUND;
            }
            babyBeefRepository.updateValueById(toRoundCurrency(new BigDecimal(value, MathContext.DECIMAL64)), id);
        } catch (IncorrectResultSizeDataAccessException ex) {
            logger.info("Existe duplicidade de nome de item, portanto existem dois ou mais id");
            throw ex;
        }
        return HttpStatus.OK;
    }

    public HttpStatus excluirItem(String name) {
        try {
            Long id = babyBeefRepository.findByIdWhereName(name.trim());
            if (id == null) {
                logger.info("Nome de item não encontrado, portanto id nulo");
                return HttpStatus.NOT_FOUND;
            }
            babyBeefRepository.deleteById(id);
        } catch (IncorrectResultSizeDataAccessException ex) {
            logger.info("Existe duplicidade de nome de item, portanto existem dois ou mais id");
            throw ex;
        }
        return HttpStatus.OK;
    }

    public static List<BabyBeef> toListTakeFast(List<BabyBeef> lista) {

        for (BabyBeef babyBeef : lista) {
            if (babyBeef.getName() != "Name") {
                // TODO ()
                if (babyBeef.getSpecialty().equalsIgnoreCase(SPECIALTY) && babyBeef.getCreated().equals(LocalDateTime.now())) {
                    // TODO ()
                }
            }
        }

        List<BabyBeef> list = new ArrayList<>();
        lista.forEach(l -> {
            BabyBeef babyBeef = new BabyBeef();
            list.add(babyBeef);
        });
        return list;
    }

    public static BigDecimal toRoundCurrency(BigDecimal value) {
        return value.setScale(2, RoundingMode.HALF_EVEN);
    }

    public Page<BabyBeef> retrieveBabyBeefClientPaginated(String specialty, String disponibility, Pageable pageable) {
        if (specialty.isEmpty() || specialty == null) {
            List<BabyBeef> listFiltered = paginationRepository.findAllBySpecialty(pageable).stream().filter(t -> t.getDisponibility().equals(disponibility))
                    .collect(Collectors.toList());
            List<BabyBeef> list = new ArrayList<>();
            listFiltered.forEach(l -> {
                BabyBeef babyBeef = new BabyBeef();
                babyBeef.setValue(toRoundCurrency(l.getValue()));
                babyBeef.setCreated(l.getCreated());
                babyBeef.setDisponibility(l.getDisponibility());
                babyBeef.setName(l.getName().trim());
                babyBeef.setSpecialty(l.getSpecialty());
                babyBeef.setUpdateDisponibility(l.getUpdateDisponibility());
                list.add(babyBeef);

            });
            // TODO(convertendo lista em objeto Page)
            Page<BabyBeef> pages = new PageImpl<BabyBeef>(list, (pageable), list.size());
            return pages;

        }

        //TODO (Filtrando parâmetro com allMatch em lista dentro de Objeto Lista)
        //List<TripDto> tripsFilteredBySeatsAvailable = new ArrayList<>();
        //trips.forEach(l -> {
        //if (l.getParts().stream().allMatch(t -> t.getAvailableSeats() != 0)) {
        //TripDto tripsEach = new TripDto();
        //tripsEach.setFrom(l.getFrom());
        //tripsEach.setTo(l.getTo());
        //tripsEach.setType(l.getType());
        //tripsEach.setPrice(l.getPrice());
        //tripsEach.setReferencePrice(l.getReferencePrice());
        //tripsEach.setOriginalPrice(l.getOriginalPrice());
        //tripsEach.setWaitingTime(l.getWaitingTime());
        //tripsEach.setDuration(l.getDuration());
        //tripsEach.setParts(l.getParts());
        //tripsFilteredBySeatsAvailable.add(tripsEach);
        //};

        //});
        //return tripsFilteredBySeatsAvailable;


        if (disponibility == null) {
            List<BabyBeef> listFiltered = paginationRepository.findAllBySpecialty(pageable).stream().filter(t -> t.getSpecialty().equals(specialty)).collect(Collectors.toList());
            List<BabyBeef> list = new ArrayList<>();
            listFiltered.forEach(l -> {
                BabyBeef babyBeef = new BabyBeef();
                babyBeef.setValue(toRoundCurrency(l.getValue()));
                babyBeef.setCreated(l.getCreated());
                babyBeef.setDisponibility(l.getDisponibility());
                babyBeef.setName(l.getName().trim());
                babyBeef.setSpecialty(l.getSpecialty());
                babyBeef.setUpdateDisponibility(l.getUpdateDisponibility());
                list.add(babyBeef);

            });
            Page<BabyBeef> pages = new PageImpl<BabyBeef>(list, (pageable), list.size());
            return pages;

        }

        List<BabyBeef> listFilteredForSpecialty = paginationRepository.findAllBySpecialty(pageable).stream().filter(s -> s.getSpecialty().equals(specialty)).collect(Collectors.toList());
        List<BabyBeef> listFilteredForTrue = listFilteredForSpecialty.stream().filter(d -> d.getDisponibility().equals(disponibility)).collect(Collectors.toList());

        List<BabyBeef> list = new ArrayList<>();
        listFilteredForTrue.forEach(l -> {
            BabyBeef babyBeef = new BabyBeef();
            babyBeef.setValue(toRoundCurrency(l.getValue()));
            babyBeef.setCreated(l.getCreated());
            babyBeef.setDisponibility(l.getDisponibility());
            babyBeef.setName(l.getName().trim());
            babyBeef.setSpecialty(l.getSpecialty());
            babyBeef.setUpdateDisponibility(l.getUpdateDisponibility());
            list.add(babyBeef);

        });
        Page<BabyBeef> pages = new PageImpl<BabyBeef>(list, (pageable), list.size());
        return pages;
    }

    private int validateSize(int initial, int ending) {
        if (initial < ending) return initial;
        return ending;
    }
}

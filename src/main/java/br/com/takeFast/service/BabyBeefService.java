package br.com.takeFast.service;

import br.com.takeFast.model.BabyBeef;
import br.com.takeFast.repository.BabyBeefRepository;
import ch.qos.logback.classic.Logger;
import com.github.dozermapper.core.DozerBeanMapperBuilder;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.management.relation.RoleInfoNotFoundException;
import javax.persistence.EntityManager;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BabyBeefService {

    private static Logger logger = (Logger) LoggerFactory.getLogger(BabyBeefService.class);

    @Autowired
    private BabyBeefRepository babyBeefRepository;

    @Autowired
    private EntityManager em;

    public BabyBeef createPetiscoBabyBeef(BabyBeef babyBeef) throws RoleInfoNotFoundException {

        babyBeef.setCreated(LocalDateTime.now());
        babyBeef.setDisponibility(true);
        babyBeef.setUpdateDisponibility(LocalDateTime.now());

        return babyBeefRepository.save(DozerBeanMapperBuilder.buildDefault().map(babyBeef, BabyBeef.class));
    }

    public List<BabyBeef> retrievePetiscoBabyBeefClient() {

        List<BabyBeef> response = babyBeefRepository.findAll().stream().filter(t -> t.getDisponibility().equals(true)).collect(Collectors.toList());

        List<BabyBeef> list = new ArrayList<>();
        response.forEach(l -> {
            BabyBeef babyBeef = new BabyBeef();
            babyBeef.setValue(l.getValue());
            babyBeef.setCreated(l.getCreated());
            babyBeef.setDisponibility(l.getDisponibility());
            babyBeef.setName(l.getName().replace("+", " "));
            babyBeef.setUpdateDisponibility(l.getUpdateDisponibility());
            list.add(babyBeef);

        });
        return list;
    }

    public List<BabyBeef> retrievePetiscoBabyBeefPartner() {

        List<BabyBeef> response = babyBeefRepository.findAll();

        List<BabyBeef> list = new ArrayList<>();
        response.forEach(l -> {
            BabyBeef babyBeef = new BabyBeef();
            babyBeef.setValue(l.getValue());
            babyBeef.setCreated(l.getCreated());
            babyBeef.setDisponibility(l.getDisponibility());
            babyBeef.setName(l.getName().replace("+", " "));
            babyBeef.setUpdateDisponibility(l.getUpdateDisponibility());
            list.add(babyBeef);

        });
        return list;
    }

    public static List<BabyBeef> toListTakeFast(List<BabyBeef> lista) {
        List<BabyBeef> list = new ArrayList<>();
        lista.forEach(l -> {
            BabyBeef babyBeef = new BabyBeef();
            list.add(babyBeef);
        });
        return list;
    }
}

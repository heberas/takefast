package br.com.takeFast.service;

import br.com.takeFast.model.TakeFast;
import br.com.takeFast.repository.TakeFastRepository;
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
public class TakeFastService {

    private static Logger logger = (Logger) LoggerFactory.getLogger(TakeFastService.class);

    @Autowired
    private TakeFastRepository takeFastRepository;

    @Autowired
    private EntityManager em;

    public TakeFast createPetiscoPartner(TakeFast takeFast) throws RoleInfoNotFoundException {

        takeFast.setCreated(LocalDateTime.now());
        takeFast.setDisponibility(false);
        takeFast.setUpdateDisponibility(LocalDateTime.now());

        return takeFastRepository.save(DozerBeanMapperBuilder.buildDefault().map(takeFast, TakeFast.class));
    }

    public List<TakeFast> retrievePetiscoPartner() {

        List<TakeFast> response = takeFastRepository.findAll().stream().filter(t -> t.getDisponibility().equals(true)).collect(Collectors.toList());

        List<TakeFast> list = new ArrayList<>();
        response.forEach(l -> {
            TakeFast takeFast = new TakeFast();
            takeFast.setValue(l.getValue());
            takeFast.setCreated(l.getCreated());
            takeFast.setDisponibility(l.getDisponibility());
            takeFast.setName(l.getName().replace("+", " "));
            takeFast.setUpdateDisponibility(l.getUpdateDisponibility());
            list.add(takeFast);

        });
        return list;
    }

    public static List<TakeFast> toListTakeFast(List<TakeFast> lista) {
        List<TakeFast> list = new ArrayList<>();
        lista.forEach(l -> {
            TakeFast takeFast = new TakeFast();
            list.add(takeFast);
        });
        return list;
    }
}

package br.com.takeFast.service;

import br.com.takeFast.model.PetiscoPartner;
import br.com.takeFast.repository.PetiscoPartnerRepository;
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
    private PetiscoPartnerRepository petiscoPartnerRepository;

    @Autowired
    private EntityManager em;

    public PetiscoPartner createPetiscoPartner(PetiscoPartner petiscoPartner) throws RoleInfoNotFoundException {

        petiscoPartner.setCreated(LocalDateTime.now());
        petiscoPartner.setDisponibility(false);
        petiscoPartner.setUpdateDisponibility(LocalDateTime.now());

        return petiscoPartnerRepository.save(DozerBeanMapperBuilder.buildDefault().map(petiscoPartner, PetiscoPartner.class));
    }

    public List<PetiscoPartner> retrievePetiscoPartner() {

        List<PetiscoPartner> response = petiscoPartnerRepository.findAll().stream().filter(t -> t.getDisponibility().equals(true)).collect(Collectors.toList());

        List<PetiscoPartner> list = new ArrayList<>();
        response.forEach(l -> {
            PetiscoPartner petiscoPartner = new PetiscoPartner();
            petiscoPartner.setValue(l.getValue());
            petiscoPartner.setCreated(l.getCreated());
            petiscoPartner.setDisponibility(l.getDisponibility());
            petiscoPartner.setName(l.getName().replace("+", " "));
            petiscoPartner.setUpdateDisponibility(l.getUpdateDisponibility());
            list.add(petiscoPartner);

        });
        return list;
    }

    public static List<PetiscoPartner> toListTakeFast(List<PetiscoPartner> lista) {
        List<PetiscoPartner> list = new ArrayList<>();
        lista.forEach(l -> {
            PetiscoPartner petiscoPartner = new PetiscoPartner();
            list.add(petiscoPartner);
        });
        return list;
    }
}

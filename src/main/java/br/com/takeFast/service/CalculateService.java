package br.com.takeFast.service;

import br.com.takeFast.model.Calculate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class CalculateService {

    public BigDecimal calculate(List<Calculate> calculate) {
        return BigDecimal.valueOf(sumProducts(calculate)).setScale(2, RoundingMode.HALF_EVEN);
    }

    public double sumProducts(List<Calculate> calculate) {
        return calculate.stream().mapToDouble(c -> c.getValue() * c.getQtde()).sum();
    }
}

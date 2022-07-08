package br.com.takeFast.model;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;


@Entity
@Table(name = "baby_beef")
public class BabyBeef {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "id_Sequence")
    private Long id;
    @Column(name = "created", nullable = false)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm:ss")
    private LocalDateTime created;
    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "specialty", nullable = false)
    private String specialty;
    @Column(name = "value", nullable = false)
    private BigDecimal value;
    @Column(name = "disponibility", nullable = false)
    private Boolean disponibility;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm:ss")
    @Column(name = "update_disponibility", nullable = false)
    private LocalDateTime updateDisponibility;

    public LocalDateTime getCreated() {
        return created;
    }

    public void setCreated(LocalDateTime created) {
        this.created = created;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getValue() {
        return value;
    }

    public void setValue(BigDecimal value) {
        this.value = value;
    }

    public Boolean getDisponibility() {
        return disponibility;
    }

    public void setDisponibility(Boolean disponibility) {
        this.disponibility = disponibility;
    }

    public LocalDateTime getUpdateDisponibility() {
        return updateDisponibility;
    }

    public void setUpdateDisponibility(LocalDateTime updateDisponibility) {
        this.updateDisponibility = updateDisponibility;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }
}

package br.com.takeFast.model;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.persistence.*;
import java.time.LocalDateTime;


@Entity
@Table(name = "petisco_partner")
public class TakeFast {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "id_Sequence")
    private Long id;
    @Column(name = "created", nullable = false)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm:ss")
    private LocalDateTime created;
    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "value", nullable = false)
    private Double value;
    @Column(name = "disponibility", nullable = false)
    private Boolean disponibility;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm:ss")
    @Column(name = "update_disponibility", nullable = false)
    private LocalDateTime updateDisponibility;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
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
}

package br.com.takeFast.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "baby_beef")
public class BabyBeef {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "id_Sequence")
    @Getter(AccessLevel.NONE)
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
}

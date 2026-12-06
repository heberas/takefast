package br.com.takeFast.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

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
    @NotBlank(message = "Nome não pode estar em branco")
    @NotNull(message = "Nome não pode ser nulo")
    @Size(min = 3, max = 45, message
            = "About Me must be between 3 and 45 characters")
    @Column(name = "name", nullable = false)
    private String name;
    @NotBlank(message = "Especialidade não pode estar em branco")
    @NotNull(message = "Especialidade não pode ser nulo")
    @Size(min = 6, max = 10, message
            = "About Me must be between 6 and 10 characters")
    @Column(name = "specialty", nullable = false)
    private String specialty;
    @Column(name = "value", nullable = false)
    private BigDecimal value;
    @Size(min = 3, max = 3, message
            = "About Me must be 3 characters")
    @Column(name = "disponibility", nullable = false)
    private String disponibility;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm:ss")
    @Column(name = "update_disponibility", nullable = false)
    private LocalDateTime updateDisponibility;
}

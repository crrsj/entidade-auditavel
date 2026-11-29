package br.com.games.dto;


import br.com.games.enums.Plataforma;
import br.com.games.repository.ValidarAtributos;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NonNull;
import org.apache.logging.log4j.message.Message;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class GamesDto {

    private UUID id;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm:ss")
    private LocalDateTime dataCriacao;
    @NotBlank(groups = ValidarAtributos.class, message = "não pode estar em branco nem ser nulo.")
    private String nome;
    @NotNull(groups = ValidarAtributos.class, message = "não pode ser nulo.")
    private Plataforma plataforma;
    @NotBlank(groups = ValidarAtributos.class, message = "não pode estar em branco nem ser nulo.")
    private String desenvolvedora;
    @NotNull(groups = ValidarAtributos.class, message = "não pode ser nulo.")
    private int anoLancamento;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm:ss")
    private LocalDateTime atualizadoEm;
}

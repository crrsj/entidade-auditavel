package br.com.games.entity;

import br.com.games.enums.Plataforma;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tb_games")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Games extends EntidadeBase{
    @Id
    @GeneratedValue(strategy =  GenerationType.AUTO)
    private UUID id;

    @Column(nullable = false)
    private String nome;
    @Enumerated(EnumType.STRING)
    private Plataforma plataforma;
    @Column(nullable = false)
    private String desenvolvedora;
    @Column(nullable = false)
    private int anoLancamento;





}

package br.com.games.controller;


import br.com.games.dto.AtributosValidos;
import br.com.games.dto.GamesDto;
import br.com.games.entity.Games;
import br.com.games.repository.ValidarAtributos;
import br.com.games.service.GamesService;
import jakarta.validation.groups.Default;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.UUID;

@RestController
@RequestMapping("/api/games")
@RequiredArgsConstructor
public class GamesController {

    public final GamesService gamesService;

    @PostMapping
    public ResponseEntity<GamesDto>salvarGames(@RequestBody @Validated({Default.class, ValidarAtributos.class})GamesDto gamesDto){
        var games = gamesService.salvarGame(gamesDto);
        var uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(games.getId()).toUri();
        return ResponseEntity.created(uri).body(games);
    }


    @PatchMapping("/{id}")
    public ResponseEntity<GamesDto>atualizarGames(@PathVariable UUID id, @RequestBody @Validated(Default.class) GamesDto gamesDto){
        return ResponseEntity.ok(gamesService.atualizarGames(id, gamesDto));
    }

    @GetMapping
    public ResponseEntity<Page<GamesDto>>listarTodos(Pageable pageable){
        Page<GamesDto>games = gamesService.listarGames(pageable);
        return ResponseEntity.ok(games);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GamesDto>buscarGamePorId(@PathVariable UUID id){
        return ResponseEntity.ok(gamesService.buscarGamePorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>excluirGame(@PathVariable UUID id){
        gamesService.excluirGame(id);
        return ResponseEntity.noContent().build();
    }

}

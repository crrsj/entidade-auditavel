package br.com.games.service;


import br.com.games.dto.GamesDto;
import br.com.games.entity.Games;
import br.com.games.excessoes.GameNaoEncontrado;
import br.com.games.repository.GamesRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class GamesService {

    private final GamesRepository gamesRepository;
    private final ModelMapper modelMapper;


    @Transactional
    public GamesDto salvarGame(GamesDto  gamesDto){
        var games = modelMapper.map(gamesDto, Games.class);
        var gamesSalvo = gamesRepository.save(games);
        return modelMapper.map(gamesSalvo, GamesDto.class);
    }

    public Page<GamesDto>listarGames(Pageable pageable){
        return gamesRepository.findAll(pageable).map(games->modelMapper.map(games, GamesDto.class));
    }

    public Games buscarOuLancarExcessao(UUID id){
        return gamesRepository.findById(id).orElseThrow(()->new GameNaoEncontrado("Game não encontrado com o id: " + id));

    }

    public GamesDto buscarGamePorId(UUID id){
     var game =  buscarOuLancarExcessao(id);
     return modelMapper.map(game, GamesDto.class);
    }


    @Transactional
    public GamesDto atualizarGames(UUID id, GamesDto gamesDto){
        var game =  buscarOuLancarExcessao(id);
        modelMapper.map(gamesDto,game);
        return modelMapper.map(game, GamesDto.class);
    }

    @Transactional
    public void excluirGame(UUID id){
        var game =  buscarOuLancarExcessao(id);
        gamesRepository.delete(game);
    }

}

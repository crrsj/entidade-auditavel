package br.com.games.repository;

import br.com.games.entity.Games;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface GamesRepository extends JpaRepository<Games, UUID> {
}

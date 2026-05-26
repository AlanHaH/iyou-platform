package com.iyou.backend.service;

import com.iyou.backend.entity.Game;
import com.iyou.backend.repository.GameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameService {

    @Autowired
    private GameRepository gameRepository;

    public List<Game> findAll() {
        return gameRepository.findAll();
    }

    public Game findById(Long id) {
        return gameRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("游戏不存在: " + id));
    }

    public Game save(Game game) {
        return gameRepository.save(game);
    }

    public Game update(Long id, Game details) {
        Game game = findById(id);
        game.setTitle(details.getTitle());
        game.setDescription(details.getDescription());
        game.setDeveloper(details.getDeveloper());
        game.setPublisher(details.getPublisher());
        game.setReleaseDate(details.getReleaseDate());
        game.setCoverImage(details.getCoverImage());
        return gameRepository.save(game);
    }

    public void delete(Long id) {
        Game game = findById(id);
        gameRepository.delete(game);
    }
}

package com.gsn.playermanagement.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.gsn.playermanagement.entity.Player;
import com.gsn.playermanagement.repository.PlayerRepository;

@Service
public class PlayerService {

    private final PlayerRepository playerRepository;
    
    public PlayerService(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    public List<Player> getAllPlayers() {
        return playerRepository.findAll();
    }

    public Player getPlayerById(Long id){
        return playerRepository.findById(id).orElse(null);
    }

    public Player createPlayer(Player player) {
        return playerRepository.save(player);
    }

    public Player deletePlayer(Long id){
        Player player = playerRepository.findById(id).orElse(null);
        if(player != null){
            playerRepository.delete(player);
        }
        return player;
    }

    public Player updatePlayer(Long id, Player playerDetails){
        Player player = playerRepository.findById(id).orElse(null);
        if(player != null){
            player.setName(playerDetails.getName());
            player.setMail(playerDetails.getMail());
            player.setPassword(playerDetails.getPassword());
            return playerRepository.save(player);
        }
        return null;
    }
    
}

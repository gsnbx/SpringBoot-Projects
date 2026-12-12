package com.gsn.playermanagement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gsn.playermanagement.entity.Player;
import com.gsn.playermanagement.service.PlayerService;

@RestController
@RequestMapping("/players")
public class PlayerController {
    
    private final PlayerService playerService;
    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }   

    @GetMapping("/list")
    public List<Player> getAllPlayers(){
        return playerService.getAllPlayers();
    }

    @GetMapping("find/{id}")
    public Player getPlayerById(@PathVariable Long id){
        return playerService.getPlayerById(id);
    }

    @PostMapping("/create") 
    public Player createPlayer(@RequestBody Player player){
        return playerService.createPlayer(player);
    }

    @DeleteMapping("delete/{id}")
    public Player deletePlayer(@PathVariable Long id){
        return playerService.deletePlayer(id);
    }

    @PutMapping("update/{id}")
    public Player updatePlayer(@PathVariable Long id, @RequestBody Player player){
        Player existingPlayer = playerService.getPlayerById(id);
        if(existingPlayer != null){
            existingPlayer.setName(player.getName());
            existingPlayer.setMail(player.getMail());
            existingPlayer.setPassword(player.getPassword());
            return playerService.createPlayer(existingPlayer);
        }
        return null;
    }
}
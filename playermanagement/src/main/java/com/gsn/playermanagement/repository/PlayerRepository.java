package com.gsn.playermanagement.repository;

import com.gsn.playermanagement.entity.Player;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerRepository extends JpaRepository<Player, Long> {

}

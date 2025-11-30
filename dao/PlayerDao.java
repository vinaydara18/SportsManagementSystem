package com.codegnan.dao;

import java.util.List;

import com.codegnan.exceptions.PlayerNotFoundException;
import com.codegnan.model.Player;

public interface PlayerDao {

	    Player save(Player player);
	    
	    Player findById(int id) throws PlayerNotFoundException;

	    List<Player> findAll();

	    Player update(Player player) throws PlayerNotFoundException;

	    void deleteById(int id) throws PlayerNotFoundException;
	}


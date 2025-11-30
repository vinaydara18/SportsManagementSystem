package com.codegnan.service;

import java.util.List;

import com.codegnan.exceptions.InvalidPlayerDataException;
import com.codegnan.exceptions.PlayerNotFoundException;
import com.codegnan.model.Player;

public interface PlayerService {

	Player addPlayer(String name, int age, String sport, String teamName) throws InvalidPlayerDataException;

	Player getPlayerById(int id) throws PlayerNotFoundException;

	List<Player> getAllPlayers();

	Player updatePlayer(int id, String name, int age, String sport, String teamName)
			throws PlayerNotFoundException, InvalidPlayerDataException;

	void deletePlayer(int id) throws PlayerNotFoundException;
}

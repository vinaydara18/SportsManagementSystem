package com.codegnan.service;

import java.util.List;

import com.codegnan.dao.PlayerDao;
import com.codegnan.exceptions.InvalidPlayerDataException;
import com.codegnan.exceptions.PlayerNotFoundException;
import com.codegnan.model.Player;

public class PlayerServiceImpl implements PlayerService {

	private PlayerDao playerDao;

	public PlayerServiceImpl(PlayerDao playerDao) {
		this.playerDao = playerDao;
	}

	private void validatePlayerData(String name, int age) throws InvalidPlayerDataException {
		if (name == null || name.isBlank()) {
			throw new InvalidPlayerDataException("Name cannot be empty");
		}
		if (age <= 0) {
			throw new InvalidPlayerDataException("Age must be greater than 0");
		}
	}

	@Override
	public Player addPlayer(String name, int age, String sport, String teamName) throws InvalidPlayerDataException {

		validatePlayerData(name, age);
		Player player = new Player(name, age, sport, teamName);
		return playerDao.save(player);
	}

	@Override
	public Player getPlayerById(int id) throws PlayerNotFoundException {
		return playerDao.findById(id);
	}

	@Override
	public List<Player> getAllPlayers() {
		return playerDao.findAll();
	}

	@Override
	public Player updatePlayer(int id, String name, int age, String sport, String teamName)
			throws PlayerNotFoundException, InvalidPlayerDataException {

		validatePlayerData(name, age);

		Player existing = playerDao.findById(id);
		existing.setName(name);
		existing.setAge(age);
		existing.setSport(sport);
		existing.setTeamName(teamName);

		return playerDao.update(existing);
	}

	@Override
	public void deletePlayer(int id) throws PlayerNotFoundException {
		playerDao.deleteById(id);
	}
}

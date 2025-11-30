package com.codegnan.dao;

import java.util.ArrayList;
import java.util.List;

import com.codegnan.exceptions.PlayerNotFoundException;
import com.codegnan.model.Player;

public class PlayerDaoImpl implements PlayerDao {

	private List<Player> players = new ArrayList<>();
	private int nextId = 1; 

	@Override
	public Player save(Player player) {
		player.setId(nextId++);
		players.add(player);
		return player;
	}

	@Override
	public Player findById(int id) throws PlayerNotFoundException {
		for (Player p : players) {
			if (p.getId() == id) {
				return p;
			}
		}
		throw new PlayerNotFoundException("Player not found with ID: " + id);
	}

	@Override
	public List<Player> findAll() {
		return players;
	}

	@Override
	public Player update(Player player) throws PlayerNotFoundException {
		Player existing = findById(player.getId()); 

		existing.setName(player.getName());
		existing.setAge(player.getAge());
		existing.setSport(player.getSport());
		existing.setTeamName(player.getTeamName());

		return existing;
	}

	@Override
	public void deleteById(int id) throws PlayerNotFoundException {
		Player existing = findById(id);
		players.remove(existing);
	}
}

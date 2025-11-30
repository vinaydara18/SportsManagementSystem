package com.codegnan.controller;

import java.util.List;

import com.codegnan.dao.PlayerDaoImpl;
import com.codegnan.exceptions.InvalidPlayerDataException;
import com.codegnan.exceptions.PlayerNotFoundException;
import com.codegnan.model.Player;
import com.codegnan.service.PlayerServiceImpl;

public class SportsManagementController {

	    public static void main(String[] args) {

	        PlayerDaoImpl playerDao = new PlayerDaoImpl();
	        PlayerServiceImpl service = new PlayerServiceImpl(playerDao);

	        //Add Player
	        try {
	            service.addPlayer("Virat Kohli", 35, "Cricket", "RCB");
	            service.addPlayer("Ronaldo", 39, "Football", "AI-Nassar FC");
	            service.addPlayer("Rohit Sharma", 38, "Cricket", "MI");
	            service.addPlayer("Neymar Jr", 33, "Football", "Al Hilal");
	            service.addPlayer("PV Sindhu", 30, "Badminton", "India");
	        } catch (InvalidPlayerDataException e) {
	            System.out.println("Error while adding players: " + e.getMessage());
	        }

	        System.out.println("Players added successfully\n");

	        //Display Player
	        System.out.println("All Players");
	        System.out.println("----------------------------");

	        List<Player> players = service.getAllPlayers();
	        players.forEach(System.out::println);

	        //Fetch Player
	        System.out.println("Fetching Player with ID: 1");

	        try {
	            Player p = service.getPlayerById(1);
	            System.out.println(p);
	        } catch (PlayerNotFoundException e) {
	            System.out.println(e.getMessage());
	        }

	        //update Player
	        System.out.println("Updating Player with ID: 3");

	        try {
	            Player updated = service.updatePlayer(3, "Vinay",22, "Cricket", "India");
	            System.out.println("Updated Player: " + updated);
	        } catch (PlayerNotFoundException | InvalidPlayerDataException e) {
	            System.out.println(e.getMessage());
	        }

	        //Delete Player
	        System.out.println("Deleting Player with ID: 2");

	        try {
	            service.deletePlayer(2);
	            System.out.println("Player deleted successfully");
	        } catch (PlayerNotFoundException e) {
	            System.out.println(e.getMessage());
	        }

	        //After Modifications
	        System.out.println("Players After All Modifications");
	        System.out.println("--------------------------------");

	        List<Player> finalList = service.getAllPlayers();
	        finalList.forEach(System.out::println);
	    }
	}


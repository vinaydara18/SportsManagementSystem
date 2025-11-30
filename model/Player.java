package com.codegnan.model;

public class Player {
	private int id;
	private String name;
	private int age;
	private String sport;
	private String teamName;
	
	public Player() {
	}

	public Player(int id, String name, int age, String sport, String teamName) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.sport = sport;
		this.teamName = teamName;
	}

	public Player(String name, int age, String sport, String teamName) {
		this.name = name;
		this.age = age;
		this.sport = sport;
		this.teamName = teamName;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getSport() {
		return sport;
	}

	public void setSport(String sport) {
		this.sport = sport;
	}

	public String getTeamName() {
		return teamName;
	}

	public void setTeamName(String teamName) {
		this.teamName = teamName;
	}

	@Override
	public String toString() {
		return "Player{" + "id=" + id + ", name='" + name + '\'' + ", age=" + age + ", sport='" + sport + '\''
				+ ", teamName='" + teamName + '\'' + '}';
	}
}

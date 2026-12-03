package com.sportsnews.service;

import java.util.List;

import com.sportsnews.dto.Player;

public interface PlayerService {
	public List<Player> fetchAllPlayer();
	public List<Player> fetchByName(String name);
	public List<Player> fetchByCountry(String country);	
}

package powerups;

import entities.Entity;
import entities.Player;

public interface PowerUp {
	void Activate(Player character);
	
	void setSpawnRate(int rate);
	
	int getSpawnRate();
	
	Entity create(float x, float y);
}

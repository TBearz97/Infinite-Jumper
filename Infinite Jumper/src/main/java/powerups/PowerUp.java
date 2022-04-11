package powerups;

import entities.Player;

public interface PowerUp {
	void Activate(Player character);
	
	void setSpawnRate(int rate);
	
	int getSpawnRate();
	
	PowerUp create(float x, float y);
}

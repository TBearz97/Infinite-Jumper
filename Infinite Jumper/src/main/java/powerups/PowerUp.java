package powerups;

import entities.Character;
import entities.Entity;

public interface PowerUp {
	void Activate(Character character);
	
	void setSpawnRate(int rate);
	
	int getSpawnRate();
	
	Entity create(float x, float y);
}

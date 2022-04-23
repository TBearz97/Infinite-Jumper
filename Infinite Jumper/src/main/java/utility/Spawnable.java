package utility;

import entities.Entity;

public interface Spawnable {
	
	void setSpawnRate(int rate);
	
	int getSpawnRate();
	
	Entity create(float x, float y);
}

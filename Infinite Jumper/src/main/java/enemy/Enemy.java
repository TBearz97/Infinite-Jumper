package enemy;

import entities.Entity;

public interface Enemy {
	void Attack();
	
	void setSpawnRate(int rate);
	
	int getSpawnRate();
	
	Entity create(float x, float y);
}

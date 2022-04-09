package enemy;

import entities.Entity;
import entities.Player;

public interface Enemy {
	void Attack(Player e);
	
	void setSpawnRate(int rate);
	
	int getSpawnRate();
	
	Entity create(float x, float y);
	
	void Die();
}

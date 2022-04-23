package enemy;

import entities.Player;

public interface Enemy {
	void Attack(Player e);
	
	void Die();
}

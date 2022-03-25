package utility;

import java.util.List;

import entities.Entity;

public class Collision {
	List<Entity> entities;

	public Collision(List<Entity> entities) {
		this.entities = entities;
	}

	public boolean collisionCheck(Entity main, float posX, float posY) {
		for (Entity ent : entities) {
			if (ent == main || !ent.isCollidable()) continue;
			CollisionRect entHitbox = ent.getHitbox(ent.posX(), ent.posY());
			CollisionRect mainHitbox = main.getHitbox(posX, posY);

			if (entHitbox.collidesWith(mainHitbox)) return true;
		}
		return false;
	}

}

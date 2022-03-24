package entities;

import java.util.List;

public class Collision {
	List<Entity> entities;
	
	public Collision(List<Entity> entities) {
		this.entities = entities;
	}

	
	public void add(Entity ent) {
		entities.add(ent);
	}
	
	public void addAll(List<Entity> l) {
		for (Entity entity : l) {
			entities.add(entity);
		}
	}
	
	public boolean collisionCheck(Entity main, float posX, float posY) {

		
		for (Entity ent : entities) {
			if (ent == main) continue;
			CollisionRect entHitbox = ent.getHitbox(ent.posX(), ent.posY());
			CollisionRect mainHitbox = main.getHitbox(posX, posY);
			
			if (entHitbox.collidesWith(mainHitbox)) return true;
		}
		return false;
	}
}

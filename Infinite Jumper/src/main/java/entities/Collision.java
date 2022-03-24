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
			if (!ent.isCollidable()) continue;
			float mainX = posX;
			float mainY = posY;
			float entX = ent.posX() + ent.getWidth()/2;
			float entY = ent.posY() + ent.getHeight()/2;

			if (mainX < entX) mainX += main.getWidth();
			
			float deltaX = Math.abs(mainX-entX);
			float deltaY = Math.abs(mainY-entY);
			
			if (deltaX < ent.getWidth()/2 && deltaY < ent.getHeight()/2) return true;
		}
		return false;
	}
}

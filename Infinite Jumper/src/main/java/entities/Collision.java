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
	
<<<<<<< HEAD
	public boolean collisionCheck(Entity entity, float posX, float posY) {
		for (Platform platform : platforms) {
			if (!platform.isCollidable()) continue;
			
			float entityX = posX;
			float entityY = posY;
			float platformX = platform.posX() + platform.getWidth()/2;
			float platformY = platform.posY() + platform.getHeigth()/2;
=======
	public boolean collisionCheck(Entity main, float posX, float posY) {
		for (Entity ent : entities) {
			if (!ent.isCollidable()) continue;
			float mainX = posX;
			float mainY = posY;
			float entX = ent.posX() + ent.getWidth()/2;
			float entY = ent.posY() + ent.getHeight()/2;
>>>>>>> branch 'master' of git@git.app.uib.no:Torbjorn.Okland/team-5-2.git

			if (mainX < entX) mainX += main.getWidth();
			
			float deltaX = Math.abs(mainX-entX);
			float deltaY = Math.abs(mainY-entY);
			
<<<<<<< HEAD
			if (deltaX < platform.getWidth()/2 && deltaY < platform.getHeigth()/2) return true;
=======
			if (deltaX < ent.getWidth()/2 && deltaY < ent.getHeight()/2) return true;
>>>>>>> branch 'master' of git@git.app.uib.no:Torbjorn.Okland/team-5-2.git
		}
		return false;
	}
}

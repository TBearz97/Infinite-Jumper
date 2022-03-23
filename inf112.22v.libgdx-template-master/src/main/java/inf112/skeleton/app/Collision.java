package inf112.skeleton.app;

import java.util.List;

public class Collision {
	List<Platform> platforms;
	
	public Collision(List<Platform> platforms) {
		this.platforms = platforms;
	}

	
	public void add(Platform platform) {
		platforms.add(platform);
	}
	
	public void addAll(List<Platform> l) {
		for (Platform platform : l) {
			platforms.add(platform);
		}
	}
	
	public boolean collisionCheck(Entity entity, float posX, float posY) {
		for (Platform platform : platforms) {
			if (!platform.isCollidable()) continue;
			
			float entityX = posX;
			float entityY = posY;
			float platformX = platform.posX() + platform.scaleX()/2;
			float platformY = platform.posY() + platform.scaleY()/2;

			if (entityX < platformX) entityX += entity.getWidth();
			
			float deltaX = Math.abs(entityX-platformX);
			float deltaY = Math.abs(entityY-platformY);
			
			if (deltaX < platform.scaleX()/2 && deltaY < platform.scaleY()/2) return true;
		}
		return false;
	}
}

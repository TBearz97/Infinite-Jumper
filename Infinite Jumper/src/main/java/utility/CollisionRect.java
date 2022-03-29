package utility;

import entities.Entity;

public class CollisionRect {

	float x, y;
	int width, height;
	
	public CollisionRect(Entity entity) {
		this.x = entity.posX();
		this.y = entity.posY();
		this.width = entity.getWidth();
		this.height = entity.getHeight();
	}

	public boolean collidesWith (CollisionRect rect) {
		return x < rect.x + rect.width && y < rect.y + rect.height && x + width > rect.x && y + height > rect.y;
	}
}


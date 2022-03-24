package entities;

public enum EntityType {
	
	BUG(14,32,20),
	Coin(20,20, 0),
	Character(16, 32 ,40),
	Platform(64, 16, 0);

	private int width, height;
	private float weight;
	
	private EntityType(int width, int height, float weight) {
		this.width = width;
		this.height = height;
		this.weight = weight;
	}


	public int getWidth() {
		return width;
	}

	public void setWidth(int width) {
		this.width = width;
	}

	public int getHeight() {
		return height;
	}

	public void setHeight(int height) {
		this.height = height;
	}

	public float getWeight() {
		return weight;
	}

	public void setWeight(float weight) {
		this.weight = weight;
	}

}

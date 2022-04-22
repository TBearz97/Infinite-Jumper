package entities;

public enum EntityType {

	Bug(16,16,20),
	Coin(20,20, 0),
	Character(12, 32 ,40),
	Flying(16,16,20),
	Platform(64, 16, 0),
	MultiplayerRespawn(20, 20, 0),
	SpawnPlatform(20,20,0),
	Rage (20,20,0),
	Rock(16,15,20);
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

	public int getHeight() {
		return height;
	}

	public float getWeight() {
		return weight;
	}
}

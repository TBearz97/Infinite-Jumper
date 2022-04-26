package entities;

public enum EntityType {

	TrackingBug(16,16,20, 0.1f),
	Coin(20,20, 0, 0.1f),
	Character(12, 32 ,40, 0.15f),
	FlyingBug(16,16,20, 0.1f),
	Platform(64, 16, 0, 0.1f),
	MultiplayerRespawn(20, 20, 0, 0.1f),
	SpawnPlatform(20,20,0, 0.15f),
	Rage (20,20,0, 0.15f),
	Rock(16,15,20, 0.1f);
	private int width, height;
	private float weight, timeInterval;

	/**
	 * Abstraction of some basic entity values to simplify the entity class and it's constructor
	 * @param width
	 * @param height
	 * @param weight
	 * @param timeInterval
	 */
	private EntityType(int width, int height, float weight, float timeInterval) {
		this.width = width;
		this.height = height;
		this.weight = weight;
		this.timeInterval = timeInterval;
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
	
	public float getTimeInterval() {
		return timeInterval;
	}
}

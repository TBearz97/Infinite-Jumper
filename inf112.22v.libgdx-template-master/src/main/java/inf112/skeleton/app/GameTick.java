package inf112.skeleton.app;

import com.badlogic.gdx.Gdx;

public class GameTick {
	private float physicsTime = 0.0f;
	private int refreshRate = Gdx.graphics.getDisplayMode().refreshRate;
	private float physicsTimeStep = 1.0f / refreshRate;
	
	public boolean tickConcluded(float deltaTime) {
		physicsTime += deltaTime;
			if (physicsTime >= 0.0f) {
				physicsTime -= physicsTimeStep;
				return true;
			}
			return false;
	}
	
	public float adjustForRefreshRate(float gravity) {
		if (refreshRate == 60) return gravity;
		float adjustmentFactor = refreshRate / 60.0f;
		return gravity * adjustmentFactor;
	}
	
	public float getPhysicsTimeStep() {
		return physicsTimeStep;
	}
}

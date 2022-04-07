package powerups;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import entities.Character;
import entities.Entity;
import entities.EntityType;
import map.GameMap;
import utility.AnimationHandler;

public class MultiplayerRespawn extends Entity implements PowerUp{
	private AnimationHandler animationHandler;

	public MultiplayerRespawn(float x, float y, GameMap map) {
		super(x, y, EntityType.Coin, map);
        collidable = false;
		animationHandler = new AnimationHandler(this, 0.1f);
	}
	
	 @Override
	public void render(SpriteBatch batch) {
    	animationHandler.updateAnimation();
    	super.render(batch);
    }


	@Override
	public void Activate(Character character) {
			map.getOtherPlayer(character.PlayerID).setPos(character.posX(), character.posY() + 50);
	}

	@Override
	public void setSpawnRate(int rate) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public int getSpawnRate() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public Entity create(float x, float y) {
		return new MultiplayerRespawn(x - this.getWidth()/2, y, map);
	}

	

}

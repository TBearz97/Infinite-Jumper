package powerups;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import entities.Character;
import entities.Entity;
import entities.EntityType;
import map.GameMap;
import utility.AnimationHandler;

public class MultiPlayerRespawn extends Entity implements PowerUp{
	private AnimationHandler animationHandler;

	public MultiPlayerRespawn(float x, float y, GameMap map) {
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

}

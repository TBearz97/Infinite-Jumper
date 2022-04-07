package powerups;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import entities.Entity;
import entities.EntityType;
import entities.Player;
import map.GameMap;
import utility.AnimationHandler;

public class MultiplayerRespawn extends Entity implements PowerUp{
	private AnimationHandler animationHandler;

	public MultiplayerRespawn(float x, float y, GameMap map) {
		super(x, y, EntityType.Respawn, map);
        collidable = false;
		animationHandler = new AnimationHandler(this, 0.1f);
	}
	
	 @Override
	public void render(SpriteBatch batch) {
    	animationHandler.updateAnimation();
		batch.draw(sprite, posX(), posY(), 20, 20);
    }


	@Override
	public void Activate(Player character) {
			map.getOtherPlayer(character.PlayerID).setPos(character.posX(), character.posY() + 50);
			map.playerStatus.replace(map.getOtherPlayer(character.PlayerID), false, true);
			map.getOtherPlayer(character.PlayerID).Live();
			map.spawnables.remove(map.multRes);
			for (Entity ent : map.entities) {
				if (ent instanceof MultiplayerRespawn) {
					map.removeEntity(ent);
				}
			}
			map.removeEntity(this);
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

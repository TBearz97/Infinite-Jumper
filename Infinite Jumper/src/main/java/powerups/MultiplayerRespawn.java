package powerups;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import entities.Entity;
import entities.EntityType;
import entities.Player;
import map.GameMap;
import utility.AnimationHandler;
import utility.Spawnable;

public class MultiplayerRespawn extends Entity implements PowerUp, Spawnable{

	private int spawnRate = 15;

	public MultiplayerRespawn(float x, float y, GameMap map) {
		super(x, y, EntityType.MultiplayerRespawn, map);
        collidable = false;
	}
	


	@Override
	public void Activate(Player character) {
			map.getOtherPlayer(character.PlayerID).setPos(character.posX(), character.posY() + 50);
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
		this.spawnRate  = rate;
	}

	@Override
	public int getSpawnRate() {
		return spawnRate;
	}

	@Override
	public Entity create(float x, float y) {
		return new MultiplayerRespawn(x - this.getWidth()/2, y, map);
	}

	

}

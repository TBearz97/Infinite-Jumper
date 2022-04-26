package powerups;

import entities.Entity;
import entities.EntityType;
import entities.Player;
import map.GameMap;
import utility.Spawnable;

public class MultiplayerRespawn extends Entity implements PowerUp, Spawnable{

	private int spawnRate = 10;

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

			map.getOtherPlayer(character.PlayerID).rageTime = 0f;
			map.getOtherPlayer(character.PlayerID).setRage(true);
			map.getOtherPlayer(character.PlayerID).maxRageTime = 5 * character.getInventory().get(this.getType());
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

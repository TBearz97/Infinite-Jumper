package entities;


import com.badlogic.gdx.graphics.Texture;

import map.GameMap;

/*
    Gold Coin
 */

public class GoldCoin extends Entity{

    public GoldCoin(float x, float y, GameMap map) {
        super(x, y, EntityType.Coin, map);
        setImage(new Texture("res/Plain-Game-Gold-Coin-PNG-File.png"));
    }

}

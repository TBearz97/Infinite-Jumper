package entities;


import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import entities.Entity.STATE;
import map.GameMap;

/*
    Gold Coin
 */

public class GoldCoin extends Entity{
	private AnimationHandler animationHandler;
	private HashMap<STATE, Queue<Texture>> animationStates = new HashMap<>();

    public GoldCoin(float x, float y, GameMap map) {
        super(x, y, EntityType.Coin, map);
        setImage(new Texture("res/Coin0.png"));
		setUpAnimationHandling();
		animationHandler = new AnimationHandler(this, animationStates, 0.1f);
    }
    
    @Override
	public void render(SpriteBatch batch) {
    	animationHandler.updateAnimation();
    	super.render(batch);
	}
    
    
	private void setUpAnimationHandling() {
		Queue<Texture> rotate = new LinkedList<>();
		rotate.add(new Texture("res/Coin0.png"));
		rotate.add(new Texture("res/Coin1.png"));
		rotate.add(new Texture("res/Coin2.png"));
		rotate.add(new Texture("res/Coin3.png"));
		rotate.add(new Texture("res/Coin4.png"));
		rotate.add(new Texture("res/Coin5.png"));
		animationStates.put(STATE.STATIC, rotate);
	}
}

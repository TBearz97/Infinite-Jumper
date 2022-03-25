package entities;


import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import map.GameMap;
import utility.AnimationHandler;

/*
    Gold Coin
 */

public class GoldCoin extends Entity{
	private AnimationHandler animationHandler;
	private HashMap<STATE, Queue<Sprite>> animationStates = new HashMap<>();

    public GoldCoin(float x, float y, GameMap map) {
        super(x, y, EntityType.Coin, map);
		setUpAnimationHandling();
		animationHandler = new AnimationHandler(this, animationStates, 0.1f);
    }
    
    @Override
	public void render(SpriteBatch batch) {
    	animationHandler.updateAnimation();
    	super.render(batch);
	}
    
    
	private void setUpAnimationHandling() {
		Queue<Sprite> rotate = new LinkedList<>();
		rotate.add(new Sprite(new Texture("res/Coin/Coin0.png")));
		rotate.add(new Sprite(new Texture("res/Coin/Coin1.png")));
		rotate.add(new Sprite(new Texture("res/Coin/Coin2.png")));
		rotate.add(new Sprite(new Texture("res/Coin/Coin3.png")));
		rotate.add(new Sprite(new Texture("res/Coin/Coin4.png")));
		rotate.add(new Sprite(new Texture("res/Coin/Coin5.png")));
		animationStates.put(STATE.STATIC, rotate);
		setSprite(rotate.peek());
	}
}

package inf112.skeleton.app;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;

public class PlatformerGame  extends ApplicationAdapter{
	
	SpriteBatch batch;
	Texture img;
	OrthographicCamera cam;
	
	GameMap gameMap;
	
	@Override
	public void create() {
		batch = new SpriteBatch();
		img = new Texture("character.png");
		
		cam = new OrthographicCamera();
		cam.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
		cam.update();
		
		gameMap = new TiledGameMap();
	}
	
	@Override
	public void render() {
		// Renders the area that is out of bounds to red
		Gdx.gl.glClearColor(1, 0, 0, 1);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
		
		//checks to see if you are holding down mouse click and allows you to drag the map around
		if (Gdx.input.isTouched()) {
			cam.translate(-Gdx.input.getDeltaX(), Gdx.input.getDeltaY());
			cam.update();
		}
		
		
		//checks to see if you have clicked an object on the map and tells you what you clicked. The sky is on a different layer and will not register any clicks
		if (Gdx.input.justTouched()) {
			Vector3 pos = cam.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));
			TileType type = gameMap.getTileByLocation(1, pos.x, pos.y);
			
			if (type != null) {
				System.out.println("You clicked on tile with id " + type.getId() + " " + type.getName() + " " + type.isCollidable());
			}
		}
		
		//renders the map
		gameMap.render(cam);
	}
	
	
	@Override
	public void dispose () {
		batch.dispose();
		img.dispose();
	}
}

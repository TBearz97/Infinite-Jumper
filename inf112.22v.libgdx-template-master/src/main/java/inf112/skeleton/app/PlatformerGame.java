package inf112.skeleton.app;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;

public class PlatformerGame  extends ApplicationAdapter{
	
	SpriteBatch batch;
	OrthographicCamera cam;

	
	GameMap gameMap;
	
	float deltaX, deltaY;
	
	@Override
	public void create() {
		batch = new SpriteBatch();
		float w = Gdx.graphics.getWidth();
		float h = Gdx.graphics.getHeight();
		

		
		cam = new OrthographicCamera();
		cam.setToOrtho(false,w,h);
		cam.update();
		
		gameMap = new TiledGameMap();
	}
	
	@Override
	public void render() {
		// Renders the area that is out of bounds to red
		Gdx.gl.glClearColor(1, 0, 0, 1);
		Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
		if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
			cam.translate(- Gdx.graphics.getDeltaTime() * Character.SPEED, deltaY);
			cam.update();
		}else if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
			cam.translate( Gdx.graphics.getDeltaTime() * Character.SPEED, deltaY);
			cam.update();
		}

		//renders the map
		cam.update();
		gameMap.update(Gdx.graphics.getDeltaTime());
		gameMap.render(cam,batch);
	}
	
	
	@Override
	public void dispose () {
		batch.dispose();
		gameMap.dispose();

	}
}


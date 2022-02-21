package inf112.skeleton.app;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;

public class PlatformerGame implements Screen{
	
	SpriteBatch batch;
	OrthographicCamera cam;
	Game game;
	
	GameMap gameMap;
	
	float deltaX, deltaY;
	
	
	public  PlatformerGame(Game game) {
		this.game = game;
		batch = new SpriteBatch();
		float w = Gdx.graphics.getWidth();
		float h = Gdx.graphics.getHeight();
		

		
		cam = new OrthographicCamera();
		cam.setToOrtho(false,w,h);
		cam.update();
		
		gameMap = new TiledGameMap();
	}
	
	
	
	
	@Override
	public void dispose () {
		batch.dispose();
		gameMap.dispose();

	}



	@Override
	public void show() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void render(float delta) {
		Gdx.gl.glClearColor(1, 0, 0, 1);
		Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
		//If key LEFT is pressed camera moves to the left
		if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
			cam.translate(- Gdx.graphics.getDeltaTime() * Character.SPEED, deltaY);
			cam.update();
		}else if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) { //If key Right is pressed camera moves to the Right
			cam.translate( Gdx.graphics.getDeltaTime() * Character.SPEED, deltaY);
			cam.update();
		}

		//renders the map
		cam.update();
		gameMap.update(Gdx.graphics.getDeltaTime());
		gameMap.render(cam,batch);
		
	}

	@Override
	public void resize(int width, int height) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void pause() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void resume() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void hide() {
		// TODO Auto-generated method stub
		
	}
}


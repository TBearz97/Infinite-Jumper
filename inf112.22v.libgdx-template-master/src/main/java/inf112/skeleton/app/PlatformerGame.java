package inf112.skeleton.app;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Graphics.Monitor;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationBase;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class PlatformerGame implements Screen{
	
	SpriteBatch batch;
	OrthographicCamera cam;
	Game game;
	int newSpawn = 100;
	GameMap gameMap;
	Texture test = new Texture("res/greenslime_down_2.png");
	
	float deltaX, deltaY;
	
	
	public  PlatformerGame(Game game) {
		this.game = game;
		batch = new SpriteBatch();
		float w = Gdx.graphics.getWidth();
		float h = Gdx.graphics.getHeight();
		
		cam = new OrthographicCamera();
		cam.setToOrtho(false,w,h);
		
		cam.position.x= 250;
		cam.position.y= 250;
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
		
		
		//renders the map
		cam.update();
		cam.position.y = cam.position.y + 0.2f;
		System.out.println("Position: " + cam.position.y);
		if (cam.position.y > newSpawn) {
			batch.begin();
			batch.draw(test, cam.position.x, cam.position.y, 50, 50);
			batch.end();
			newSpawn += 100;
			System.out.println("New Spawn: " + newSpawn);
		}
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


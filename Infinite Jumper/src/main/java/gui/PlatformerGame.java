package gui;

import com.badlogic.gdx.Game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import map.GameMap;
import map.TiledGameMap;

public class PlatformerGame implements Screen{

	SpriteBatch batch;
	OrthographicCamera cam;
	Game game;
	GameMap gameMap;
	private Viewport viewport;
	float cameraSpeed = 0.4f;
	float maxSpeed = 1.2f;
	private HUD hud;
	private boolean paused = false;
	



	public  PlatformerGame(Game game) {
		this.game = game;
		batch = new SpriteBatch();
		float w = Gdx.graphics.getWidth();
		float h = Gdx.graphics.getHeight();
		
		hud = new HUD(batch);
		
		cam = new OrthographicCamera();
		cam.setToOrtho(false,w,h);
        viewport = new FitViewport(500, 500, cam);
		cam.position.x= 250;
		cam.position.y= 250;
		cam.update();


		gameMap = new TiledGameMap(hud);
		D2game.ingamemusic.play();

		
	}




	@Override
	public void dispose () {
		batch.dispose();
		gameMap.dispose();
	}

	@Override
	public void show() {}

  
	@Override
	public void render(float delta) {
		Gdx.gl.glClearColor(0, 0, 0, 1);
		Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);


		if (hud.getScore() > 250 && hud.getScore() < 600){
			D2game.ingamemusic.stop();
			D2game.ingamemusic2.play();
		}else if(hud.getScore() > 600){
			D2game.ingamemusic2.stop();
			D2game.ingamemusic3.play();

		}
		
		hud.update(delta);

		//renders the map
		cam.update();
		if (cameraSpeed < maxSpeed) {
			cameraSpeed = 0.4f + hud.getScore()/1000f;
			cam.position.y += cameraSpeed;
		} else
			cam.position.y += maxSpeed;
		gameMap.update(delta);
		gameMap.render(cam,batch);
		
		if(Gdx.input.isKeyPressed(Keys.ESCAPE)) {
			Gdx.app.exit();
		}
	
		
		hud.stage.getViewport().apply();
		batch.setProjectionMatrix(hud.stage.getCamera().combined);
		hud.stage.draw();
		viewport.apply();
		batch.setProjectionMatrix(viewport.getCamera().combined);
		
		
		if(GameMap.restart) {
			restart();
			GameMap.restart = false;
		}
		
        
		if(Gdx.input.isKeyJustPressed(Keys.P)){
			if(paused) {
				Gdx.graphics.setContinuousRendering(true);
				paused = false;
			
			}
			else if(!paused) {
				pause();
			}
			
		}
		
		}


	public void restart() {
		D2game.deathSound.play();
		D2game.ingamemusic.stop();
		D2game.ingamemusic2.stop();
		D2game.ingamemusic3.stop();
		Gdx.graphics.setContinuousRendering(false);
		if(Gdx.input.isKeyJustPressed(Keys.R)) {
			Gdx.graphics.setContinuousRendering(true);
			game.setScreen(new PlatformerGame(game)); 
			
		}
		
		D2game.ingamemusic.play();
	}



	@Override
	public void resize(int width, int height) {
		hud.stage.getViewport().update(width, height);
		viewport.update(width,height);
		

	}

	@Override
	public void pause() {
		Gdx.graphics.setContinuousRendering(false);
		paused = true;
	}

	@Override
	public void resume() {}

	@Override
	public void hide() {}
	
	
	
	
}


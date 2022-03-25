package gui;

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
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import entities.PlayableCharacter;
import map.GameMap;
import map.TiledGameMap;

public class PlatformerGame implements Screen{
	
	SpriteBatch batch;
	OrthographicCamera cam;
	Game game;
	int newSpawn = 100;
	GameMap gameMap;
	Texture test = new Texture("res/greenslime_down_2.png");
	int score = 0;
	float deltaX, deltaY;
	int scoreplacement = 475;
	float timeState=0f;
	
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

	public void addScore(int score) {
		this.score+=score;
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
		
		String yourScore = "score:";
	    BitmapFont yourBitmapFontName = new BitmapFont();
		
		//renders the map
		cam.update();
		cam.position.y = cam.position.y + 0.2f;
		
		gameMap.update(Gdx.graphics.getDeltaTime());
		gameMap.render(cam,batch);
		//adds to score as game is played
		
		
		yourScore = "score: " + score;
		batch.begin(); 
		yourBitmapFontName.setColor(1.0f, 1.0f, 1.0f, 1.0f);
		yourBitmapFontName.draw(batch, yourScore, 400, cam.position.y + 225); 
		batch.end();
		
		addScore(1);
		if(GameMap.dead) {
			restart();
			GameMap.dead = false;
		}
		
		}
	
	
	public void restart() {
		game.setScreen(new PlatformerGame(game));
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


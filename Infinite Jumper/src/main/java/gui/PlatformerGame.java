package gui;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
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
	public static int score = 0;
	float deltaX, deltaY;
	int scoreplacement = 475;
	float cameraSpeed = 0.4f;
	float maxSpeed = 1.2f;
	float timeState=0f;
	private Sound sound;
	private HUD hud;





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

	public static void addScore(int scor) {
		score+=scor;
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
		if (hud.getScore() > 250 && hud.getScore() < 600){
			D2game.ingamemusic.stop();
			D2game.ingamemusic2.play();
		}else if(hud.getScore() > 600){
			D2game.ingamemusic2.stop();
			D2game.ingamemusic3.play();

		}


		hud.update(Gdx.graphics.getDeltaTime());
		

	    BitmapFont yourBitmapFontName = new BitmapFont();

		//renders the map
		cam.update();
		if (cameraSpeed < maxSpeed) {
			cameraSpeed = 0.4f + hud.getScore()/1000f;
			cam.position.y += cameraSpeed;
		} else
			cam.position.y += maxSpeed;



		gameMap.update(Gdx.graphics.getDeltaTime());
		gameMap.render(cam,batch);
		//adds to score as game is played

		
		yourScore = "score: " + score;



		
		batch.begin();
 
		
		
		//viewport.update(1500, 1000);
		batch.setProjectionMatrix(hud.stage.getCamera().combined);
		batch.end();
		
		hud.stage.draw();
		//timeState+=Gdx.graphics.getDeltaTime();
		//if(timeState>=1f){
		// 1 second just passed
		//   timeState=0f; // reset our timer
		//    addScore(1); // call the function that you want
		//}
		
		if(GameMap.restart) {
			restart();
			GameMap.restart = false;
		}
		
		}


	public void restart() {
		D2game.deathSound.play();
		game.setScreen(new PlatformerGame(game));
		D2game.ingamemusic.stop();
		D2game.ingamemusic2.stop();
		D2game.ingamemusic3.stop();
		D2game.ingamemusic.play();

		score = 0;

	}



	@Override
	public void resize(int width, int height) {
		viewport.update(width,height);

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


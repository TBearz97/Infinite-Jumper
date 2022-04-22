package gui;


import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.Scaling;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.ScalingViewport;


public class GUI extends ScalingViewport implements Screen {
	public static final int PLAY_BUTTON_WIDTH = 300;
	public static final int PLAY_BUTTON_HEIGHT = 120;
	public static final int EXIT_BUTTON_WIDTH = 300;
	public static final int EXIT_BUTTON_HEIGHT = 120;
	public static final int TWO_PLAYER_BUTTON_HEIGHT = 120;
	public static final int TWO_PLAYER_BUTTON_WIDTH = 300;
	public static boolean MultiPlayer = false;
	public static final int PLAY_BUTTON_Y = 230;
	public static final int EXIT_BUTTON_Y = 100;
	public static final int TWO_PLAYER_BUTTON_y = 360;


	private D2game game;

	Texture exitButtonActive;
	Texture exitButtonInactive;
	Texture playButtonActive;
	Texture playButtonInactive;
	Texture twoPlayerButton;
	Texture twoPlayerButtonInactive;
	Texture background = new Texture("InfiniteMap/Background.png");

	public GUI(float worldWidth, float worldHeight, D2game game) {
		super(Scaling.fit, worldWidth, worldHeight);
		this.game = game;
		
		//PLAY_BUTTON_HEIGHT = Gdx.graphics.getHeight();
		
		//sets Texture as new png
		playButtonActive = new Texture("menu/singleplayer2.png");
		playButtonInactive = new Texture("menu/singleplayer.png");
		exitButtonActive = new Texture("menu/quit2.png");
		exitButtonInactive = new Texture("menu/quit.png");
		twoPlayerButton = new Texture("menu/multiplayer2.png");
		twoPlayerButtonInactive = new Texture("menu/multiplayer.png");
		

	}


	
		
	@Override
	public void show() {}

	@Override
	public void render(float delta) {
		Gdx.gl.glClearColor(1, 1, 1, 1); //Sets color
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
		
		game.batch.begin();
		game.batch.draw(background, 0, 0);

		int x = 500 / 2 - PLAY_BUTTON_WIDTH / 2;
		if(Gdx.input.getX() < x + PLAY_BUTTON_WIDTH && Gdx.input.getX() > x && 500 - Gdx.input.getY() < PLAY_BUTTON_Y + PLAY_BUTTON_HEIGHT && 500 - Gdx.input.getY() > PLAY_BUTTON_Y) { // finds area where play button is
			game.batch.draw(playButtonActive, x, PLAY_BUTTON_Y, PLAY_BUTTON_WIDTH, PLAY_BUTTON_HEIGHT);// if mouse is over play button change to active play button
			if (Gdx.input.isTouched()) {
				long id = D2game.GUIclick.play();
				D2game.GUIclick.setLooping(id, false);
				game.setScreen(new PlatformerGame(game)); // if play button is clicked start new screen platformergame
			}
		}
		else {
			game.batch.draw(playButtonInactive, x, PLAY_BUTTON_Y, PLAY_BUTTON_WIDTH, PLAY_BUTTON_HEIGHT); // else show inactive start button
		}

		x = 500 / 2 - EXIT_BUTTON_WIDTH / 2;
		if(Gdx.input.getX() < x + EXIT_BUTTON_WIDTH && Gdx.input.getX() > x && 500 - Gdx.input.getY() < EXIT_BUTTON_Y + EXIT_BUTTON_HEIGHT && 500 - Gdx.input.getY() > EXIT_BUTTON_Y) { // finds area where exit button is


			game.batch.draw(exitButtonActive, x, EXIT_BUTTON_Y, EXIT_BUTTON_WIDTH, EXIT_BUTTON_HEIGHT); // if mouse is there draw active exit button
			if (Gdx.input.isTouched()) { // if pressed exit game
				D2game.GUIclick.play();
				Gdx.app.exit();
			}
		}
		else {
			D2game.menuMusic.stop();
			game.batch.draw(exitButtonInactive, x, EXIT_BUTTON_Y, EXIT_BUTTON_WIDTH, EXIT_BUTTON_HEIGHT); // else draw inactive exit button
		}

		x = 500 / 2 - TWO_PLAYER_BUTTON_WIDTH / 2;
		if(Gdx.input.getX() < x + TWO_PLAYER_BUTTON_WIDTH && Gdx.input.getX() > x && 500 - Gdx.input.getY() < TWO_PLAYER_BUTTON_y + TWO_PLAYER_BUTTON_HEIGHT && 500 - Gdx.input.getY() > TWO_PLAYER_BUTTON_y) {
			game.batch.draw(twoPlayerButton, x, TWO_PLAYER_BUTTON_y, TWO_PLAYER_BUTTON_WIDTH, TWO_PLAYER_BUTTON_HEIGHT);
			if (Gdx.input.isTouched()) { // if pressed exit game
				MultiPlayer = true;
				long id = D2game.GUIclick.play();
				D2game.GUIclick.setLooping(id, false);
				game.setScreen(new PlatformerGame(game));
			}
		}
			else{
				game.batch.draw(twoPlayerButtonInactive, x, TWO_PLAYER_BUTTON_y, TWO_PLAYER_BUTTON_WIDTH, TWO_PLAYER_BUTTON_HEIGHT); // else draw inactive exit button

			}


		game.batch.end();

	}

	@Override
	public void resize(int width, int height) {}
    
	@Override
	public void pause() {}

	@Override
	public void resume() {}

	@Override
	public void hide() {}

	@Override
	public void dispose() {}

}
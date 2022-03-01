package inf112.skeleton.app;


import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL30;
import com.badlogic.gdx.graphics.Texture;


public class GUI implements Screen{
	public static final int PLAY_BUTTON_WIDTH = 250;
	public static final int PLAY_BUTTON_HEIGHT = 120;
	public static final int EXIT_BUTTON_WIDTH = 300;
	public static final int EXIT_BUTTON_HEIGHT = 120;
	public static final int PLAY_BUTTON_Y = 230;
	public static final int EXIT_BUTTON_Y = 100;
	public static boolean MultiPlayer = false;



	private D2game game;
	
	Texture exitButtonActive;
	Texture exitButtonInactive;
	Texture playButtonActive;
	Texture playButtonInactive;
	
	public GUI(D2game game) {
		this.game = game;
		//sets Texture as new png
		playButtonActive = new Texture("start.png");
		playButtonInactive = new Texture("startIna.png");
		exitButtonActive = new Texture("ExitAct.png");
		exitButtonInactive = new Texture("ExitIna.png");	
	}
	

	@Override
	public void show() {}

	@Override
	public void render(float delta) {
		Gdx.gl.glClearColor(1, 1, 1, 1); //Sets color
        Gdx.gl.glClear(GL30.GL_COLOR_BUFFER_BIT);
		game.batch.begin(); 
		
		
		int x = 500 / 2 - PLAY_BUTTON_WIDTH / 2;
		if(Gdx.input.getX() < x + PLAY_BUTTON_WIDTH && Gdx.input.getX() > x && 500 - Gdx.input.getY() < PLAY_BUTTON_Y + PLAY_BUTTON_HEIGHT && 500 - Gdx.input.getY() > PLAY_BUTTON_Y) { // finds area where play button is
			game.batch.draw(playButtonActive, x, PLAY_BUTTON_Y, PLAY_BUTTON_WIDTH, PLAY_BUTTON_HEIGHT);// if mouse is over play button change to active play button
			if (Gdx.input.isTouched()) {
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
				Gdx.app.exit();
			}
		}
		else {
		game.batch.draw(exitButtonInactive, x, EXIT_BUTTON_Y, EXIT_BUTTON_WIDTH, EXIT_BUTTON_HEIGHT); // else draw inactive exit button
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

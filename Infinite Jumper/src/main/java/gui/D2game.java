package gui;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class D2game extends Game{
    public SpriteBatch batch;
	public static Music ingamemusic;
	public static Music menuMusic;
	public static Sound GUIclick;

	@Override
	public void create() {

		batch = new SpriteBatch();
		this.setScreen(new GUI(this)); //Sets new screen to GUI
		ingamemusic = Gdx.audio.newMusic(Gdx.files.internal("src/main/resources/Music/file_example_OOG_1MG.ogg"));
		menuMusic = Gdx.audio.newMusic(Gdx.files.internal("src/main/resources/Music/file_example_OOG_1MG.ogg"));
		GUIclick = Gdx.audio.newSound(Gdx.files.internal("src/main/resources/Music/mixkit-arcade-game-jump-coin-216.wav"));
		ingamemusic.setLooping(true);
		ingamemusic.setVolume(1.0f);

	}

}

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
	public static Sound jumpSound;
	public static Sound deathSound;
	public static Sound coinSound;

	@Override
	public void create() {

		batch = new SpriteBatch();
		this.setScreen(new GUI(500, 500, this)); //Sets new screen to GUI
		ingamemusic = Gdx.audio.newMusic(Gdx.files.internal("src/main/resources/Music/file_example_OOG_1MG.ogg"));
		menuMusic = Gdx.audio.newMusic(Gdx.files.internal("src/main/resources/Music/file_example_OOG_1MG.ogg"));
		coinSound = Gdx.audio.newSound(Gdx.files.internal("src/main/resources/Music/coin.wav"));
		GUIclick = Gdx.audio.newSound(Gdx.files.internal("src/main/resources/Music/coin.wav"));
		jumpSound = Gdx.audio.newSound(Gdx.files.internal("src/main/resources/Music/jump.wav"));
		deathSound = Gdx.audio.newSound(Gdx.files.internal("src/main/resources/Music/death.wav"));

		ingamemusic.setLooping(true);
		ingamemusic.setVolume(1.0f);

	}

}

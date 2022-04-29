package gui;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class D2game extends Game{
    public SpriteBatch batch;
	public static Music ingamemusic;
	public static Music ingamemusic2;
	public static Music ingamemusic3;
	public static Sound GUIclick;
	public static Sound jumpSound;
	public static Sound deathSound;
	public static Sound coinSound;

	@Override
	public void create() {

		batch = new SpriteBatch();
		this.setScreen(new GUI(500, 500, this)); //Sets new screen to GUI
		ingamemusic2 = Gdx.audio.newMusic(Gdx.files.internal("Music/mixkit-sports-rock-78.mp3"));
		ingamemusic = Gdx.audio.newMusic(Gdx.files.internal("Music/mixkit-need-for-speed-369.mp3"));
		ingamemusic3 = Gdx.audio.newMusic(Gdx.files.internal("Music/daredevil.mp3"));
		coinSound = Gdx.audio.newSound(Gdx.files.internal("Music/coin.wav"));
		GUIclick = Gdx.audio.newSound(Gdx.files.internal("Music/GUILCick.wav"));
		jumpSound = Gdx.audio.newSound(Gdx.files.internal("Music/jump.wav"));
		deathSound = Gdx.audio.newSound(Gdx.files.internal("Music/death.wav"));

		ingamemusic.setLooping(true);
		ingamemusic2.setLooping(true);
		ingamemusic3.setLooping(true);
		ingamemusic.setVolume(1.0f);

	}

}




package inf112.skeleton.app;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Character implements ApplicationListener{
float characterSpeed = 50.0f;
float characterX;
float characterY;
private Texture characterTexture;
private Sprite characterSprite;
private SpriteBatch batch;

	@Override
	public void create() {
		batch = new SpriteBatch();
        FileHandle characterPNG = Gdx.files.internal("character.png");
        characterTexture = new Texture(characterPNG);
        characterSprite = new Sprite(characterTexture);
        characterX = 0;
        characterY = 0;
		
	}

	@Override
	public void resize(int width, int height) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void render() {
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
		if (Gdx.input.isKeyPressed(Keys.LEFT) || Gdx.input.isKeyPressed(Keys.A)) 
			characterX -= Gdx.graphics.getDeltaTime() * characterSpeed;
		if (Gdx.input.isKeyPressed(Keys.RIGHT) || Gdx.input.isKeyPressed(Keys.D))
			characterX += Gdx.graphics.getDeltaTime() * characterSpeed;
		
		
		batch.begin();
		batch.draw(characterSprite, (int) characterX, (int) characterY);
		batch.end();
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
	public void dispose() {
		// TODO Auto-generated method stub
		
	}

}

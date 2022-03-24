package entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

<<<<<<< HEAD
public class Platform {
	private Texture img = new Texture("res/InfiniteMap/platform.png");
	private float posX, posY;
	private float width = 64;
	private float height = 16;
	private boolean collidable = true;
=======
import map.GameMap;

public class Platform extends Entity {
	private int mod;
	private int id;
	private String name;
>>>>>>> branch 'master' of git@git.app.uib.no:Torbjorn.Okland/team-5-2.git
	
<<<<<<< HEAD
	public Platform(float x, float y){
		this.posX = x;
		this.posY = y;
=======
	public Platform(float x, float y, int mod, GameMap map){
		super(x, y, EntityType.Platform, map);
		setImage(new Texture("res/InfiniteMap/platform.png"));
		pos.x = x;
		pos.y = y;
		this.mod = mod;
		this.id = 2;
		this.collidable = true;
		this.name = "Platform";
	}

	public int getId() {
		return id;
	}
	
	public String getName() {
		return name;
>>>>>>> branch 'master' of git@git.app.uib.no:Torbjorn.Okland/team-5-2.git
	}
	
<<<<<<< HEAD
	public float posY() {
		return posY;
	}
	
	public float posX() {
		return posX;
	}
	
	public float getWidth() {
		return width;
	}
	
	public float getHeigth() {
		return height;
	}
	
=======
>>>>>>> branch 'master' of git@git.app.uib.no:Torbjorn.Okland/team-5-2.git
	public void setposY(float y) {
<<<<<<< HEAD
		posY = y;
=======
		pos.y = y + mod;
>>>>>>> branch 'master' of git@git.app.uib.no:Torbjorn.Okland/team-5-2.git
	}
<<<<<<< HEAD
	
	public void draw(SpriteBatch batch) {
		batch.draw(img, posX, posY, width, height);
	}

	public boolean isCollidable() {
		return collidable ;
	}
	
	public void destroy() {
		
=======

	@Override
	public void render(SpriteBatch batch) {
		batch.draw(image, posX(), posY(), getWidth(), getHeight());
	}

	@Override
	public void updateAnimation() {
		// TODO Auto-generated method stub
>>>>>>> branch 'master' of git@git.app.uib.no:Torbjorn.Okland/team-5-2.git
	}
}

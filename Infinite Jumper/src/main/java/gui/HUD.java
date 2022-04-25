package gui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.SpriteDrawable;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import entities.Entity;
import entities.EntityType;
import entities.Player;
import utility.AnimationHandler;

public class HUD implements Disposable{
	
	public Stage stage;
	private Viewport viewport;
	private AnimationHandler emptyInvAnim = new AnimationHandler(EntityType.Character);
	private AnimationHandler firstInvAnim;
	private AnimationHandler secondInvAnim;
	private Player player1;
	private Player player2;
	private Entity firstInvEnt;
	
	private static Integer Score;
	private static Integer firstInvAmount;
	private static Label scoreLabel;
	private static Label firstInvAmountLabel;
	private static Image firstInv;
	private static Image secondInv;
	float timeState=0f;
	
	
	public HUD(SpriteBatch sb) {
		Score = 0;
		viewport = new FitViewport(500, 500, new OrthographicCamera());
		stage = new Stage(viewport, sb);
		
		emptyInvAnim.updateAnimation();
//		secondInvAnim =
		
		firstInv = new Image(new SpriteDrawable(emptyInvAnim.getSprite()));
		
		firstInvAmountLabel = new Label(String.format("%02d", firstInvAmount), new Label.LabelStyle(new BitmapFont(), Color.WHITE));
		scoreLabel = new Label(String.format("%06d", Score), new Label.LabelStyle(new BitmapFont(), Color.WHITE));
		
		Table table = new Table();
		table.top().right();
		table.row();
	    table.setFillParent(true);
	    table.add(scoreLabel).expandX();
	    table.add(firstInv);
	    table.add(firstInvAmountLabel);
	    
	    stage.addActor(table);
	}
	
	@Override
	public void dispose() {
		stage.dispose();
		
	}
	
	public void update(float delta) {
		
		updateInventoryDisplay();
		
		timeState+=Gdx.graphics.getDeltaTime();
		if(timeState>=1f){
		// 1 second just passed
		   timeState=0f; // reset our timer
		    addScore(1); // call the function that you want
		}
		
	}
	
	private void updateInventoryDisplay () {
		if (!player1.getInventory().isEmpty())
			firstInvEnt = (Entity) player1.getInventoryList().get(0);
		
		if (player1.getInventory().isEmpty() && firstInvAnim != emptyInvAnim) {
			firstInvAmountLabel.setText(String.format("%02d", 0));
			firstInvEnt = null;
			firstInvAnim = emptyInvAnim;
		}
		
		if (firstInvEnt != null && firstInvEnt.getType() != firstInvAnim.getType())
			firstInvAnim = new AnimationHandler(firstInvEnt.getType());
		
		firstInvAnim.updateAnimation();
		firstInv.setDrawable(new SpriteDrawable(firstInvAnim.getSprite()));
		
		if (firstInvEnt != null && !player1.getInventory().isEmpty())
			updateInvAmount(player1.getInventory().get(firstInvEnt.getType()));
	}
	
	public static void updateInvAmount(int amount) {
		firstInvAmount = amount;
		firstInvAmountLabel.setText(String.format("%02d", firstInvAmount));
	}
	
	public static void addScore(int amount) {
		Score+=amount;
	    scoreLabel.setText(String.format("%06d", Score));
	}
	
	public static Label getScoreLabel() {
	    return scoreLabel;
	}

	public static Integer getScore() {
	    return Score;
	}
	
	public void setPlayer1(Player player) {
		this.player1 = player;
	}
	
	public void setPlayer2(Player player) {
		this.player2 = player;
	}
}

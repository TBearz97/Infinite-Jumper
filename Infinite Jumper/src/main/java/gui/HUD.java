package gui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.SpriteDrawable;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.StretchViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import entities.Entity;
import entities.EntityType;
import entities.Player;
import powerups.PowerUp;
import utility.AnimationHandler;

public class HUD implements Disposable{
	
	public Stage stage;
	private Viewport viewport;
	
	private Texture emptyFstTxt = new Texture("InvArt/Fst.png");
	private Sprite emptyFst = new Sprite(emptyFstTxt);
	private Texture emptySndTxt = new Texture("InvArt/Snd.png");
	private Sprite emptySnd = new Sprite(emptySndTxt);
	
	private Player player1;
	private static Label firstInvAmountLabel;
	private static Label secondInvAmountLabel;
	private static Image firstInv;
	private static Image secondInv;
	private static Label rage;
	private static Label rageTime;
	private static Image up = new Image(new Texture("ControllerImages/W.png"));
	private static Image down = new Image(new Texture("ControllerImages/S.png"));
	private static Image left = new Image(new Texture("ControllerImages/A.png"));
	private static Image right = new Image(new Texture("ControllerImages/D.png"));
	private static Image active = new Image(new Texture("ControllerImages/Q.png"));
	
	
	private Player player2;
	private static Label player2fstInvAmount;
	private static Label player2sndInvAmount;
	private static Image player2fstInv;
	private static Image player2sndInv;
	private static Label player2rage;
	private static Label player2rageTime;
	private static Image player2up = new Image(new Texture("ControllerImages/Up.png"));
	private static Image player2down = new Image(new Texture("ControllerImages/Down.png"));
	private static Image player2left = new Image(new Texture("ControllerImages/Left.png"));
	private static Image player2right = new Image(new Texture("ControllerImages/Right.png"));
	private static Image player2active = new Image(new Texture("ControllerImages/ShiftRight.png"));
	
	private static Integer Score;
	private static Label scoreLabel;
	float timeState=0f;
	
	
	public HUD(SpriteBatch sb) {
		Score = 0;
		viewport = new StretchViewport(500, 500, new OrthographicCamera());
		stage = new Stage(viewport, sb);
		
		firstInv = new Image(new SpriteDrawable(emptyFst));
		firstInvAmountLabel = new Label(String.format("%02d", 0), new Label.LabelStyle(new BitmapFont(), Color.WHITE));
		secondInv = new Image(new SpriteDrawable(emptySnd));
		secondInvAmountLabel = new Label(String.format("%02d", 0), new Label.LabelStyle(new BitmapFont(), Color.WHITE));
		rage = new Label("Rage", new Label.LabelStyle(new BitmapFont(), Color.WHITE));
		rageTime = new Label("Off", new Label.LabelStyle(new BitmapFont(), Color.WHITE));
		
		player2fstInv = new Image(new SpriteDrawable(emptyFst));
		player2fstInvAmount = new Label(String.format("%02d", 0), new Label.LabelStyle(new BitmapFont(), Color.WHITE));
		player2sndInv = new Image(new SpriteDrawable(emptySnd));
		player2sndInvAmount = new Label(String.format("%02d", 0), new Label.LabelStyle(new BitmapFont(), Color.WHITE));
		player2rage = new Label("Rage", new Label.LabelStyle(new BitmapFont(), Color.WHITE));
		player2rageTime = new Label("Off", new Label.LabelStyle(new BitmapFont(), Color.WHITE));
		
		scoreLabel = new Label(String.format("%06d", Score), new Label.LabelStyle(new BitmapFont(), Color.WHITE));
		
		Table table = new Table();
		table.top().right();
		table.row();
	    table.setFillParent(true);
	    table.add(scoreLabel).expandX();
	    
	    Table invTable = new Table();
	    invTable.top().left();
	    invTable.row();
	    invTable.setFillParent(true);
	    invTable.add(new Label("1st", new Label.LabelStyle(new BitmapFont(), Color.WHITE)));
	    invTable.add(new Label("2nd", new Label.LabelStyle(new BitmapFont(), Color.WHITE)));
	    invTable.row();
	    invTable.setFillParent(true);
	    invTable.add(firstInv);
	    invTable.add(secondInv);
	    invTable.row();
	    invTable.setFillParent(true);
	    invTable.add(firstInvAmountLabel);
	    invTable.add(secondInvAmountLabel);
	    invTable.row();
	    invTable.setFillParent(true);
	    invTable.add(rage);
	    invTable.add(rageTime);
	    invTable.row();
	    invTable.setFillParent(true);
	    invTable.add(new Label("Jump", new Label.LabelStyle(new BitmapFont(), Color.WHITE)));
	    invTable.add(up);
	    invTable.row();
	    invTable.setFillParent(true);
	    invTable.add(new Label("Left", new Label.LabelStyle(new BitmapFont(), Color.WHITE)));
	    invTable.add(left);
	    invTable.row();
	    invTable.setFillParent(true);
	    invTable.add(new Label("Right", new Label.LabelStyle(new BitmapFont(), Color.WHITE)));
	    invTable.add(right);
	    invTable.row();
	    invTable.setFillParent(true);
	    invTable.add(new Label("Down", new Label.LabelStyle(new BitmapFont(), Color.WHITE)));
	    invTable.add(down);
	    invTable.row();
	    invTable.setFillParent(true);
	    invTable.add(new Label("Active", new Label.LabelStyle(new BitmapFont(), Color.WHITE)));
	    invTable.add(active);
	    
	    Table player2Inv = new Table();
    	player2Inv.top().right();
 	    player2Inv.row();
 	    player2Inv.setFillParent(true);
 	    player2Inv.add(new Label("1st", new Label.LabelStyle(new BitmapFont(), Color.WHITE)));
 	    player2Inv.add(new Label("2nd", new Label.LabelStyle(new BitmapFont(), Color.WHITE)));
 	    player2Inv.row();
 	    player2Inv.setFillParent(true);
 	    player2Inv.add(player2fstInv);
 	    player2Inv.add(player2sndInv);
 	    player2Inv.row();
 	    player2Inv.setFillParent(true);
 	    player2Inv.add(player2fstInvAmount);
 	    player2Inv.add(player2sndInvAmount);
	    player2Inv.row();
	    player2Inv.setFillParent(true);
	    player2Inv.add(player2rage);
	    player2Inv.add(player2rageTime);
	    player2Inv.row();
	    player2Inv.setFillParent(true);
	    player2Inv.add(new Label("Jump", new Label.LabelStyle(new BitmapFont(), Color.WHITE)));
	    player2Inv.add(player2up);
	    player2Inv.row();
	    player2Inv.setFillParent(true);
	    player2Inv.add(new Label("Left", new Label.LabelStyle(new BitmapFont(), Color.WHITE)));
	    player2Inv.add(player2left);
	    player2Inv.row();
	    player2Inv.setFillParent(true);
	    player2Inv.add(new Label("Right", new Label.LabelStyle(new BitmapFont(), Color.WHITE)));
	    player2Inv.add(player2right);
	    player2Inv.row();
	    player2Inv.setFillParent(true);
	    player2Inv.add(new Label("Down", new Label.LabelStyle(new BitmapFont(), Color.WHITE)));
	    player2Inv.add(player2down);
	    player2Inv.row();
	    player2Inv.setFillParent(true);
	    player2Inv.add(new Label("Active", new Label.LabelStyle(new BitmapFont(), Color.WHITE)));
	    player2Inv.add(player2active);
	    
	    stage.addActor(table);
	    stage.addActor(invTable);
	    if (gui.GUI.MultiPlayer)
	    	stage.addActor(player2Inv);
	}
	
	@Override
	public void dispose() {
		stage.dispose();
		
	}
	
	public void update(float delta) {
		
		if (player1.getRage())
			rageTime.setText(String.format("%02d", (int) (player1.maxRageTime - player1.rageTime)));
		else
			rageTime.setText("Off");
		
		

		firstInv.setDrawable(new SpriteDrawable(updateSprite(firstInvAmountLabel, false, player1)));
		secondInv.setDrawable(new SpriteDrawable(updateSprite(secondInvAmountLabel, true, player1)));
		
		
		if (gui.GUI.MultiPlayer) {
			player2fstInv.setDrawable(new SpriteDrawable(updateSprite(player2fstInvAmount, false, player2)));
			player2sndInv.setDrawable(new SpriteDrawable(updateSprite(player2sndInvAmount, true, player2)));
			if (player2.getRage())
				player2rageTime.setText(String.format("%02d", (int) (player2.maxRageTime - player2.rageTime)));
			else
				player2rageTime.setText("Off");
		}
		
		timeState+=Gdx.graphics.getDeltaTime();
		if(timeState>=1f){
		// 1 second just passed
		   timeState=0f; // reset our timer
		    addScore(1); 
		}
		
	}
	
//	private void updateInventoryDisplay (Image inv1, Label amount1, Image inv2, Label amount2, Player player) {
//		Entity firstInvEnt = currEnt(player, false);
//		Entity secondInvEnt = currEnt(player, true);
//		
//		if (firstInvEnt == null) {
//			amount1.setText(String.format("%02d", 0));
//			player.firstInv = emptyInvAnim;
//		}	else if (player.firstInv.getType() == firstInvEnt.getType()){
//			amount1.setText(String.format("%02d", player.getInventory().get(firstInvEnt.getType())));
//		} else
//			player.firstInv = new AnimationHandler(firstInvEnt.getType());
//		
//		if (secondInvEnt == null) {
//			amount2.setText(String.format("%02d", 0));
//			player.secondInv = emptyInvAnim;
//		}	else if (player.secondInv.getType() == secondInvEnt.getType()){
//			amount2.setText(String.format("%02d", player.getInventory().get(secondInvEnt.getType())));
//		} else
//			player.secondInv = new AnimationHandler(secondInvEnt.getType());
//		
//		
//		player.firstInv.updateAnimation();
//		inv1.setDrawable(new SpriteDrawable(player.firstInv.getSprite()));
//		
//		player.secondInv.updateAnimation();
//		inv2.setDrawable(new SpriteDrawable(player.secondInv.getSprite()));
//	}
	
	private Sprite updateSprite (Label amount, Boolean second, Player player) {
		Entity InvEnt = currEnt(player, second);
		
		if (InvEnt != null) {
			if (!second) {
				if (player.firstInv.getType() == InvEnt.getType()) {
					amount.setText(String.format("%02d", player.getInventory().get(InvEnt.getType())));
				} else {
					player.firstInv = new AnimationHandler(InvEnt.getType());
				}

				player.firstInv.updateAnimation();
				return player.firstInv.getSprite();
			} else {
				if (player.secondInv.getType() == InvEnt.getType()) {
				amount.setText(String.format("%02d", player.getInventory().get(InvEnt.getType())));
				} else {
					player.secondInv = new AnimationHandler(InvEnt.getType());
				}
				
				player.secondInv.updateAnimation();
				return player.secondInv.getSprite();
			}
		} else if (!second) {
			amount.setText(String.format("%02d", 0));
			return emptyFst;
		} else {
			amount.setText(String.format("%02d", 0));
			return emptySnd;
		}
	}
	
	
	/*
	 * Returns the first or the second Entity in player inventory
	 */
	private Entity currEnt (Player player, boolean second) {
		if(!player.getInventoryList().isEmpty() && !second)
			return (Entity) player.getInventoryList().get(0);
		else if (second && !player.getInventoryList().isEmpty()) {
			Entity x = (Entity) player.getInventoryList().get(0);
			for (PowerUp ent : player.getInventoryList()) {
				Entity y = (Entity) ent;
				if (x.getType() != y.getType())
					return y;
			}
			return null;
		} else {
			return null;
		}
	}
	
	public static void addScore(int amount) {
		Score+=amount;
	    scoreLabel.setText(String.format("%06d", Score));
	}
	
	public static Label getScoreLabel() {
	    return scoreLabel;
	}

	public Integer getScore() {
	    return Score;
	}
	
	public void setPlayer1(Player player) {
		this.player1 = player;
	}
	
	public void setPlayer2(Player player) {
		this.player2 = player;
	}
}

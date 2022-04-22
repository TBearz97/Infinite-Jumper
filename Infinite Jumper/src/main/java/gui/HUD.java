package gui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

public class HUD implements Disposable{
	
	public Stage stage;
	private Viewport viewport;

	
	private static Integer Score;
	private static Label scoreLabel;
	float timeState=0f;
	public HUD(SpriteBatch sb) {
		Score = 0;
		viewport = new FitViewport(500, 500, new OrthographicCamera());
		stage = new Stage(viewport, sb);
		
		
		scoreLabel = new Label(String.format("%06d", Score), new Label.LabelStyle(new BitmapFont(), Color.WHITE));
		
		Table table = new Table();
		table.top().right();
		table.row();
	    table.setFillParent(true);
	    
	    table.add(scoreLabel).expandX();
	    
	    stage.addActor(table);
	}
	
	@Override
	public void dispose() {
		stage.dispose();
		
	}
	
	public void update(float delta) {
		
		timeState+=Gdx.graphics.getDeltaTime();
		if(timeState>=1f){
		// 1 second just passed
		   timeState=0f; // reset our timer
		    addScore(1); // call the function that you want
		}
		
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
	
	
	
	
	
	
	

}

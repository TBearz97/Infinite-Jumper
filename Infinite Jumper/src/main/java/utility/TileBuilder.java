package utility;

import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Pixmap.Format;
import com.badlogic.gdx.graphics.Texture;

public class TileBuilder {
	
	/**
	 * Based in part on https://stackoverflow.com/questions/25257012/libgdx-combine-a-number-of-textures-into-one
	 * 
	 * Takes a tileset consisting of a left, middle and right tile, and builds a texture of size numTiles
	 */
	public Texture makeTextureFromTiles(Texture left, Texture middle, Texture right, int numTiles) {
		Pixmap pixmap = new Pixmap(left.getWidth()*numTiles, left.getHeight(), Format.RGBA8888);
	    left.getTextureData().prepare();
	    Pixmap t1 = left.getTextureData().consumePixmap();
	    middle.getTextureData().prepare();
	    Pixmap t2 = middle.getTextureData().consumePixmap();
	    right.getTextureData().prepare();
	    Pixmap t3 = right.getTextureData().consumePixmap();

	    pixmap.drawPixmap(t1, 0, 0);
	    if (numTiles > 0) {
		    for (int i = 1; i < numTiles-1; i++) {
		    	pixmap.drawPixmap(t2, middle.getWidth()*i, 0);
		    }
		    pixmap.drawPixmap(t3, right.getWidth()*(numTiles-1), 0);
	    }
	    t1.dispose();
	    t2.dispose();
	    t3.dispose();

	    return new Texture(pixmap);
	}

}

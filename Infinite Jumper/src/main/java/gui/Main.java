package gui;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;

public class Main {
    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration cfg = new Lwjgl3ApplicationConfiguration();
        cfg.setTitle("Infinite Jumper");
        cfg.setWindowedMode(500, 500);
        cfg.setForegroundFPS(60);
        new Lwjgl3Application(new D2game(), cfg);
    }
}

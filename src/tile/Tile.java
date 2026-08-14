package tile;

import game.Game;

import java.awt.*;

public abstract class Tile {
    private static final int TILE_SIZE = 30;

    protected Color color;

    public Tile(Game game,  Color color) {
        this.game = game;
        this.color = color;
    }

    protected Game game;

    public void updateMe(int y, int x) {}

    public void moveHorizontal(int dx) {}

    public void moveVertical(int dy) {}

    public  void drawTile(Graphics g, int y, int x) {
        g.setColor(this.color);
        g.fillRect(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
    }
}

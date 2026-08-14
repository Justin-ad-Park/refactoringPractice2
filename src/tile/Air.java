package tile;

import game.Game;

import java.awt.*;

public class Air extends Tile {
    public Air(Game game) {
        super(game, null);
    }

    @Override
    public void moveHorizontal(int dx) {
        int newX = game.playerX + dx;
        game.moveToTile(newX, game.playerY);
    }

    @Override
    public void moveVertical(int dy) {
        int newY = game.playerY + dy;
        game.moveToTile(game.playerX, newY);
    }

    @Override
    public  void drawTile(Graphics g, int y, int x) {}

}

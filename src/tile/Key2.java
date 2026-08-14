package tile;

import game.Game;

import java.awt.*;

public class Key2 extends Tile {
    public Key2(Game game) {
        super(game, new Color(0, 204, 255));
    }

    @Override
    public void moveHorizontal(int dx) {
        int newX = game.playerX + dx;

        game.remove(Tile1.LOCK2);
        game.moveToTile(newX, game.playerY);
    }

    @Override
    public void moveVertical(int dy) {
        int newY = game.playerY + dy;

        game.remove(Tile1.LOCK2);
        game.moveToTile(game.playerX, newY);
    }

}

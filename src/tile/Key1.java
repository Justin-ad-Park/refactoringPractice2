package tile;

import game.Game;

import java.awt.*;

public class Key1 extends Tile {
    public Key1(Game game) {
        super(game, new Color(255, 204, 0));
    }

    @Override
    public void moveHorizontal(int dx) {
        int newX = game.playerX + dx;

        game.remove(Tile1.LOCK1);
        game.moveToTile(newX, game.playerY);
    }

    @Override
    public void moveVertical(int dy) {
        int newY = game.playerY + dy;

        game.remove(Tile1.LOCK1);
        game.moveToTile(game.playerX, newY);
    }

}

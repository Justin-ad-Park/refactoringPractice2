package tile;

import game.Game;

import java.awt.*;

public class Flux extends Tile {
    public Flux(Game game) {
        super(game, new Color(204, 255, 204));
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

}

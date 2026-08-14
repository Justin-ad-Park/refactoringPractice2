package tile;

import game.Game;

import java.awt.*;

public class Box extends Tile {
    public Box(Game game) {
        super(game, new Color(139, 69, 19));
    }

    @Override
    public void updateMe(int y, int x) {
        if(game.map[y + 1][x] == Tile1.AIR) {
            game.map[y + 1][x] = Tile1.FALLING_BOX;
            game.map[y][x] = Tile1.AIR;
        }
    }

    @Override
    public void moveHorizontal(int dx) {
        int newX = game.playerX + dx;

        if (game.map[game.playerY][newX + dx] == Tile1.AIR) {
            game.map[game.playerY][newX + dx] = game.map[game.playerY][newX];
            game.moveToTile(newX, game.playerY);
        }
    }

}

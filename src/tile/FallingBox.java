package tile;

import game.Game;

import java.awt.*;

public class FallingBox extends Tile {
    public FallingBox(Game game) {
        super(game, new Color(139, 69, 19));
    }

    public void updateMe(int y, int x) {
        if(game.map[y + 1][x] == Tile1.AIR) {
            game.map[y + 1][x] = Tile1.FALLING_BOX;
            game.map[y][x] = Tile1.AIR;
        } else {
            game.map[y][x] = Tile1.BOX;
        }
    }

}


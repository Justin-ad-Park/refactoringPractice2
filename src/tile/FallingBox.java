package tile;

import game.Game;

public class FallingBox extends Tile {
    public FallingBox(Game game) {
        super(game);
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


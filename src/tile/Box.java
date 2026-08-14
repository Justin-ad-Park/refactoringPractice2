package tile;

import game.Game;

public class Box extends Tile {
    public Box(Game game) {
        super(game);
    }

    @Override
    public void updateMe(int y, int x) {
        if(game.map[y + 1][x] == Tile1.AIR) {
            game.map[y + 1][x] = Tile1.FALLING_BOX;
            game.map[y][x] = Tile1.AIR;
        }
    }

}

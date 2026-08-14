package tile;

import game.Game;

public class Stone  extends Tile {
    public Stone(Game game) {
        super(game);
    }

    public void updateMe(int y, int x) {
        if(game.map[y + 1][x] == Tile1.AIR) {
            game.map[y + 1][x] = Tile1.FALLING_STONE;
            game.map[y][x] = Tile1.AIR;
        }
    }

}

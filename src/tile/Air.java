package tile;

import game.Game;

public class Air extends Tile {
    public Air(Game game) {
        super(game);
    }

    @Override
    public void moveHorizontal(int dx) {
        int newX = game.playerX + dx;
        game.moveToTile(newX, game.playerY);
    }

}

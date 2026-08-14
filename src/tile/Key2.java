package tile;

import game.Game;

public class Key2 extends Tile {
    public Key2(Game game) {
        super(game);
    }

    @Override
    public void moveHorizontal(int dx) {
        int newX = game.playerX + dx;

        game.remove(Tile1.LOCK2);
        game.moveToTile(newX, game.playerY);
    }

}

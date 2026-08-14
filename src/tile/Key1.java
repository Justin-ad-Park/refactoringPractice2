package tile;

import game.Game;

public class Key1 extends Tile {
    public Key1(Game game) {
        super(game);
    }

    @Override
    public void moveHorizontal(int dx) {
        int newX = game.playerX + dx;

        game.remove(Tile1.LOCK1);
        game.moveToTile(newX, game.playerY);
    }

}

package tile;

import game.Game;

public class Flux extends Tile {
    public Flux(Game game) {
        super(game);
    }

    @Override
    public void moveHorizontal(int dx) {
        int newX = game.playerX + dx;
        game.moveToTile(newX, game.playerY);
    }

}

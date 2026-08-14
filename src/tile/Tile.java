package tile;

import game.Game;

public abstract class Tile {
    public Tile(Game game) {
        this.game = game;
    }

    protected Game game;

    public void updateMe(int y, int x) {}

    public void moveHorizontal(int dx) {}
}

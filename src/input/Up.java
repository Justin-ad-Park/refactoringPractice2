package input;

import game.Game;

public class Up  extends Input {
    public Up(Game game) {
        super(game);
    }

    @Override
    public void keyEvent() {
        game.moveVertical(-1);
    }

}

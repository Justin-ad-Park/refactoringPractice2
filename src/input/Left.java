package input;

import game.Game;

public class Left  extends Input {
    public Left(Game game) {
        super(game);
    }

    @Override
    public void keyEvent() {
        game.moveHorizontal(-1);
    }

}

package input;

import game.Game;

public class Right  extends Input {
    public Right(Game game) {
        super(game);
    }

    @Override
    public void keyEvent() {
        game.moveHorizontal(1);
    }

}

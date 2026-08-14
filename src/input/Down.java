package input;

import game.Game;

public class Down extends Input {
    public Down(Game game) {
        super(game);
    }

    @Override
    public void keyEvent() {
        game.moveVertical(1);
    }
}

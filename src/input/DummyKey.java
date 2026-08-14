package input;

import game.Game;

public class DummyKey extends Input {
    public DummyKey(Game game) {
        super(game);
    }

    @Override
    public void keyEvent() {
        System.out.println("DummyKey keyEvent");
        return;
    }
}

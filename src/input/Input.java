package input;


import game.Game;

public abstract class Input {
    protected Game game;

    public Input(Game game) {
        this.game = game;
    }

    public abstract void keyEvent();
}

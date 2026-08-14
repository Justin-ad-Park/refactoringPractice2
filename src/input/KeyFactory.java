package input;

import game.Game;

import java.awt.event.KeyEvent;
import java.util.HashMap;
import java.util.Map;

public class KeyFactory {
    private Game game;
    private Map<Integer, Input> inputMap = new HashMap<>();

    public KeyFactory(Game game) {
        this.game = game;
        initKeys();

    }

    void initKeys() {
        inputMap.put(KeyEvent.VK_LEFT, new Left(game));
        inputMap.put(KeyEvent.VK_A, new Left(game));

        inputMap.put(KeyEvent.VK_UP, new Up(game));
        inputMap.put(KeyEvent.VK_W, new Up(game));

        inputMap.put(KeyEvent.VK_RIGHT, new Right(game));
        inputMap.put(KeyEvent.VK_D, new Right(game));

        inputMap.put(KeyEvent.VK_DOWN, new Down(game));
        inputMap.put(KeyEvent.VK_S, new Down(game));
    }

    public Input getInput(int key) {
        return inputMap.getOrDefault(key, new DummyKey(game));
    }

}

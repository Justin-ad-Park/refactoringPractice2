package tile;

import game.Game;
import input.*;

import java.awt.event.KeyEvent;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

public class TileFactory {
    private Game game;
    private EnumMap<Tile1, Tile> tileMap = new EnumMap<>(Tile1.class);;

    public TileFactory(Game game) {
        this.game = game;

        initTiles();
    }

    void initTiles() {
        tileMap.put(Tile1.STONE, new Stone(game));
        tileMap.put(Tile1.FALLING_STONE, new FallingStone(game));
        tileMap.put(Tile1.BOX, new Stone(game));
        tileMap.put(Tile1.FALLING_BOX, new FallingStone(game));

        tileMap.put(Tile1.FLUX, new Flux(game));
        tileMap.put(Tile1.AIR, new Air(game));
        tileMap.put(Tile1.KEY1, new Key1(game));
        tileMap.put(Tile1.KEY2, new Key2(game));
        tileMap.put(Tile1.UNBREAKABLE, new Unbeakable(game));

        tileMap.put(Tile1.LOCK1, new Lock1(game));
        tileMap.put(Tile1.LOCK2, new Lock2(game));
        tileMap.put(Tile1.PLAYER, new Player(game));

    }

    public Tile getTile(Tile1 key) {

        return tileMap.getOrDefault(key, new DummyTile(game));
    }

}

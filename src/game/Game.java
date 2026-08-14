package game;

import input.*;
import tile.Tile1;
import tile.TileFactory;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;

public class Game extends JPanel implements KeyListener {

    private static final int TILE_SIZE = 30;
    private static final int FPS = 30;
    private static final int SLEEP = 1000 / FPS;

    public int playerX = 1;
    public int playerY = 1;
    public Tile1[][] map = {
            {Tile1.UNBREAKABLE, Tile1.UNBREAKABLE, Tile1.UNBREAKABLE, Tile1.UNBREAKABLE, Tile1.UNBREAKABLE, Tile1.UNBREAKABLE, Tile1.UNBREAKABLE, Tile1.UNBREAKABLE},
            {Tile1.UNBREAKABLE, Tile1.PLAYER, Tile1.AIR, Tile1.FLUX, Tile1.FLUX, Tile1.UNBREAKABLE, Tile1.AIR, Tile1.UNBREAKABLE},
            {Tile1.UNBREAKABLE, Tile1.STONE, Tile1.UNBREAKABLE, Tile1.BOX, Tile1.FLUX, Tile1.UNBREAKABLE, Tile1.AIR, Tile1.UNBREAKABLE},
            {Tile1.UNBREAKABLE, Tile1.KEY1, Tile1.STONE, Tile1.FLUX, Tile1.FLUX, Tile1.UNBREAKABLE, Tile1.AIR, Tile1.UNBREAKABLE},
            {Tile1.UNBREAKABLE, Tile1.STONE, Tile1.FLUX, Tile1.FLUX, Tile1.FLUX, Tile1.LOCK1, Tile1.AIR, Tile1.UNBREAKABLE},
            {Tile1.UNBREAKABLE, Tile1.UNBREAKABLE, Tile1.UNBREAKABLE, Tile1.UNBREAKABLE, Tile1.UNBREAKABLE, Tile1.UNBREAKABLE, Tile1.UNBREAKABLE, Tile1.UNBREAKABLE},
    };

    private KeyFactory keyFactory;
    private TileFactory tileFactory;
    private List<Input> inputs = new ArrayList<>();


    public Game() {
        setPreferredSize(new Dimension(map[0].length * TILE_SIZE, map.length * TILE_SIZE));
        setFocusable(true);
        addKeyListener(this);
        keyFactory = new KeyFactory(this);
        tileFactory = new TileFactory(this);

        new Timer(SLEEP, e -> {
            update();
            repaint();
        }).start();
    }

    public void remove(Tile1 tile) {
        for (int y = 0; y < map.length; y++) {
            for (int x = 0; x < map[y].length; x++) {
                if (map[y][x] == tile) {
                    map[y][x] = Tile1.AIR;
                }
            }
        }
    }

    public void moveToTile(int newX, int newY) {
        map[playerY][playerX] = Tile1.AIR;
        map[newY][newX] = Tile1.PLAYER;
        playerX = newX;
        playerY = newY;
    }

    public void moveHorizontal(int dx) {
        int newX = playerX + dx;
        tileFactory.getTile(map[playerY][newX]).moveHorizontal(dx);
    }

    public void moveVertical(int dy) {
        int newY = playerY + dy;
        tileFactory.getTile(map[newY][playerX]).moveVertical(dy);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (int y = 0; y < map.length; y++) {
            for (int x = 0; x < map[y].length; x++) {
                tileFactory.getTile(map[y][x]).drawTile(g, y, x);
            }
        }
    }


    private void update() {
        while (!inputs.isEmpty()) {
            inputs.remove(0).keyEvent();
        }

        updateTiles();
    }

    private void updateTiles() {
        for (int y = map.length - 2; y >= 0; y--) {
            for (int x = 0; x < map[y].length; x++) {
                updateTile(y, x);
            }
        }
    }

    private void updateTile(int y, int x) {
        tileFactory.getTile(map[y][x]).updateMe(y, x);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        inputs.add(keyFactory.getInput(e.getKeyCode()));
    }



    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

}
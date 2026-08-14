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

        if (map[playerY][newX] == Tile1.FLUX) {
            tileFactory.getTile(map[playerY][newX]).moveHorizontal(dx);
        } else if (map[playerY][newX] == Tile1.AIR) {
            tileFactory.getTile(map[playerY][newX]).moveHorizontal(dx);
        } else if (map[playerY][newX] == Tile1.STONE) {
            tileFactory.getTile(map[playerY][newX]).moveHorizontal(dx);
        } else if (map[playerY][newX] == Tile1.BOX) {
            tileFactory.getTile(map[playerY][newX]).moveHorizontal(dx);
        } else if (map[playerY][newX] == Tile1.KEY1) {
            tileFactory.getTile(map[playerY][newX]).moveHorizontal(dx);
        } else if (map[playerY][newX] == Tile1.KEY2) {
            tileFactory.getTile(map[playerY][newX]).moveHorizontal(dx);
        }
    }

    private void extracted(int dx, int newX) {
        map[playerY][newX + dx] = map[playerY][newX];
        moveToTile(newX, playerY);
    }

//    private void moveHorizontal(int newX) {
//        moveToTile(newX, playerY);
//    }

    public void moveVertical(int dy) {
        int newY = playerY + dy;
        if (map[newY][playerX] == Tile1.FLUX || map[newY][playerX] == Tile1.AIR) {
            moveToTile(playerX, newY);
        } else if (map[newY][playerX] == Tile1.KEY1) {
            remove(Tile1.LOCK1);
            moveToTile(playerX, newY);
        } else if (map[newY][playerX] == Tile1.KEY2) {
            remove(Tile1.LOCK2);
            moveToTile(playerX, newY);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (int y = 0; y < map.length; y++) {
            for (int x = 0; x < map[y].length; x++) {
                if (map[y][x] == Tile1.FLUX) {
                    g.setColor(new Color(204, 255, 204));
                } else if (map[y][x] == Tile1.UNBREAKABLE) {
                    g.setColor(new Color(153, 153, 153));
                } else if (map[y][x] == Tile1.STONE || map[y][x] == Tile1.FALLING_STONE) {
                    g.setColor(new Color(0, 0, 204));
                } else if (map[y][x] == Tile1.BOX || map[y][x] == Tile1.FALLING_BOX) {
                    g.setColor(new Color(139, 69, 19));
                } else if (map[y][x] == Tile1.KEY1 || map[y][x] == Tile1.LOCK1) {
                    g.setColor(new Color(255, 204, 0));
                } else if (map[y][x] == Tile1.KEY2 || map[y][x] == Tile1.LOCK2) {
                    g.setColor(new Color(0, 204, 255));
                }

                if (map[y][x] != Tile1.AIR && map[y][x] != Tile1.PLAYER) {
                    g.fillRect(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
                }
            }
        }

        g.setColor(Color.RED);
        g.fillRect(playerX * TILE_SIZE, playerY * TILE_SIZE, TILE_SIZE, TILE_SIZE);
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
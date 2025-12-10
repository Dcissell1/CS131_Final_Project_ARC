package touhougame;
import javax.swing.*;
import javax.swing.ImageIcon;
import java.awt.*;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;
import java.awt.Image;
import java.util.List;


public class GamePanel extends JPanel implements Runnable, KeyListener {
    private static final long serialVersionUID = 1L;
    private Image background;
    private Thread gameThread;
    private boolean running;
    private Player player;
    private boolean up, down, left, right;
    

    public GamePanel() {
        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.black);

        player = new Player(400, 300, 32, 48,this);

        setFocusable(true);
        addKeyListener(this);
        background = new ImageIcon(getClass().getResource("bg.png")).getImage();
    }

    public void startGame() {
        running = true;
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        final int FPS = 60;
        final long targetTime = 1000 / FPS;

        while (running) {
            long startTime = System.currentTimeMillis();

            updateGame();
            repaint();

            long elapsed = System.currentTimeMillis() - startTime;
            long wait = targetTime - elapsed;
            if (wait < 0) wait = 5;

            try { Thread.sleep(wait); } catch (InterruptedException e) {}
        }
    }

    private void updateGame() {
        double dx = 0, dy = 0;
        if (left) dx = -1;
        if (right) dx = 1;
        if (up) dy = -1;
        if (down) dy = 1;

        player.setSpeed(dx, dy);
        player.update();
        
        List<Bullet> bullets= player.getBullets();
        for(int i = bullets.size() - 1; i >= 0; i--) {
        	Bullet b = bullets.get(i);
        	b.update();
        	if (!b.isAlive()) {
        		bullets.remove(i);
        	}
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.white);
        g.drawString("Touhou Boss Fight", 350, 20);
        
        g.drawImage(background,0,0,getWidth(), getHeight(), null);

        player.draw(g);
        
        for(Bullet b : player.getBullets()) {
        	b.draw(g);
        
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        switch (code) {
            case KeyEvent.VK_UP -> up = true;
            case KeyEvent.VK_DOWN -> down = true;
            case KeyEvent.VK_LEFT -> left = true;
            case KeyEvent.VK_RIGHT -> right = true;
            case KeyEvent.VK_Z -> player.setShooting(true);
            case KeyEvent.VK_X -> player.useBomb();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        switch (code) {
            case KeyEvent.VK_UP -> up = false;
            case KeyEvent.VK_DOWN -> down = false;
            case KeyEvent.VK_LEFT -> left = false;
            case KeyEvent.VK_RIGHT -> right = false;
            case KeyEvent.VK_Z -> player.setShooting(false);
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}
}

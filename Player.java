package touhougame;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

public class Player extends Entity {

    private int lives;         
    private int bombs;          
    private double moveSpeed;  
    private boolean invincible; 
    private int invincibilityTimer; 
    private final int INVINCIBILITY_DURATION = 120;
    private List<Bullet> bullets;
    private GamePanel panel;
    private int shootCooldown = 0;
    private boolean shooting = false;
    private final int SHOOT_DELAY = 10;
    private BufferedImage spriteSheet;
    private BufferedImage[] idleFrames;
    private BufferedImage[] moveLeftFrames;
    private BufferedImage[] moveRightFrames;
    private BufferedImage[] currentFrames;
    private BufferedImage bulletSprite;
    private int animIndex = 0;
    private int animTimer = 0;
    private final int ANIM_DELAY = 10;

    
    public Player(double x, double y, int width, int height, GamePanel panel) {
        super(x, y, width, height);
        this.lives = 3;         
        this.bombs = 3;
        this.moveSpeed = 5.0;
        this.invincible = false;
        this.invincibilityTimer = 0;
        this.alive = true;
        this.speedx = 0;
        this.speedy = 0;
        this.bullets = new ArrayList<>();
        this.panel = panel;
        try {
        	spriteSheet = javax.imageio.ImageIO.read(getClass().getResource("sprite.png"));
        } catch (IOException e) {
        	e.printStackTrace();
        }
        idleFrames = new BufferedImage[4];
        moveLeftFrames = new BufferedImage[4];
        moveRightFrames = new BufferedImage[4];
        for (int i = 0; i < 4; i++) {
        	idleFrames[i] = spriteSheet.getSubimage(i * 32, 0, 32, 48 );
        	moveLeftFrames[i] = spriteSheet.getSubimage(i * 32, 52, 32, 48);
        	moveRightFrames[i] = spriteSheet.getSubimage(i * 32, 108, 32, 48 );
        	
        }
        bulletSprite = spriteSheet.getSubimage(0, 141, 32, 32);
    }

    @Override
    public void update() {
        x += speedx;
        y += speedy;

        if (x < 0) x = 0;
        if (y < 0) y = 0;
        if (x + width > 800) x = 800 - width;
        if (y + height > 600) y = 600 - height;
        
        if (shootCooldown > 0) {
        	shootCooldown--;
        }
        if (shooting && shootCooldown == 0) {
        	shoot();
        	shootCooldown = SHOOT_DELAY;
        }

        if (invincible) {
            invincibilityTimer--;
            if (invincibilityTimer <= 0) {
                invincible = false;
            }
        }
        if (speedx < 0) {
        	currentFrames = moveLeftFrames;
        } else if(speedx > 0) {
        	currentFrames = moveRightFrames;
        } else {
        	currentFrames = idleFrames;
        }
        
        animTimer++;
        if (animTimer > ANIM_DELAY) {
        	animTimer = 0;
        	animIndex = (animIndex + 1) % currentFrames.length;
        }
        
    }

    @Override
    public void draw(Graphics g) {
    	int drawX = (int)(x - (31 - width) / 2);
    	int drawY = (int)(y - (41 - height) / 2);
    	g.drawImage(currentFrames[animIndex], drawX, drawY, null);
 
 
 
 

 
    }

    public void shoot() {
    	int bWidth = 8;
    	int bHeight = 16;
    	double bulletX = this.x + this.width / 2 - bWidth / 2;
    	double bulletY = this.y;
    	double speedX = 0;
    	double speedY = -10;
    	int panelWidth = panel.getWidth();
    	int panelHeight = panel.getHeight();
    	
    	Bullet b = new Bullet(bulletX, bulletY, bWidth, bHeight, true, speedX, speedY, panelWidth, panelHeight);
    	b.setSprite(bulletSprite);
    	bullets.add(b);
    	




    }

    public void useBomb() {
        if (bombs > 0) {
            bombs--;
            System.out.println("Bomb used! Bombs left: " + bombs);
            
        }
    }

    public void takeDamage() {
        if (!invincible && lives > 0) {
            lives--;
            invincible = true;
            invincibilityTimer = INVINCIBILITY_DURATION;
            System.out.println("Player hit! Lives left: " + lives);
            if (lives <= 0) {
                alive = false;
                System.out.println("Player is dead!");
            }
        }
    }

    public void setSpeed(double dx, double dy) {
        this.speedx = dx * moveSpeed;
        this.speedy = dy * moveSpeed;
    }

    public int getLives() { return lives; }
    public int getBombs() { return bombs; }
    public List<Bullet> getBullets(){ return bullets;}
    public void setShooting(boolean shooting) {this.shooting = shooting;}
    
    
}


package touhougame;
import java.awt.Graphics;
import java.awt.image.BufferedImage;

public class Bullet extends Entity {
	private int screenWidth;
	private int screenHeight;
	private BufferedImage sprite;

	public Bullet(double x, double y, int width, int height, boolean friendly, double speedx, double speedy, int screenWidth, int screenHeight) {
		super(x,y,width,height);
		this.alive = true;
		this.speedx = speedx;
		this.speedy = speedy;
		this.screenWidth = screenWidth;
		this.screenHeight = screenHeight;
		
	}
	
	public void setSprite(BufferedImage sprite) {
		this.sprite = sprite;
	}
	
	@Override
	public void update() {
		x += speedx;
		y += speedy;
		if (x > screenWidth){
			alive = false;
		}
		if (y > screenHeight) {
			alive = false;
		}
		if (x + width < 0 ) {
			alive = false;
		}
		if(y + height < 0) {
			alive = false;
		}
		
	}
	
	
	
	@Override
	public void draw(Graphics g) {
		g.drawImage(sprite, (int)x, (int)y, width, height, null);
	}

}

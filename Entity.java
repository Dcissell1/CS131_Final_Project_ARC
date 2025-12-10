package touhougame;

import java.awt.Graphics;

abstract class Entity {
	protected double x;
	protected double y;
	protected double speedx;
	protected double speedy;
	protected int width;
	protected int height;
	protected boolean alive;
	
	public Entity(double x, double y, int width, int height) {
		this.x=x;
		this.y=y;
		this.width=width;
		this.height=height;
	}
	
	public abstract void update();
	public abstract void draw(Graphics g);
	public boolean isAlive() {
		return alive;
	}

}

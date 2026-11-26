package fent;

public class neprijatelj {

	

	public abstract class Enemy extends GameObject
	        implements Attacker {

	    protected String type;
	    protected int damage;
	    protected int health;

	    public Enemy(String type, int damage,
	                 int health,
	                 int x, int y,
	                 Collidable collider) {

	        super(x,y,collider);

	        if(health < 0 || health > 100)
	            throw new IllegalArgumentException();

	        this.type = type;
	        this.damage = damage;
	        this.health = health;
	    }

	    public String getType() {
	        return type;
	    }

	    public int getDamage() {
	        return damage;
	    }

	    @Override
	    public String getDisplayName() {
	        return type;
	    }
	}

}

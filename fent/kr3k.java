package fent;

public class kr3k {
	

	public abstract class GameObject {

	    protected int x;
	    protected int y;
	    protected Collidable collider;

	    public GameObject(int x, int y, Collidable collider) {
	        this.x = x;
	        this.y = y;
	        this.collider = collider;
	    }

	    public boolean intersects(GameObject obj) {
	        return collider.intersects(obj.collider);
	    }

	    public abstract String getDisplayName();
	}

}

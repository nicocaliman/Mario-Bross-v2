//Grupo 26: Nicolae Gabriel Caliman
package tp1.logic.gameobjects;

import tp1.logic.GameWorld;
import tp1.logic.Position;

public abstract class GameObject implements GameItem
{
	protected Position pos; 
	private boolean isAlive;
	protected GameWorld game; 
	
	public GameObject(GameWorld game, Position pos)
	{
		this.isAlive = true;
		this.pos = pos;
		this.game = game;
	}
	
	//comprobar si el objeto esta en la posicion pos
	public boolean isInPosition(Position p) { return this.pos.equals(p); }
 	
	//comprobar si el objeto esta vivo
	public boolean isAlive() { return isAlive; }
	
	//el objeto muere
	public void dead() { this.isAlive = false; }
	
	//comprobar si el objeto es solido (= land)
	public boolean isSolid() { return false; }
	
	//actualizar game object
	public abstract void update();
	
	//icono del objeto
	public abstract String getIcon();
}

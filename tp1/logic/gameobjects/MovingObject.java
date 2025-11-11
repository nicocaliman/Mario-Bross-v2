//Grupo 26: Nicolae Gabriel Caliman
package tp1.logic.gameobjects;

import tp1.logic.Action;
import tp1.logic.Game;
import tp1.logic.Position;

public abstract class MovingObject extends GameObject{
	
	protected boolean isFalling;		//para saber si cae
	protected Action dir;	//direccion del moving object

	public MovingObject(Game game, Position pos) {
		super(game, pos);
	}
	
	protected boolean isInAir()
	{
		return this.isFalling;
	}
}

//Grupo 26: Nicolae Gabriel Caliman
package tp1.logic.gameobjects;

import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class Land extends GameObject{

	public Land(GameWorld game, Position pos) {
		super(game, pos);
	}

	@Override
	public boolean isSolid() { return true; } //land es el unico objeto solido

	@Override
	public boolean interactWith(GameItem item) { 
		boolean canInteract = item.isInPosition(this.pos);
		 
	    if (canInteract) {
	        item.receiveInteraction(this); 
	    }
	    
	    return canInteract; 
	}

	@Override
	//no recibe interaccion de land
	public boolean receiveInteraction(Land obj) { return false;	}

	@Override
	//no recibe interaccion de exit door
	public boolean receiveInteraction(ExitDoor obj) { return false; }

	@Override
	//no recibe interaccion de mario
	public boolean receiveInteraction(Mario obj) { return false; }

	@Override
	//no recibe interaccion de goomba
	public boolean receiveInteraction(Goomba obj) {	return false; }

	@Override
	//icono de land
	public String getIcon() { return Messages.LAND;	}	

	@Override
	public void update() { } //land no hace nada

	
	@Override
	//representacion de land
	public String toString()
	{
		return "Land " + this.pos;
	}
}

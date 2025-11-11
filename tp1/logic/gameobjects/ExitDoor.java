//Grupo 26: Nicolae Gabriel Caliman
package tp1.logic.gameobjects;

import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class ExitDoor extends GameObject
{
	public ExitDoor(GameWorld game, Position pos)
	{
		super(game, pos);	//llamo al constructor de GameObject
	}

	@Override
	public boolean isSolid() {	return false; }	//exit door no es un objeto solido

	@Override
	public boolean interactWith(GameItem item) 
	{
		boolean canInteract = item.isInPosition(this.pos);
		 
		//si el objeto esta en la misma posicion que exit door
	    if (canInteract) {
	        item.receiveInteraction(this); // el objeto recibe la interaccion de exit door
	    }
	    
	    return canInteract;
	}

	@Override
	public boolean receiveInteraction(Land obj) { return false;	}	//no recibe interaccion por parte de Land

	@Override
	public boolean receiveInteraction(ExitDoor obj) { return false; } //no recibe interaccion por parte de otro ExitDoor

	@Override
	//exit door recibe interaccion por parte de Mario
	public boolean receiveInteraction(Mario obj)
	{
		game.marioExited();	//mario llega a la puerta
		return true; 
	}

	@Override
	public boolean receiveInteraction(Goomba obj) {	return false; }	//no recibe interaccion por parte de Goomba

	@Override
	public String getIcon() { return Messages.EXIT_DOOR; } //icono de exit door

	@Override
	public void update() {	} //no actualiza nada
	
	@Override
	public String toString()
	{
		return "ExitDoor " + this.pos;	//representacion de exit door
	}

}

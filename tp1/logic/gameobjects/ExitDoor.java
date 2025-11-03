//Grupo 26: Nicolae Gabriel Caliman
package tp1.logic.gameobjects;

import tp1.logic.Position;
import tp1.view.Messages;

public class ExitDoor 
{
	//atributos
	private Position pos;	
	
	//constructor
	public ExitDoor(Position pos) 
	{
		this.pos = pos;
	}
	
	//metodos
	public String getIcon() 
	{
		return Messages .EXIT_DOOR;	//devuelvo el icono de la puerta
	}
	
	public boolean isInPosition(Position pos)
	{
		return this.pos.equals(pos);	//llamo al metodo equals sobreescrito
	}
	
	@Override
	public String toString()
	{
		return "ExitDoor " + this.pos;
	}
}
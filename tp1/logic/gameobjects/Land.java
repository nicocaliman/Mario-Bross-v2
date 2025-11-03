//Grupo 26: Nicolae Gabriel Caliman
package tp1.logic.gameobjects;

import tp1.logic.Position;
import tp1.view.Messages;

public class Land
{
	//atributos
	private Position pos;
	
	//constructor
	public Land(Position pos) 
	{
		this.pos = pos;
	}
	
	//metodos
	public String getIcon() 
	{
		return Messages.LAND;	//devuelvo el icono de la tierra
	}	
	
	public boolean isInPosition(Position pos) 
	{
		return this.pos.equals(pos);	//llamo al metodo equals() sobreescrito de la clase Position
	}
	
	@Override
	public String toString()
	{
		return "Land " + this.pos;
	}
}

//Grupo 26: Nicolae Gabriel Caliman
package tp1.logic;

import java.util.ArrayList;
import java.util.List;

import tp1.logic.gameobjects.ExitDoor;
import tp1.logic.gameobjects.Goomba;
import tp1.logic.gameobjects.Land;
import tp1.logic.gameobjects.Mario;

public class GameObjectContainer {
	
	//atributos
	private List<Land> lands;
	private List<Goomba> goombas;
	private ExitDoor exitDoor;
	private Mario mario;

	//constructora
	public GameObjectContainer() {
		this.lands = new ArrayList<>();
		this.goombas = new ArrayList<>();
		this.mario = null;
		this.exitDoor = null;
	}
	
	//metodos	
	public void add(Land land) { this.lands.add(land); }
	public void add(Goomba goomba) { this.goombas.add(goomba); }
	public void add(Mario mario) { this.mario = mario; }
	public void add(ExitDoor exitDoor) { this.exitDoor = exitDoor; }
	
	public String positionToString(int col, int row)
	{		
		StringBuilder buffer = new StringBuilder();
		Position pos = new Position(row, col);
		
		for (Land land : lands) {
			if (land.isInPosition(pos)) 
			{
				buffer.append(land.getIcon());
			}
		}
		
		if (exitDoor.isInPosition(pos)) 
		{
			buffer.append(exitDoor.getIcon());
		}
				
		for (Goomba goomba : goombas) {
			if (goomba.isInPosition(pos)) 
			{
				buffer.append(goomba.getIcon());
			}
		}		
		
		if (mario.isInPosition(pos))
		{
			buffer.append(mario.getIcon());
		}
		
		return buffer.toString();
	}
	
	public void update()
	{
		//1º actualizamos a Mario
		this.mario.update();
		
		this.checkMarioInExit();
		
		//2º actualizo a los enemigos
		for (Goomba goomba : goombas) 
		{
			if (!goomba.isDead()) {
				goomba.update();	
			}
		}
		
		//verificar si hay colisiones tras el movimiento del goomba
		this.doInteractionsFrom(this.mario);
		
		//eliminar goombas muertos
		this.clean();
	}

	private void checkMarioInExit()
	{
		mario.interactWith(exitDoor);
	}
	
	//borrar goombas muertos de su lista
	private void clean() {
	    List<Goomba> goombasVivos = new ArrayList<>(); // nuevo arraylist solo con los que siguen vivos
	    for (Goomba goomba : goombas) {
	        if (!goomba.isDead()) {
	            goombasVivos.add(goomba);
	        }
	    }
	    goombas = goombasVivos; // sustituimos la lista original por la nueva
	}

	//comprobar si existe un land que ocupa esa posicion
	public boolean isSolid(Position pos) 
	{
		int i = 0;
		boolean solid = false;
		
		while(i < this.lands.size() && !solid)
		{
			if (this.lands.get(i).isInPosition(pos)) 
			{
				solid = true;	
			}
			
			++i;
		}
		
		return solid;
	}
	
	public void doInteractionsFrom(Mario mario)
	{
		for (Goomba goomba : goombas) {
			if(!goomba.isDead())
				mario.interactWith(goomba);
		}
	}
}

//Grupo 26: Nicolae Gabriel Caliman
package tp1.logic.gameobjects;

import tp1.logic.Action;
import tp1.logic.Game;
import tp1.logic.Position;
import tp1.view.Messages;

public class Goomba 
{
	//atributos
	private Position pos;
	private Game game;
	private Action action;
	private boolean dead;
	
	//constructora
	public Goomba(Game game, Position pos) 
	{
		this.game = game;
		this.pos = pos;
		this.action = Action.LEFT;	//inicialmente se mueve hacia la izquierda
		this.dead = false;	//inicialmente vivo
	}
	
	//metodos
	public String getIcon() 
	{
		return Messages.GOOMBA;	//devolver icono del GOOMBA
	}	
	
	//comprobar si goomba esta en la posicion pos
	public boolean isInPosition(Position pos)
	{
		return this.pos.equals(pos);
	}

	//actualizacion de goomba en la partida
	public void update() 
	{
		//ejecutar movimiento automatico del GOOMBA
		this.executeAutoMovement();	
	}
	
	//movimiento automatico de GOOMBA
	private void executeAutoMovement() 
	{
		//si GOOMBA se encuentra sobre un objeto solido
	    if (hasGroundBelow()) 
	    {
	    	//realizar movimiento automatico
	        moveGoombaHorizontal();
	    } 
	    else	//si no tiene suelo debajo 
	    {
	    	//cae hasta encontrar un objeto solido
	        moveGoombaDown();
	    }
	}
	
	private boolean hasGroundBelow() 
	{
		//calculo la posicion que hay debajo del goomba
	    Position posBelow = new Position(Action.DOWN, this.pos);
	    return game.isSolid(posBelow);	//true si la posicion de abajo contiene un objeto solido (LAND)
	}

	//ejecutar movimiento lateral del goomba
	private void moveGoombaHorizontal() 
	{
		//calculo la nueva posicion a la que se desplazaria el goomba
	    Position newPosition = new Position(this.action, this.pos);

	    //si sale por los bordes laterales o choca contra un objeto solido (LAND) lateralmente
	    if (newPosition.isOutOfBoardSides() || game.isSolid(newPosition)) {
	        // cambio de dirección; si LEFT -> RIGHT, si RIGHT -> LEFT
	        this.action = (this.action == Action.LEFT ? Action.RIGHT : Action.LEFT);
	    } 
	    else	//sino
	    {
	    	//confirmo la nueva posicion
	        this.pos = newPosition;
	    }
	}

	//ejecutar caida del goomba
	private void moveGoombaDown() 
	{
	    this.pos = new Position(Action.DOWN, this.pos);

	    //si sale del tablero por abajo
	    if (pos.isOutOfBoardBottom()) 
	    {
	    	//GOOMBA muere
	    	this.dies();
	    }
	}

	//goomba muere
	private void dies() 
	{		
		this.dead = true;
	}
	
	//representacion de goomba
	@Override
	public String toString()
	{
		return "Goomba "+ this.pos + " [" + (dead ? "dead]" : "alive] moving " + action);
	}

	//comportamiento de goomba cuando choca con Mario
	public boolean receiveInteraction(Mario mario) 
	{	
		this.dies();
		this.game.addPoints(100);
		return true;
	}

	public boolean isDead() 
	{
		return this.dead == true;
	}
}

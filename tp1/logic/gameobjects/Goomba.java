//Grupo 26: Nicolae Gabriel Caliman
package tp1.logic.gameobjects;

import tp1.logic.Action;
import tp1.logic.Game;
import tp1.logic.Position;
import tp1.view.Messages;

public class Goomba extends MovingObject{

	public Goomba(Game game, Position pos) 
	{
		super(game, pos);	//llamo al constructor de MovingObject que a su vez llama a GameObject
		this.dir = Action.LEFT;	//direccion inicial: LEFT
		this.isFalling = false;	//no cae inicialmente
	}
	
	@Override
	public boolean isSolid() {	return false; }	//goomba no es un objeto solido

	@Override
	public boolean interactWith(GameItem item) {
		 boolean canInteract = item.isInPosition(this.pos);
		 
		    if (canInteract) {
		        item.receiveInteraction(this); // << segundo despacho
		    }
		    
		    return canInteract;
	}

	@Override
	public boolean receiveInteraction(Land obj) { return false;	}	//no recibe interaccion por parte de land

	@Override
	public boolean receiveInteraction(ExitDoor obj) { return false;	}	//no recibe interaccion por parte de exit door

	@Override
	public boolean receiveInteraction(Mario obj) 
	{
		this.dead();				//goomba muere
		this.game.addPoints(100);	//player recibe +100 puntos
		
		return true;
	}

	@Override
	public boolean receiveInteraction(Goomba obj) {	return false; } //no recibe interaccion por parte de otro goomba
	
	@Override
	public String getIcon()	{ return Messages.GOOMBA;}	//icono de goomba

	@Override
	public void update() {
		//ejecutar movimiento automatico del GOOMBA
		this.executeAutoMovement();	
		
		this.game.doInteractionsFrom(this);
	}
	
	//movimiento automatico de GOOMBA
		private void executeAutoMovement() 
		{
			//si GOOMBA se encuentra sobre un objeto solido
		    if (hasGroundBelow()) 
		    {
		    	//realizar movimiento automatico
		        moveGoombaHorizontal();
		        this.isFalling = false;
		    } 
		    else	//si no tiene suelo debajo 
		    {
		    	//cae hasta encontrar un objeto solido
		        moveGoombaDown();
		        this.isFalling = true;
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
		    Position newPosition = new Position(this.dir, this.pos);

		    //si sale por los bordes laterales o choca contra un objeto solido (LAND) lateralmente
		    if (newPosition.isOutOfBoardSides() || game.isSolid(newPosition)) {
		        // cambio de dirección; si LEFT -> RIGHT, si RIGHT -> LEFT
		        this.dir = (this.dir == Action.LEFT ? Action.RIGHT : Action.LEFT);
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
		    	this.dead();	//llamo a dead() de la clase GameObject.java
		    }
		}	
		
		//representacion de goomba
		@Override
		public String toString()
		{
			return "Goomba " + (this.isAlive() ? "[dead]" : "[alive]") + 
					this.pos + (this.isInAir() ? " falling": " not falling") + 
					"moving " + this.dir;
		}
}

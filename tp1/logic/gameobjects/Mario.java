//Grupo 26: Nicolae Gabriel Caliman
package tp1.logic.gameobjects;

import java.util.ArrayList;
import java.util.List;

import tp1.logic.Action;
import tp1.logic.ActionList;
import tp1.logic.Game;
import tp1.logic.Position;
import tp1.view.Messages;

public class Mario 
{
	//atributos
	private Game game;
	private Position pos;	
	private boolean isBig;
	private Action action;
	private ActionList actionList;	
	private boolean isFalling;
	
	//constructor
	public Mario(Game game, Position pos) 
	{
		this.game = game;
		this.pos = pos;
		isBig = true;
		this.action = Action.RIGHT;	//movimiento inicial
		this.actionList = new ActionList();	//lista de acciones
		isFalling = false;
	}
	
	//metodos
	
	/**
	 *  Implements the automatic update	
	 */
	public void update() {		
		Position prevPos = pos;
		// 1ºaplicar acciones del jugador a Mario
		actionList.processActions(this);

		//si Mario no se ha movido con las acciones del usuario
		if(this.pos.equals(prevPos)) 
		{
			//2º aplicar movimiento automatico
			this.executeAutoMovement();	
		}		
		
		//3ºcolision con otros objetos
		game.doInteractionsFrom(this);
	}
	
	private void executeAutoMovement()
	{
		//si Mario se encuentra sobre un objeto solido
	    if (hasGroundBelow()) 
	    {
	    	//realizar movimiento automatico
	        moveMarioHorizontal();
	        isFalling = false;
	    } 
	    else	//sino 
	    {
	    	//cae
	        moveMarioDown();
	        isFalling = true;
	    }		
	}
	
	private boolean hasGroundBelow() {
	    Position posBelow = new Position(Action.DOWN, this.pos);
	    return game.isSolid(posBelow);
	}

	private void moveMarioHorizontal() {
	    Position newPosition = new Position(this.action, this.pos);

	    if (newPosition.isOutOfBoardSides() || game.isSolid(newPosition)) {
	        // cambiar dirección si toca pared
	        this.action = (this.action == Action.LEFT ? Action.RIGHT : Action.LEFT);
	    } else {
	        this.pos = newPosition;
	    }
	}

	private void moveMarioDown() {
	    Position posBelow = new Position(Action.DOWN, this.pos);
	    this.pos = posBelow;

	    if (this.pos.isOutOfBoardBottom())
	    {
	    	this.isBig = false;
	        game.marioDies();
	    }
	}

	public void addAction(Action action)
	{
		this.actionList.add(action);
	}
	
	 public String getIcon() {
		 String icon = null;
		 
         switch (this.action) {
             case LEFT:
                 icon = Messages.MARIO_LEFT;
                 break;
             case STOP:
                 icon = Messages.MARIO_STOP;
                 break;
             default:
                 icon = Messages.MARIO_RIGHT;
                 break;
         }
         
         return icon;
     }

	 //lo llamo desde isInPosition()
		private List<Position> occupiedPositions() {
			// lista para guardar las posiciones que ocupa Mario
			List<Position> occupiedPositions = new ArrayList<>();

			occupiedPositions.add(pos);
			// si Mario es grande
			if (this.isBig) {
				// guardo tambien la posicion de arriba
				Position posAbove = new Position(Action.UP, pos);
				occupiedPositions.add(posAbove);
			}
			
			return occupiedPositions;	//devuelvo la lista de posiciones que ocupa Mario
		}
	 
		public boolean isInPosition(Position p) 
		{
		    boolean inPosition = false;
		    List<Position> positions = occupiedPositions();	//posiciones que ocupa Mario
		    int i = 0;
		    
		    if (this.game.numLives() > 0) {

			    // mientras queden posiciones y aún no haya coincidido
			    while (i < positions.size() && !inPosition) 
			    {
			    	//si la posicion que busco (p) coincide con alguna de la lista
			    	if(positions.get(i).equals(p)) 
			    	{
			    		inPosition = true;	//Mario esta en esa posicion
			    	}
			        
			        ++i;
			    }		
			}
		    
		    return inPosition;
		}


	@Override
	public String toString()
	{
		return " Mario " + pos + ((this.isBig == true) ? " BIG ":" TINY ") + "moving " + this.action;
	}
	
	private void applyActionLeftRight(Action act)
	{
		Position newPos = new Position(act, pos);
        if (!game.isSolid(newPos) && !newPos.isOutOfBoardSides()) {
            this.action = act; // cambia la dirección horizontal
            pos = newPos;
        }
        else if (game.isSolid(newPos))
        {
        	this.action = act == Action.RIGHT ? Action.LEFT : Action.RIGHT;
		}
	}
	
	private void applyActionDown(Action act)
	{
		Position below = new Position(act, pos);

		if (game.isSolid(below)) {
			// está en el suelo → STOP
			this.action = Action.STOP;
		} else {
			// está en el aire → cae hasta el suelo
			isFalling = true;
			// mientras que lo que haya debajo de Mario no sea solido o Mario no se salga
			// del tablero
			while (!game.isSolid(below) && !below.isOutOfBoardBottom()) {
				pos = below;
				below = new Position(act, pos);
			}
			if (below.isOutOfBoardBottom()) {
				this.game.marioDies();
			}
		}
	}
	
	private void applyActionUp(Action act) 
	{
        Position upPos = new Position(act, pos);
        if (!game.isSolid(upPos)) {
            pos = upPos;
        }
	}

	public void applyAction(Action act) {
	    switch (act) {
	        case LEFT:
	        case RIGHT:
	            this.applyActionLeftRight(act);
	            break;

	        case UP:
	        	this.applyActionUp(act);
	            break;

	        case DOWN:
	        	this.applyActionDown(act);
	            break;

	        case STOP:
	            this.action = act;
	            break;
	    }
	}
	
	private void handleGoombaCollision(Goomba goomba, Position position) {
	    if (goomba.isInPosition(position) && isFalling) {
	        goomba.receiveInteraction(this);
	    } else if (goomba.isInPosition(position) && !isFalling) {
	        goomba.receiveInteraction(this);
	        
	        if (this.isBig) {
	            this.isBig = false;
	        } else {
	            this.game.marioDies();
	        }
	    }
	}

	
	public boolean interactWith(Goomba goomba) {		
	    //si es grande
		if (this.isBig) {
			for (Position position : this.occupiedPositions()) {
				this.handleGoombaCollision(goomba, position);
			}
		}
		
		else
		{
			this.handleGoombaCollision(goomba, this.pos);
		}
		
	    return true;
	}
	
	public boolean interactWith(ExitDoor exitDoor)
	{		
		//si mario se encuentra en la misma posicion que la puerta de salida
		if (exitDoor.isInPosition(pos)) 
		{
			//invoco al metodo marioExited()
			game.marioExited();
		}
		
		return true;
	}
}

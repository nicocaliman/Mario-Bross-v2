//Grupo 26: Nicolae Gabriel Caliman
package tp1.logic.gameobjects;

import java.util.ArrayList;
import java.util.List;

import tp1.logic.Action;
import tp1.logic.ActionList;
import tp1.logic.Game;
import tp1.logic.Position;
import tp1.view.Messages;

public class Mario extends MovingObject{
	
	private boolean isBig;
	private ActionList actionList; 
	
	public Mario(Game game, Position pos) {
		super(game, pos);
		this.dir = Action.RIGHT;	//movimiento inicial
		this.actionList = new ActionList();	//lista de acciones
		this.isFalling = false;
		this.isBig = true;
	}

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
	
	//comprobar si tiene suelo debajo
	private boolean hasGroundBelow() {
	    Position posBelow = new Position(Action.DOWN, this.pos);
	    return game.isSolid(posBelow);
	}

	//mover a Mario horizontalmente
	private void moveMarioHorizontal() {
	    Position newPosition = new Position(this.dir, this.pos);

	    if (newPosition.isOutOfBoardSides() || game.isSolid(newPosition)) {
	        // cambiar dirección si toca pared
	        this.dir = (this.dir == Action.LEFT ? Action.RIGHT : Action.LEFT);
	    } else {
	        this.pos = newPosition;
	    }
	}

	//mover a Mario hacia abajo
	private void moveMarioDown() {
	    Position posBelow = new Position(Action.DOWN, this.pos);
	    this.pos = posBelow;

	    if (this.pos.isOutOfBoardBottom())
	    {
	    	this.isBig = false;
	        game.marioDies();
	    }
	}

	//agregar accion a la lista de acciones de Mario
	public void addAction(Action action)
	{
		this.actionList.add(action);
	}
	
	//icono de Mario
	 public String getIcon() {
		 String icon = null;
		 
         switch (this.dir) {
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
	 
		@Override
		public boolean isInPosition(Position p) 
		{
		    boolean inPosition = false;
		    List<Position> positions = occupiedPositions();	//posiciones que ocupa Mario
		    int i = 0;
		    
		    if(this.isAlive())
		    {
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
		
		private void applyActionLeftRight(Action act)
		{
			Position newPos = new Position(act, pos);
	        if (!game.isSolid(newPos) && !newPos.isOutOfBoardSides()) {
	            this.dir = act; // cambia la dirección horizontal
	            pos = newPos;
	        }
	        else if (game.isSolid(newPos))
	        {
	        	this.dir = act == Action.RIGHT ? Action.LEFT : Action.RIGHT;
			}
		}
		
		private void applyActionDown(Action act)
		{
			Position below = new Position(act, pos);

			if (game.isSolid(below)) {
				// está en el suelo → STOP
				this.dir = Action.STOP;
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
			isFalling = true;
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
		            this.dir = act;
		            break;
		    }
		}
		

	@Override
	public boolean interactWith(GameItem item) {
		 boolean canInteract = false;
		 int i = 0;
		 
		 while(i < this.occupiedPositions().size() && !canInteract)
		 {
			 if (item.isInPosition(this.occupiedPositions().get(i)))
				canInteract = true;
			 
			 ++i;
		 }
		 
		    if (canInteract) {
		        item.receiveInteraction(this); // << segundo despacho
		    }
		    
		    return canInteract;
	}

	@Override
	public boolean receiveInteraction(Land obj) {return false; } //no recibe interaccion por parte de land

	@Override
	//la puerta es estatica, por lo que es exit door quien recibe la interaccion 
	//y quien decide que el game acaba
	public boolean receiveInteraction(ExitDoor obj) { return true; } 

	@Override
	public boolean receiveInteraction(Mario obj) { return false; } //no recibe interaccion por parte de Mario

	@Override
	public boolean receiveInteraction(Goomba obj) {
		 //si es grande
		if (this.isBig) {
			for (Position position : this.occupiedPositions()) {
				if(obj.isInPosition(position))
					this.handleGoombaCollision(obj, position);
			}
		}
		
		else
		{
			this.handleGoombaCollision(obj, this.pos);
		}		

		return true;
	}
	
	private void handleGoombaCollision(Goomba goomba, Position position) {
		if (!goomba.isInAir()) {
			if (this.isBig) {
				if(!this.isInAir())
					this.isBig = false;
			}
			else
				this.game.marioDies();
		}
		else {
			if (this.isBig) {

				this.isBig = false;
				if(!this.isInAir()) {
					goomba.receiveInteraction(this);
				}
			}
			else
				this.game.marioDies();
		}
	}
	
	@Override
	public String toString()
	{
		return " Mario " + (this.isAlive() ? "[alive] ":"[dead] ") +
				pos + ((this.isBig == true) ? " BIG ":" TINY ") + 
				"moving " + this.dir;
	}
}

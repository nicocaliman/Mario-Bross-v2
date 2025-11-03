//Grupo 26: Nicolae Gabriel Caliman
package tp1.logic;

/**
 * Represents the allowed actions in the game
 *
 */
public enum Action 
{
	LEFT(-1,0), RIGHT(1,0), DOWN(0,1), UP(0,-1), STOP(0,0);
	
	private int x;
	private int y;
	
	private Action(int x, int y) {
		this.x=x;
		this.y=y;
	}
	
	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	//parsear desde controller las acciones introducidas por el jugador
	public static Action parse(String input) 
	{
		//hago lo mismo que en Controller.java para habilitar tanto mayusculas como minusculas, o la combinacion de ambas
		  String s = input.toLowerCase();
		  Action action;
		  
		  //parsear accion
	        switch (s) {
	            case "left":
	            case "l":
	                action = LEFT;
	                break;
	            case "right":
	            case "r":
	                action = RIGHT;
	                break;
	            case "up":
	            case "u":
	                action = UP;
	                break;
	            case "down":
	            case "d":
	                action = DOWN;
	                break;
	            case "stop":
	            case "s":
	                action = STOP;
	                break;
	            default:
	                action = null;	//si es una accion extraña, devuelvo null
	                break;
	        }
	        
	        return action;
	}	
}

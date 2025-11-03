//Grupo 26: Nicolae Gabriel Caliman
package tp1.logic;

import tp1.logic.gameobjects.*;

public class Game 
{
	//ATRIBUTOS
	public static final int DIM_X = 30;
	public static final int DIM_Y = 15;

	private int nLevel;
	private int remainingTime;
	private int points;
	private int lives;
	private GameObjectContainer gameObjects;
	private Mario mario;
	private boolean quitGame;
	private boolean playerWins;
	
	//CONSTRUCTORA
	public Game(int nLevel) 
	{
		this.playerWins = false;
		this.quitGame = false;
		this.lives = 3;
		this.reset(nLevel);
	}
	
	//METODOS

	//llamar a positionToString() del GameObjectContainer.java para recorrer todas las listas y objetos y poder pintar el tablero
	public String positionToString(int col, int row) {	return this.gameObjects.positionToString(col, row);	}

	//el jugador gana si no decide salir del juego y si acaba con mas de 0 vidas
	public boolean playerWins() { return (this.playerWins == true) && (this.lives > 0);	}

	//el jugador pierde la partida si no le quedan vidas
	public boolean playerLooses() {	return this.lives == 0;	}

	//tiempo restante
	public int remainingTime() { return this.remainingTime;	}

	//puntos actuales
	public int points() { return this.points; }

	//vidas actuales
	public int numLives() {	return this.lives; }

	@Override
	public String toString() {
	    StringBuilder sb = new StringBuilder();
	    sb.append("Game:").append(System.lineSeparator());
	    sb.append(" Level: ").append(nLevel).append(System.lineSeparator());
	    sb.append(" Remaining Time: ").append(remainingTime).append(System.lineSeparator());
	    sb.append(" Points: ").append(points).append(System.lineSeparator());
	    sb.append(" Lives: ").append(lives).append(System.lineSeparator());
	    sb.append(" Mario: ").append(mario).append(System.lineSeparator());
	    sb.append(" Finished: ").append(isFinished()).append(System.lineSeparator());
	    sb.append(" Player Wins: ").append(playerWins()).append(System.lineSeparator());
	    sb.append(" Player Loses: ").append(playerLooses()).append(System.lineSeparator());
	    return sb.toString();
	}

	
	//nivel 0 
	private void initLevel0() {
		this.nLevel = 0;
		
		// 1. Mapa
		gameObjects = new GameObjectContainer();
		for(int col = 0; col < 15; col++) {
			gameObjects.add(new Land(new Position(13,col)));
			gameObjects.add(new Land(new Position(14,col)));		
		}

		gameObjects.add(new Land(new Position(Game.DIM_Y-3,9)));
		gameObjects.add(new Land(new Position(Game.DIM_Y-3,12)));
		for(int col = 17; col < Game.DIM_X; col++) {
			gameObjects.add(new Land(new Position(Game.DIM_Y-2, col)));
			gameObjects.add(new Land(new Position(Game.DIM_Y-1, col)));		
		}

		gameObjects.add(new Land(new Position(9,2)));
		gameObjects.add(new Land(new Position(9,5)));
		gameObjects.add(new Land(new Position(9,6)));
		gameObjects.add(new Land(new Position(9,7)));
		gameObjects.add(new Land(new Position(5,6)));
		
		// Salto final
		int tamX = 8;//, tamY= 8;
		int posIniX = Game.DIM_X-3-tamX, posIniY = Game.DIM_Y-3;
		
		for(int col = 0; col < tamX; col++) {
			for (int fila = 0; fila < col+1; fila++) {
				gameObjects.add(new Land(new Position(posIniY- fila, posIniX+ col)));
			}
		}

		gameObjects.add(new ExitDoor(new Position(Game.DIM_Y-3, Game.DIM_X-1)));

		// 3. Personajes
		this.mario = new Mario(this, new Position(Game.DIM_Y-3, 0));
		gameObjects.add(this.mario);

		gameObjects.add(new Goomba(this, new Position(0, 19)));		
	}
	
	//nivel 1
	private void initLevel1() 
	{
		//reutilizo el codigo de initLevel0() para no repetir codigo
		this.initLevel0();
		this.nLevel = 1;
		
		gameObjects.add(new Goomba(this, new Position(4, 6)));
		gameObjects.add(new Goomba(this, new Position(12, 6)));
		gameObjects.add(new Goomba(this, new Position(12, 8)));
		gameObjects.add(new Goomba(this, new Position(10, 10)));
		gameObjects.add(new Goomba(this, new Position(12, 11)));
		gameObjects.add(new Goomba(this, new Position(12, 14)));
	}

	public void reset() { this.reset(nLevel); }
	
	public void reset(int numLevel) 
	{
		this.remainingTime = 100;
		this.gameObjects = new GameObjectContainer();
		
		//cargar nivel numLevel de nuevo 
		this.loadLevel(numLevel);
	}
	
	//funcion privada para resetear la partida correspondiente (depende de numLevel)
	private void loadLevel(int numLevel)
	{		
		//si el nivel es 0
		if (numLevel == 0)
			this.initLevel0();
				
		//si el nivel es 1
		else if(numLevel == 1)
			this.initLevel1();
				
		//si no existe el nivel, muestro el mapa actual
		else
			this.reset();
	}
	
	//actualizar game
	public void update()
	{
		this.remainingTime--;
		this.gameObjects.update(); //llamo a update() de la clase GameObjectContainer
	}
	
	public void marioExited()
	{
		//sumo los puntos del jugador 
		this.addPoints(this.remainingTime() * 10);
		this.remainingTime = 0;
		this.playerWins = true;	
	}

	//el jugador decide terminar el juego (comando exit)
	public void quitGame() { this.quitGame = true; }

	//el juego acaba si el jugador decide acabar la partida (quit = true)
	// si el numero de vidas de Mario es 0 (lives = 0)
	//o si Mario ha llegado a la puerta de salida
	public boolean isFinished() { return this.playerQuits() || this.playerLooses() || this.playerWins(); }

	//comprobar si el jugador abandona (activa comando exit)
	private boolean playerQuits() {	return (this.quitGame == true);	}
	
	//recorrer lista de lands para saber si la posicion pos es solida
	public boolean isSolid(Position pos) {	return this.gameObjects.isSolid(pos); }
	
	//agregar accion a la lista de acciones de mario
	public void addAction(Action act) { this.mario.addAction(act);	}
	
	public void doInteractionsFrom(Mario mario)	{ this.gameObjects.doInteractionsFrom(mario); }

	//agregar i puntos al total de puntos 
	public void addPoints(int i) { this.points += i; }

	//actualizar game tras la muerte de mario
	public void marioDies() 
	{
		//restar vidas a mario
	    this.lives--;
	    if (this.lives > 0)
	        this.reset(this.nLevel); // reinicia el nivel actual
	    	    
	    //si <= 0, playerLooses() = true 
	}
}
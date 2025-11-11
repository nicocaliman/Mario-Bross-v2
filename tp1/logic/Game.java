//Grupo 26: Nicolae Gabriel Caliman
package tp1.logic;
import tp1.logic.gameobjects.ExitDoor;
import tp1.logic.gameobjects.GameItem;
import tp1.logic.gameobjects.Goomba;
import tp1.logic.gameobjects.Land;
import tp1.logic.gameobjects.Mario;

public class Game implements GameModel, GameStatus, GameWorld{

	public static final int DIM_X = 30;
	public static final int DIM_Y = 15;
	
	private GameObjectContainer gameObjects;
	private int remainingTime;
	private int points;
	private int lives;
	private boolean quitGame;
	private boolean playerWins;
	private Mario mario;
	private int nLevel;
	
	public Game(int nLevel)
	{
		this.playerWins = false;
		this.quitGame = false;
		this.lives = 3;
		this.reset(nLevel);
	}
	
	//////////////////////////////////////////////////////////////////////////////////////////
	//METODOS DE GAME STATUS
	@Override
	public int remainingTime() { return this.remainingTime;	}	//tiempo restante

	@Override
	public int points() { return this.points; }	//puntos totales

	@Override
	public int numLives() {	return this.lives; }	//vidas restantes
	

	
	//llamar a positionToString() del GameObjectContainer.java para recorrer todas las listas
	//y objetos y poder pintar el tablero
	@Override
	public String positionToString(int col, int row) {

		Position pos = new Position(row, col);
		
		return this.gameObjects.postitionToString(pos);
	}
	
	@Override
	//el jugador gana si no decide salir del juego y si acaba con mas de 0 vidas
	public boolean playerWins() { return (this.playerWins == true) && (this.lives > 0); }
	
	@Override
	//el jugador pierde la partida si no le quedan vidas
	public boolean playerLoses() {	return this.lives == 0; }

	//////////////////////////////////////////////////////////////////////////////////////////
	//METODOS DE GAME MODEL
	@Override
	public boolean isFinished() {	return this.quitGame() || this.playerLoses() || this.playerWins(); }

	@Override
	public void exit() { this.quitGame = true; } //el jugador abandona la partida 

	@Override
	public void update() {
		this.remainingTime--;
		this.gameObjects.update(); //llamo a update() de la clase GameObjectContainer		
	}

	@Override
	public void reset() { this.reset(this.nLevel);}
	
	@Override
	public void reset(int numLevel)
	{
		this.remainingTime = 100;
		this.gameObjects = new GameObjectContainer();
		
		//cargar nivel numLevel de nuevo 
		this.loadLevel(numLevel);
	}
	
	@Override
	public void addAction(Action act)
	{
		this.mario.addAction(act);
	}
	
/////////////////////////////////////////////////////////////////////////////////////////////
///METODOS GAME WORLD

	@Override
	public boolean isSolid(Position pos) { return this.gameObjects.isSolid(pos); }

	@Override
	public void doInteractionsFrom(GameItem gameItem) { this.gameObjects.doInteractionsFrom(gameItem); }

	@Override
	//agregar i puntos al total de puntos
	public void addPoints(int i) { this.points += i; }

	@Override
	//actualizar game tras la muerte de mario
	public void marioDies() 
	{
		//restar vidas a mario
	    this.lives--;
	    if (this.lives > 0)
	        this.reset(this.nLevel); // reinicia el nivel actual
	    
	    //si <= 0, playerLooses() = true	
	    else
	    	mario.dead();	
	}

	@Override
	public void marioExited() 
	{
		//sumo los puntos del jugador 
		this.addPoints(this.remainingTime() * 10);
		this.remainingTime = 0;
		this.playerWins = true;	
	}
	
///////////////////////////////////////////////////////////////////////////////////////////	
//METODOS PRIVADOS
	
	//nivel 0
	private void initLevel0() {
		this.nLevel = 0;
		this.remainingTime = 100;
		
		// 1. Mapa
		gameObjects = new GameObjectContainer();
		for(int col = 0; col < 15; col++) {
			gameObjects.add(new Land(this, new Position(13,col)));
			gameObjects.add(new Land(this, new Position(14,col)));		
		}

		gameObjects.add(new Land(this, new Position(Game.DIM_Y-3,9)));
		gameObjects.add(new Land(this, new Position(Game.DIM_Y-3,12)));
		for(int col = 17; col < Game.DIM_X; col++) {
			gameObjects.add(new Land(this, new Position(Game.DIM_Y-2, col)));
			gameObjects.add(new Land(this, new Position(Game.DIM_Y-1, col)));		
		}

		gameObjects.add(new Land(this, new Position(9,2)));
		gameObjects.add(new Land(this, new Position(9,5)));
		gameObjects.add(new Land(this, new Position(9,6)));
		gameObjects.add(new Land(this, new Position(9,7)));
		gameObjects.add(new Land(this, new Position(5,6)));
		
		// Salto final
		int tamX = 8; //tamY= 8;
		int posIniX = Game.DIM_X-3-tamX, posIniY = Game.DIM_Y-3;
		
		for(int col = 0; col < tamX; col++) {
			for (int fila = 0; fila < col+1; fila++) {
				gameObjects.add(new Land(this, new Position(posIniY- fila, posIniX+ col)));
			}
		}

		gameObjects.add(new ExitDoor(this, new Position(Game.DIM_Y-3, Game.DIM_X-1)));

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
		
	//funcion privada para resetear la partida correspondiente (depende de numLevel)
		private void loadLevel(int numLevel)
		{		
			//si el nivel es 0
			if (numLevel == 0)
				this.initLevel0();
					
			//si el nivel es 1
			else if(numLevel == 1)
				this.initLevel1();
		}
		
		private boolean quitGame() { return this.quitGame;	}
		
	//////////////////////////////////////////////////////////////////////////////////////////////////
	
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
		    sb.append(" Player Loses: ").append(playerLoses()).append(System.lineSeparator());
		    return sb.toString();
		}
}

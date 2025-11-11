//Grupo 26: Nicolae Gabriel Caliman
package tp1.logic;

//proporciona datos para renderizar y mostrar el estado del juego (mapa, puntos, vidas...)
//Es para la vista
public interface GameStatus {

	public String positionToString(int col, int row);	//obtiene el icono del objeto en una posicion del mapa
	public boolean playerWins();						//verifica si el jugador gano
	public boolean playerLoses();						//verifica si el jugador perdio
	public int numLives();								//vidas actuales
	public int points();								//puntos actuales
	public int remainingTime();							//tiempo restante
}

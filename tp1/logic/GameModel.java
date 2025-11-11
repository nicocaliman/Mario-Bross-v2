//Grupo 26: Nicolae Gabriel Caliman
package tp1.logic;

//Permite al controlador y 
//comandos gestionar el flujo del juego (actualizar, resetear, agregar acciones)
public interface GameModel {
	public boolean isFinished();		//condicion del controlador
	public void update();				//Comando update
	public void reset();				//comando reset sin parametros
	public void reset(int numLevel);	//comando reset con parametros
	public void exit();					//comando exit
	public void addAction(Action act);	//comando action
}

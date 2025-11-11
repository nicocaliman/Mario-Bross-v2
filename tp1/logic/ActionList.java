//Grupo 26: Nicolae Gabriel Caliman
package tp1.logic;

import java.util.ArrayList;
import java.util.List;

import tp1.logic.gameobjects.Mario;

public class ActionList 
{
	//atributos
	private List<Action> actionList;
	
	//constructora
	public ActionList()
	{
		this.actionList = new ArrayList<>();
	}
	
	//metodos

    // añade una acción al final de la lista
    public void add(Action act) 
    {
        actionList.add(act);
    }
    
    //vaciar lista de acciones
    public void clear()
    {
        actionList.clear();
    }
    
    //procesar las acciones de mario
    public void processActions(Mario mario) 
    {
        Action firstHorizontal = null;
        Action firstVertical = null;
        int horizontalCount = 0;
        int verticalCount = 0;

        //recorrer lista de acciones establecida por el jugador
        for (Action act : actionList) {
            switch (act) {
                case LEFT:
                case RIGHT:
                	//si es la primera accion horizontal
                    if (firstHorizontal == null) {
                        firstHorizontal = act;
                    }
                    
                    if (act == firstHorizontal && horizontalCount < 4) {
                    	mario.applyAction(act);
                        horizontalCount++;
                    }
                    // si es la opuesta, se ignora
                    break;

                case UP:
                case DOWN:
                    if (firstVertical == null) {
                        firstVertical = act;
                    }
                    if (act == firstVertical && verticalCount < 4) {
                    	mario.applyAction(act);
                        verticalCount++;
                    }
                    break;

                case STOP:
                	mario.applyAction(Action.STOP);
                    break;
            }
        }
		
		this.actionList.clear();	//dejar la lista vacia para la siguiente accion
    }
}

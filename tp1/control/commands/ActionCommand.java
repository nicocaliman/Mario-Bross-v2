//Grupo 26: Nicolae Gabriel Caliman
package tp1.control.commands;

import java.util.ArrayList;
import java.util.List;

import tp1.logic.Action;
import tp1.logic.GameModel;
import tp1.view.GameView;
import tp1.view.Messages;

public class ActionCommand extends AbstractCommand{
	
	private static final String NAME = Messages.COMMAND_ACTION_NAME;
	private static final String SHORTCUT = Messages.COMMAND_ACTION_SHORTCUT;
	private static final String DETAILS = Messages.COMMAND_ACTION_DETAILS;
	private static final String HELP = Messages.COMMAND_ACTION_HELP;
	
	private List<Action> actionList;
	
	public ActionCommand()
	{
		super(NAME, SHORTCUT, DETAILS, HELP);
		actionList = new ArrayList<>();
	}

	@Override
	public void execute(GameModel game, GameView view) {
		
		//agregar todas las acciones almacenadas a la lista de acciones de mario
		for (Action action : actionList) {
			game.addAction(action);	
		}		
		
		this.actionList.clear();	//limpiamos lista para la proxima vez que se pida este comando ActionCommand
		
		//actualizar game
		game.update();
		
		//mostrar tablero actualizado
		view.showGame();
	}

	@Override
	public Command parse(String[] commandWords) 
	{
		Command c = null;
		
		//si el comando introducido coincide con el name/shortcut de ACTION 
		//y la longitud del array de strings es >= 2 (a [u|d|r|l])
		if (this.matchCommandName(commandWords[0]) && commandWords.length > 1) {
			for(int i = 1; i < commandWords.length; ++i) 
			{
				//parsear accion
				Action action = Action.parse(commandWords[i]);
				
				//si se reconoce la accion 
				if (action != null) {
					this.actionList.add(action);	//agregar a la lista de acciones del objeto ActionCommand
				}
			}
			
			c = this;
		}
		
		return c;
	}
	
	
}

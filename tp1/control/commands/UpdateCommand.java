//Grupo 26: Nicolae Gabriel Caliman
package tp1.control.commands;

import tp1.logic.GameModel;
import tp1.view.GameView;
import tp1.view.Messages;

public class UpdateCommand extends NoParamsCommand{
	
	private static final String NAME = Messages.COMMAND_UPDATE_NAME;
	private static final String SHORTCUT = Messages.COMMAND_UPDATE_SHORTCUT;
	private static final String DETAILS = Messages.COMMAND_UPDATE_DETAILS;
	private static final String HELP = Messages.COMMAND_UPDATE_HELP;
	 
	public UpdateCommand()
	{
		super(NAME, SHORTCUT, DETAILS, HELP);
	}

	@Override
	public void execute(GameModel game, GameView view) {
		game.update();	//actualizar juego
		view.showGame();	//mostramos el game despues de actualizar		
	}
	
	@Override
	//sobreescribo matchCommandName para que se reconozca "" como el comando update
	protected boolean matchCommandName(String name) {
		return super.matchCommandName(name) //coincide el name y el shortcut
				||  name.isBlank();	//si el string esta vacio = ""
	}
}

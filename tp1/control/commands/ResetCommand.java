//Grupo 26: Nicolae Gabriel Caliman
package tp1.control.commands;

import tp1.logic.GameModel;
import tp1.view.GameView;
import tp1.view.Messages;

public class ResetCommand extends AbstractCommand{
	
	private static final String NAME = Messages.COMMAND_RESET_NAME;
	private static final String SHORTCUT = Messages.COMMAND_RESET_SHORTCUT;
	private static final String DETAILS = Messages.COMMAND_RESET_DETAILS;
	private static final String HELP = Messages.COMMAND_RESET_HELP;
	
	private int nLevel;
	private boolean hasLevel;
	
	public ResetCommand()
	{
		super(NAME, SHORTCUT, DETAILS, HELP);	// AbstractCommand(String name, String shorcut, String details, String help)
	}
	
	//Constructor privado que hace uso del constructor publico para iniciarse
	private ResetCommand(int nLevel)
	{
		this();
		this.nLevel = nLevel;
		hasLevel = true;
	}

	@Override
	public void execute(GameModel game, GameView view) {
		//si el reset no tiene parametro adicional
		if (!hasLevel) {
			game.reset();	//resetear game
			view.showGame();	//mostrar tablero reseteado
		}
		//si el reset tiene parametro adicional
		else
		{
			//si los niveles son 0 o 1
			if (this.nLevel == 0 || this.nLevel == 1) {
				game.reset(nLevel);	//resetear el nivel X
				view.showGame();	//mostrar tablero reseteado con el nivel X
			}
			
			//en caso contrario
			else	
				view.showError(Messages.INVALID_LEVEL_NUMBER);
		}		
	}

	@Override
	public Command parse(String[] commandWords) {
		Command c = null;
		
		//si el comando introducido por linea coincide con el name | shortcut de algun comando de la lista de comandos
		//y la longitud del array de Strings es 1 o 2 {(reset x) | (resets)}
		if (this.matchCommandName(commandWords[0]))
		{
			//si no tiene parametro adicional
			if (commandWords.length == 1) 
			{
				c = new ResetCommand();
			}
			
			//si tiene parametro adicional (length() = 2)
			else if(commandWords.length == 2)	
			{
				int nLevel = Integer.parseInt(commandWords[1]);		//hace falta un try-catch aqui por si se pasa una letra			
				c = new ResetCommand(nLevel);				
			}
		}
		
		return c;
	} 	
}

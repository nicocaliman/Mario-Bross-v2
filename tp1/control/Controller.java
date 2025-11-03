//Grupo 26: Nicolae Gabriel Caliman
package tp1.control;

import tp1.logic.Action;
import tp1.logic.Game;
import tp1.view.GameView;
import tp1.view.Messages;

/**
 * Accepts user input and coordinates the game execution logic
 */
public class Controller 
{
	private Game game;
	private GameView view;

	public Controller(Game game, GameView view)
	{
		this.game = game;
		this.view = view;
	}

	/**
	 * Runs the game logic, coordinate Model(game) and View(view)
	 * 
	 */
		public void run() 
		{	
			view.showWelcome();	//MarioBross 1.0
	
			view.showGame();	//3 variables + tablero
			
			//mientras la partida no finalice: (no se sale de la partida) + (mario no muere) + (Mario no llega a la puerta de salida)
			while (!game.isFinished())
			{	
				String[] command = view.getPrompt();	//Command >
				this.executeCommand(command);	//ejecutar comando
			}
	
			view.showEndMessage();
		}

	private void executeCommand(String[] command) 
	{
		// pillo el primer elemento del array de String y lo convierto en
		// minuscula/s
		String s = command[0].toLowerCase();
		
		//parsear comando
		switch (s) {
		case "a":
		case "action":
			this.executeActionCommand(command);	//action
			break;

		case "":
		case "u":
		case "update":
			this.executeUpdateCommand(command);		//update
			break;

		case "reset":
		case "r":
			this.executeResetCommand(command);	//reset
			break;

		case "help":
		case "h":
			this.executeHelpCommand(command);	//help
			break;

		case "e":
		case "exit":
			this.executeExitCommand(command);	//exit
			break;

		default:
			view.showError(Messages.UNKNOWN_COMMAND.formatted(command[0]));	//comando desconocido
			break;
		}
	}
	
	//ejecutar comando EXIT
	private void executeExitCommand(String[] command)
	{
		if (command.length != 1)
			view.showError(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
		
		else
			game.quitGame();	//el juego termina		
	}

	//ejecutar comando UPDATE
	private void executeUpdateCommand(String[] command)
	{		
		if (command.length != 1)
			view.showError(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
		else 
		{
			game.update();
			view.showGame();	
		}		
	}

	//ejecutar comando HELP
	private void executeHelpCommand(String[] command) {
		if (command.length != 1)
			view.showError(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
		else
			view.showMessage(Messages.HELP);	//mostrar lista de comandos		
	}

	//ejecutar comando ACTION
	private void executeActionCommand(String[] command)
	{		
		if (command.length < 2) {
			view.showError(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
		}
		
		else 
		{
			//recorrer lista de acciones
			for (int i = 1; i < command.length; i++) 
			{
				Action action = Action.parse(command[i]);	//devolver enum(Action -> LEFT, RIGHT, DOWN, UP)
				
				//si la accion es extraña (no es LEFT, RIGHT, DOWN, UP)
				if (action == null)
				{
					view.showError(Messages.UNKNOWN_ACTION.formatted(command[i]));						
				}
				
				//si la accion es LEFT,RIGHT,UP, DOWN
				else
				{
					game.addAction(action);
				}
			}
			
			game.update();
			
			view.showGame();
		}
	}
	
	//ejecutar comando RESET
	private void executeResetCommand(String[] command)
	{		
		if (command.length == 1) {
			// reset sin parámetros
			game.reset();
			view.showGame();
		} else if (command.length == 2) { // reset con un número de nivel
			try {
				int numLevel = Integer.parseInt(command[1]);	//pasar a entero el String
				game.reset(numLevel);
				view.showGame();
			} catch (NumberFormatException e) {
				view.showError(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
			}
		} else { // más de un parámetro → error
			view.showError(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
		}
	}

}

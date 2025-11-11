//Grupo 26: Nicolae Gabriel Caliman
package tp1.control;

import tp1.control.commands.Command;
import tp1.control.commands.CommandGenerator;
import tp1.logic.GameModel;
import tp1.view.GameView;
import tp1.view.Messages;

/**
 *  Accepts user input and coordinates the game execution logic
 */
public class Controller {

	private GameModel game;
	private GameView view;

	public Controller(GameModel game, GameView view) {
		this.game = game;
		this.view = view;
	}


	/**
	 * Runs the game logic, coordinate Model(game) and View(view)
	 */
	public void run() {

		view.showWelcome();	//MarioBross 2.X

		view.showGame();	//muestro tablero		
		
		while ( !game.isFinished()) {
			String[] words = view.getPrompt();	//pedir comando al user
			Command command = CommandGenerator.parse(words);	//parsear comando

			//si se encontro 
			if (command != null)
				command.execute(game, view);	//ejecutar comando
			else 
				view.showError(Messages.UNKNOWN_COMMAND.formatted(String.join(" ", words)));
		}
		view.showEndMessage();
	}
}

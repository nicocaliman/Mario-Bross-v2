//Grupo 26: Nicolae Gabriel Caliman
package tp1.control.commands;

import java.util.Arrays;
import java.util.List;

import tp1.view.Messages;

public class CommandGenerator {

	//lista con los comandos disponibles
	private static final List<Command> availableCommands = Arrays.asList(
			new ActionCommand(),
			new UpdateCommand(),
			new ResetCommand(),
			new HelpCommand(),
			new ExitCommand()
	);

	//encuentra el comando concreto asociado a la entrada del usuario
	//invoca el metodo parse de cada subclase de Command
	public static Command parse(String[] commandWords) {
		/*
		 * si hago esto, el comando reset por ejemplo no devolveria bien
		 * el parse si tiene un parametro adicional (reset x) ya que devolveria la 
		 * instancia que tiene la lista de availableCommands -> ResetCommand()
		 * Por tanto, devolveria hasLevel = false cada vez que queramos hacer reset x.
		 
		  for (Command c: availableCommands) {	
			if (c.parse(commandWords) != null) {
				return c;
			}
		}
		  
		 */
		
		for (Command c: availableCommands) {
			Command parsed = c.parse(commandWords);	
			if (parsed != null) {
				return parsed;
			}
		}
		
		return null;
	}
		
	//muestra la lista de ayuda 
	public static String commandHelp() {
		StringBuilder commands = new StringBuilder();
		
		commands.append(Messages.HELP_AVAILABLE_COMMANDS).append(Messages.LINE_SEPARATOR);
		
		for (Command c: availableCommands) {
			commands.append(c.helpText());
		}
		
		return commands.toString();
	}

}

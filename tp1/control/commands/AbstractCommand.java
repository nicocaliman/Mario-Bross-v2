//Grupo 26: Nicolae Gabriel Caliman
package tp1.control.commands;

//import tp1.logic.Game;
//import tp1.view.GameView;
import tp1.view.Messages;

//encapsula la funcionalidad comun de todos los comandos concretos
public abstract class AbstractCommand implements Command {

	// Forman parte de atributos de estado
	private final String name;
	private final String shorcut;
	private final String details;
	private final String help;
	
	public AbstractCommand(String name, String shorcut, String details, String help) {
		this.name = name;
		this.shorcut = shorcut;
		this.details = details;
		this.help = help;
	}

	protected String getName() { return name; }
	protected String getShortcut() { return shorcut; }
	protected String getDetails() { return details; }
	protected String getHelp() { return help; }

	//true si el comando introducido es igual al name | shortcut de alguno de los comandos de la lista de comandos disponibles
	protected boolean matchCommandName(String name) {
		return getShortcut().equalsIgnoreCase(name) || 
			   getName().equalsIgnoreCase(name);
	}

	@Override
	public String helpText(){
		return Messages.LINE_TAB.formatted(Messages.COMMAND_HELP_TEXT.formatted(getDetails(), getHelp()));
	}
}

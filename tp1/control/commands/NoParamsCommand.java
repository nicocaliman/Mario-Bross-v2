//Grupo 26: Nicolae Gabriel Caliman
package tp1.control.commands;

//clase abstracta que hereda de AbstractCommand
//sirve de base para todos los comandos que no tienen parametros
public abstract class NoParamsCommand extends AbstractCommand {

	public NoParamsCommand(String name, String shortcut, String details, String help) {
		super(name, shortcut, details, help);
	}

	@Override
	public Command parse(String[] commandWords) {
		Command c = null;
		
		//si la longitud del array de strings es 1 y 
		//el primer elemento del array de strings coincide con el nombre | shortcut de alguno de los comandos
		if (this.matchCommandName(commandWords[0]) && commandWords.length == 1) {
			c = this;
		}
		
		return c;
	}
}

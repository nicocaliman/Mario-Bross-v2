//Grupo 26: Nicolae Gabriel Caliman
package tp1.logic;

/**
 * 
 * Immutable class to encapsulate and manipulate positions in the game board
 * 
 */

/**
 * Para hacer que una clase sea inmutable hay que:
 * 
 * 1) declarar la clase como final 
 * 2) Hacer todos los atributos private final
 * 3) no proporcionar setters/getters
 * 
 */
public final class Position
{
	//todos los atributos de la clase son final  
	private final int col;
	private final int row;

	public Position(int row, int col)
	{
		this.row = row;
		this.col = col;
	}
	
	public Position(Action action, Position pos)
	{
		//Action X se mueve en el eje X de coordenadas
		//Action Y se mueve en el eje Y de coordenadas
		this.row = pos.row + action.getY();
		this.col = pos.col + action.getX();
	}

	//sobreescribo metodo equals() y, por tanto, el metodo hashCode()
    @Override
    public boolean equals(Object obj) 
    {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Position other = (Position) obj;
        return this.row == other.row && this.col == other.col;
    }

    @Override
    public int hashCode() 
    {
        return 31 * row + col;
    }

    //compruebo si el objeto movible sale por los laterales
	public boolean isOutOfBoardSides() 
	{
		return this.col < 0 || this.col >= Game.DIM_X;
	}

	//compruebo si el objeto movible sal por abajo
	public boolean isOutOfBoardBottom() 
	{
		return this.row >= Game.DIM_Y;
	}

	@Override
	public String toString()
	{
		return "Position (row = " + this.row + ", col = " + this.col + ")";						
	}
}

package model.piece;

/**
 * This class represents the tiles that are empty on the game board.
 */
public class EmptyTiles extends Piece{

    /**
     * The name of the tiles.
     */
    private static final String name = "EmptyTiles";
    /**
     * True if a tile is forbitten false otherwise.
     */
    private boolean forbittentiles;

    /**
     *<b>accessor</b>:Returns the name of each piece <br />
     *<p><b>Postcondition:</b> returns the name </p>
     * @return name
     */

    public String getname(){
        return name;
    }

    /**
     * Indicates if a location is forbitten or not.
     * <b>Observer</b>
     * @param i x coordinate
     * @param j y coordinate
     * @return forbittentiles
     */

    public boolean ForbittenTiles(int i,int j){
        if ((i == 3 && j == 2) || (i == 3 && j == 3) || (i == 3 && j == 6) || (i == 3 && j == 7) || (i == 4 && j == 2) || (i == 4 && j == 3) || (i == 4 && j == 6) || (i == 4 && j == 7)) {
            forbittentiles=true;
        }else{
            forbittentiles=false;
        }
        return forbittentiles;
    }
}

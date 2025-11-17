package ca.yorku.eecs3311.othello.model;

/** Implementation of Command interface.
 * 
 * Uses Command design pattern
 * 
 * Stores the users move information and allows moves to be undone by restoring
 * the game board prior to the move.
 */
public class MoveCommand implements Command {
    private Othello othello;
    private int row, col;
    private char player;
    private OthelloBoard previousBoard;
    
	public MoveCommand(Othello othello, int row, int col) {
		this.othello = othello;
		this.row = row;
		this.col = col;
	}
	
	/** Store game board info and make move. **/
	@Override
	public boolean execute() {
        previousBoard = othello.getBoard();
        player = othello.getWhosTurn();
        
        return othello.move(row, col); 
	}
	
    public void undo() {
        othello.setBoard(previousBoard);
        othello.setWhosTurn(player);
    }
}

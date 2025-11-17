package ca.yorku.eecs3311.othello.model;

/** Visitor for OthelloBoard to count the number of pieces for the provided player.
 * 
 */
public class CountPiecesVisitor implements BoardVisitor {
	private final char player;
	private int count = 0;
	
	/** 
	 *  Constructor takes the player as a parameter, the object will count that player's pieces.
	 * @param player
	 */
	public CountPiecesVisitor(char player) {
		this.player = player;
	}
	

	@Override
	/** 
	 * Visit the OthelloBoard and count the provided player's points.
	 * @param OthelloBoard
	 */
	public void visit(OthelloBoard board) {
		// TODO Auto-generated method stub
		count = 0;
		for (int row = 0; row < board.getDimension(); row++) {
			for (int col = 0; col < board.getDimension(); col++) {
				if (board.get(row, col) == player)
					count++;
			}
		}
	}
	/**
	 * 
	 * @param player P1 or P2
	 * @return the number of tokens on the board for player
	 */
	public int getCount() {
		return count;
	}
}

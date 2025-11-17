package ca.yorku.eecs3311.othello.model;


/** Interface for OthelloBoard visitor 
 * 
 * Uses Visitor Design pattern
 * **/
public interface BoardVisitor {
	void visit(OthelloBoard board);
}

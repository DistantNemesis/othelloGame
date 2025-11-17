package ca.yorku.eecs3311.othello.viewcontroller;
import java.util.Stack;

import ca.yorku.eecs3311.othello.model.*;
import javafx.animation.PauseTransition;
import javafx.util.Duration;



public class OthelloController {
	private Othello othello;
	private Player p1, p2;
	private char whosTurn;
	
	
	private Stack<Command> undoStack = new Stack<>();
	private Stack<Command> redoStack = new Stack<>();
	
	public OthelloController(Othello othello, Player p1, Player p2) {
		this.othello = othello;
		this.p1 = p1;
		this.p2 = p2;
		whosTurn = othello.getWhosTurn();
	}
	
	public void handleClick(int row, int col) {
        char currentPlayer = othello.getWhosTurn();

        // Ensure only human players click
        if ((currentPlayer == OthelloBoard.P1 && p1 instanceof PlayerHuman) ||
            (currentPlayer == OthelloBoard.P2 && p2 instanceof PlayerHuman)) {
        	
        	MoveCommand cmd = new MoveCommand(othello, row, col);
            boolean validMove = cmd.execute();

            if(validMove) {
            	undoStack.push(cmd);
            	redoStack.clear();
            	AIMove();
            }
        }
	}
	
	private void AIMove() {
        char currentPlayer = othello.getWhosTurn();
        
        PauseTransition pause = new PauseTransition(Duration.seconds(1));
        pause.setOnFinished(event -> {
        	boolean validMove = false;
        	MoveCommand cmd = null;
			if(currentPlayer == OthelloBoard.P1 && !(p1 instanceof PlayerHuman)) {
				Move move = p1.getMove();
	        	cmd = new MoveCommand(othello, move.getRow(), move.getCol());
	        	validMove = cmd.execute();
			}
			if(currentPlayer == OthelloBoard.P2 && !(p2 instanceof PlayerHuman)) {
				Move move = p2.getMove();
	        	cmd = new MoveCommand(othello, move.getRow(), move.getCol());
	        	validMove = cmd.execute();
			}
			if(validMove) {
            	undoStack.push(cmd);
            	redoStack.clear();
			}
        });
        pause.play();
	}
	
	public void undo() {
		if(!othello.isGameOver()) {
		    if (!undoStack.isEmpty()) {
		        Command cmd = undoStack.pop();
		        cmd.undo();
		        redoStack.push(cmd);
		        AIMove();
		    }
		}
	}

	public void redo() {
		if(!othello.isGameOver()) {
		    if (!redoStack.isEmpty()) {
		        Command cmd = redoStack.pop();
		        cmd.execute();
		        undoStack.push(cmd);
		        AIMove();
		    }
		}
	}
	
	public void reset() {
		undoStack.clear(); redoStack.clear(); othello.reset();
	}
}

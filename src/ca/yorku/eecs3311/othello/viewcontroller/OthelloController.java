package ca.yorku.eecs3311.othello.viewcontroller;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Stack;

import ca.yorku.eecs3311.othello.model.*;
import javafx.animation.PauseTransition;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;



public class OthelloController {
	private Othello othello;
	private OthelloGUI ogui;
	
	private Player p1, p2;
	
	private Stack<Command> undoStack = new Stack<>();
	private Stack<Command> redoStack = new Stack<>();
	
	public OthelloController(Othello othello, Player p1, Player p2) {
		this.othello = othello;
		this.p1 = p1;
		this.p2 = p2;
	}
	
	public void setGUI(OthelloGUI ogui) {
		this.ogui = ogui;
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
	
	/**
	 *  If one player is a PlayerHumand and the other is not, the undo button
	 *  will undo both the most recent AI move and the most recent player move.
	 *  
	 *  If both players are human, the undo button will undo the most recent 
	 */
	public void undo() {
		if(!othello.isGameOver()) {
			char currentPlayer = othello.getWhosTurn();
	        if ((currentPlayer == OthelloBoard.P1 && p1 instanceof PlayerHuman) && !(p2 instanceof PlayerHuman) ||
	                (currentPlayer == OthelloBoard.P2 && p2 instanceof PlayerHuman) && !(p1 instanceof PlayerHuman)) {
			    if (!undoStack.isEmpty()) {
			        Command cmd = undoStack.pop();
			        cmd.undo();
			        redoStack.push(cmd);
			        cmd = undoStack.pop();
			        cmd.undo();
			        redoStack.push(cmd);
			    }
	        }
	        else {
	        	if(!undoStack.isEmpty()) {
	        		Command cmd = undoStack.pop();
	        		cmd.undo();
	        		redoStack.push(cmd);
	        	}
	        }
		}
	}
	
	/**
	 *  If one player is a PlayerHumand and the other is not, the redo button
	 *  will redo both the most recent AI move and the most recent player move.
	 *  
	 *  If both players are human, the redo button will undo the most recent 
	 */
	public void redo() {
		if(!othello.isGameOver()) {
			char currentPlayer = othello.getWhosTurn();
	        if ((currentPlayer == OthelloBoard.P1 && p1 instanceof PlayerHuman) && !(p2 instanceof PlayerHuman) ||
	                (currentPlayer == OthelloBoard.P2 && p2 instanceof PlayerHuman) && !(p1 instanceof PlayerHuman)) {
			    if (!redoStack.isEmpty()) {
			        Command cmd = redoStack.pop();
			        cmd.execute();
			        undoStack.push(cmd);
			        cmd = redoStack.pop();
			        cmd.execute();
			        undoStack.push(cmd);
			    }
	        }
	        else {
			    if (!redoStack.isEmpty()) {
			        Command cmd = redoStack.pop();
			        cmd.execute();
			        undoStack.push(cmd);
			    }
	        }
		}
	}
	
	public void saveGame() {
	    FileChooser chooser = new FileChooser();
	    chooser.setTitle("Save Game");
	    chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
	    chooser.setInitialFileName("othello_save.txt");

	    Stage stage = (Stage) ogui.getRoot().getScene().getWindow();
	    File file = chooser.showSaveDialog(stage);

	    if (file != null) {
	        try {
	            Files.writeString(file.toPath(), othello.saveGame());
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	}

	public void loadGame() {
	    FileChooser chooser = new FileChooser();
	    chooser.setTitle("Load Game");
	    chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));

	    Stage stage = (Stage) ogui.getRoot().getScene().getWindow();
	    File file = chooser.showOpenDialog(stage);

	    if (file != null) {
	        try {
	            String content = Files.readString(file.toPath());
	            othello.loadGame(content);
	            this.undoStack.clear();
	            if(othello.getWhosTurn() == OthelloBoard.P2 && ! (p2 instanceof PlayerHuman)) {
	            	AIMove();
	            }
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	}
	public void reset() {
		undoStack.clear(); redoStack.clear(); othello.reset();
	}
}

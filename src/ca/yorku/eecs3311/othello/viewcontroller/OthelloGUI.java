package ca.yorku.eecs3311.othello.viewcontroller;
import ca.yorku.eecs3311.othello.model.*;
import ca.yorku.eecs3311.util.*;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class OthelloGUI implements Observer {
	private Othello othello;
	private OthelloController oc;
	
	private VBox root;
	private Button[][] boardButtons;
	private Label whosTurn;
	private Label p1points;
	private Label p2points;
	private Label endMessage;
	
	private OthelloApplication app;
	
	public OthelloGUI(Othello othello, OthelloController oc, OthelloApplication app)  {
		this.othello = othello;
		this.oc = oc;
		this.app = app;
		this.root = new VBox();
		
		this.othello.attach(this);
		setupBoard();
		
	}
	

	private void setupBoard() {
		GridPane grid = new GridPane();
		
		boardButtons = new Button[8][8];
		
		
		char whoseMove = othello.getWhosTurn();

		switch(whoseMove) {
		case OthelloBoard.P1 : whosTurn = new Label("P1 Move"); break;
		case OthelloBoard.P2 : whosTurn = new Label("P2 Move"); break;
		default: whosTurn = new Label("Game over"); break;
		}
		for (int row = 0; row < 8; row++) {
		    for (int col = 0; col < 8; col++) {
		        Button btn = new Button();
		        btn.setPrefSize(50, 50); // square buttons
		        btn.setStyle("-fx-background-color: green; -fx-border-color: black;");
		        
	            char cell = othello.getToken(row, col);
	            if (cell == OthelloBoard.P1) {
	                Circle disc = new Circle(15);
	                disc.setFill(Color.BLACK);     // correct way
	                disc.setStroke(Color.BLACK);   // optional border
	                btn.setGraphic(disc);
	            } else if (cell == OthelloBoard.P2) {
	                Circle disc = new Circle(15);
	                disc.setFill(Color.WHITE);     // correct way
	                disc.setStroke(Color.BLACK);   // makes it visible on white
	                btn.setGraphic(disc);
	            } else {
	                btn.setGraphic(null);
	            }    
	            
		        final int r = row;
		        final int c = col;
		        
		        btn.setOnAction(e -> oc.handleClick(r,  c));
		        boardButtons[row][col] = btn;
		        grid.add(btn, col, row);
		    }
		}
		
		VBox vbox = new VBox(whosTurn);
		vbox.setAlignment(Pos.CENTER);
		
		VBox pointsBox = new VBox();
		p1points = new Label("P1: 2");
		p2points = new Label("P2: 2");
		
		GridPane menu = new GridPane();
		Button undoBtn = new Button("Undo");
		Button redoBtn = new Button("Redo");
		
		Button newGameBtn = new Button("New Game");
		Button resetBtn = new Button("Reset");
		
		Button loadBtn = new Button ("Load Game");
		Button saveBtn = new Button ("Save Game");
		
		undoBtn.setOnAction(e -> oc.undo());
		redoBtn.setOnAction(e -> oc.redo());
		
		resetBtn.setOnAction(e -> oc.reset());
		newGameBtn.setOnAction(e -> goBackToMenu());
		
		saveBtn.setOnAction(e -> oc.saveGame());
		loadBtn.setOnAction(e -> oc.loadGame());
		
		menu.add(p1points,  0, 0);
		menu.add(p2points,  0, 1);
		menu.add(undoBtn, 1, 0);
		menu.add(redoBtn, 1, 1);
		menu.add(resetBtn, 2, 0);
		menu.add(newGameBtn, 2, 1);
		menu.add(saveBtn, 3, 0);
		menu.add(loadBtn, 3, 1);
		menu.setHgap(10);

		root.getChildren().add(vbox);
		root.getChildren().add(grid);
		root.getChildren().add(pointsBox);
		root.getChildren().add(menu);
		
		endMessage = new Label();
		VBox vbox2 = new VBox(endMessage);
		vbox2.setAlignment(Pos.CENTER);
		
		root.getChildren().add(vbox2);
		oc.setGUI(this);
	}
	
	public VBox getRoot() { return this.root;
	}
	
	private void goBackToMenu() {
	    if (app != null) {
	        Stage stage = (Stage) root.getScene().getWindow();
	        stage.getScene().setRoot(app.setupMenu()); 
	        stage.sizeToScene();
	        stage.show();
	    }
	}
	
	public void update(Observable o) {
		endMessage.setText("");
		char whoseMove = othello.getWhosTurn();
		switch(whoseMove) {
		case OthelloBoard.P1 : whosTurn.setText("P1 Move"); break;
		case OthelloBoard.P2 : whosTurn.setText("P2 Move"); break;
		default: whosTurn.setText("Game Over"); break;
		}
		for(int row = 0; row < Othello.DIMENSION; row++) {
			for (int col = 0; col < Othello.DIMENSION; col++) {
	            char cell = othello.getToken(row, col);
	            Button btn = boardButtons[row][col];
	            
	            if (cell == OthelloBoard.P1) {
	                Circle disc = new Circle(15);
	                disc.setFill(Color.BLACK);     // correct way
	                disc.setStroke(Color.BLACK);   // optional border
	                btn.setGraphic(disc);
	            } else if (cell == OthelloBoard.P2) {
	                Circle disc = new Circle(15);
	                disc.setFill(Color.WHITE);     // correct way
	                disc.setStroke(Color.BLACK);   // makes it visible on white
	                btn.setGraphic(disc);
	            } else {
	                btn.setGraphic(null);
	            }       
			}
		}
		p1points.setText("P1: " + othello.getCount(OthelloBoard.P1));
		p2points.setText("P2: " + othello.getCount(OthelloBoard.P2));
		if(othello.isGameOver()) {
			endMessage.setText("Draw!");
			
			if(othello.getWinner() == OthelloBoard.P1) {
				endMessage.setText("Black won!");
			}
			else if (othello.getWinner() == OthelloBoard.P2) {
				endMessage.setText("White won!");
			}
		}
	}
}

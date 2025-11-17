package ca.yorku.eecs3311.othello.viewcontroller;
import ca.yorku.eecs3311.othello.model.*;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class OthelloApplication extends Application {
	// REMEMBER: To run this in the lab put 
	// --module-path "/usr/share/openjfx/lib" --add-modules javafx.controls,javafx.fxml
	// in the run configuration under VM arguments.
	// You can import the JavaFX.prototype launch configuration and use it as well.
	
	private Stage primaryStage;
	
	@Override
	public void start(Stage stage) throws Exception {
		this.primaryStage = stage;
		VBox menu = setupMenu();
		
		Scene menuScene = new Scene(menu);
		primaryStage.setScene(menuScene);
		primaryStage.show();

	}
	
	/** Startup menu to choose opponent type.
	 * 
	 */
	public VBox setupMenu() {
		VBox menu = new VBox(20);
		Label menuLabel = new Label("New Othello Game");
		Button humanVsHumanBtn = new Button("Human Vs Human");
		Button humanVsRandomBtn = new Button("Human Vs Random");
		Button humanVsGreedyBtn = new Button("Human Vs Greedy");
		
		menu.getChildren().add(menuLabel);
		menu.getChildren().add(humanVsHumanBtn);
		menu.getChildren().add(humanVsRandomBtn);
		menu.getChildren().add(humanVsGreedyBtn);
				
		humanVsHumanBtn.setOnAction(e -> startGame("HUMAN", "HUMAN"));
		humanVsRandomBtn.setOnAction(e -> startGame("HUMAN", "RANDOM"));
		humanVsGreedyBtn.setOnAction(e -> startGame("HUMAN", "GREEDY"));
		
		return menu;
	}
	
	/** Initialize model, view, and controller, transfer 
	 * display over to the view.
	 * p1Type and p2Type depend on what button the user pressed
	 * for which type of opponent they want to play with.
	 * @param p1Type 
	 * @param p2Type 
	 */
	private void startGame(String p1Type, String p2Type) {
		// MODEL
		Othello othello=new Othello();
		
		// CONTROLLER
		// CONTROLLER->MODEL hookup
		Player p1 = createPlayer(p1Type, othello, OthelloBoard.P1);
		Player p2 = createPlayer(p2Type, othello, OthelloBoard.P2);
		OthelloController oc = new OthelloController(othello, p1, p2);

		// VIEW
		// VIEW->CONTROLLER hookup
		// MODEL->VIEW hookup
		
		OthelloGUI gui = new OthelloGUI(othello, oc, this);
		
		// SCENE
		Scene scene = new Scene(gui.getRoot()); 
		primaryStage.setTitle("Othello");
		primaryStage.setScene(scene);
		
		// LAUNCH THE GUI
		primaryStage.show();
	}
	
	/** Creates new players according to user input. Uses Strategy design pattern
	 * 
	 * @param type
	 * @param othello
	 * @param player
	 * @return the new player object
	 */
	private Player createPlayer(String type, Othello othello, char player) {
		switch(type) {
			case "HUMAN": return new PlayerHuman(othello, player);
			case "RANDOM": return new PlayerRandom(othello, player);
			case "GREEDY": return new PlayerGreedy(othello, player);
			default: throw new IllegalArgumentException("Unknown player type");
		}
	}
	

	public static void main(String[] args) {
		OthelloApplication view = new OthelloApplication();
		launch(args);
	}
}

package ca.yorku.eecs3311.othello.model;

/** Command design pattern **/
public interface Command {
	boolean execute();
	void undo();
}

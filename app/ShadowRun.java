package app;

import model.Assignment;
import model.Team;

public class ShadowRun {
    private final Assignment[] possibleAssignments = new Assignment[5];
    private final Team team = new Team();
    private boolean gameRunning = true;
    private boolean gameFinished = false;

    public ShadowRun() {

    }

    public Assignment getAssignment(){
        return new Assignment();
    }

    public void run() {

    }

    public boolean isGameRunning() {
        return gameRunning;
    }

    public void setGameRunning(boolean gameRunning) {
        this.gameRunning = gameRunning;
    }

    public boolean isGameFinished() {
        return gameFinished;
    }

    public void setGameFinished(boolean gameFinished) {
        this.gameFinished = gameFinished;
    }
}

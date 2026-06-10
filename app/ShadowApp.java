package app;

import java.util.Scanner;
/**
 * Partner 1: MustafaC009
 * link: https://github.com/MustafaC009/htw-shadowrun
 * Partner 2: WoodgettFabio
 */
public class ShadowApp {
    private ShadowRun game;
    private boolean gameRunning = true;
    public static void main(String[] args) {
       ShadowApp app = new ShadowApp();
       app.printWelcome();

       while (true) {
           app.showMainMenu();
           String choice = app.readUserInput();
           app.handleUserInput(choice);
           System.out.println("========================");
       }
    }

    private void printWelcome() {
        String welcome = " " +
        "\n";
        

        System.out.println(welcome);

    }
    
    private void showMainMenu() {
            System.out.println("Du befindest dich im Hauptmenü");
            System.out.println("Was möchstest du als nächstes tun?");
            System.out.println("(1) Neues Spiel anfangen");
            System.out.println("(3) Programm beenden");
            System.out.println("");
            System.out.println("Wähle bitte eine Option zwischen 1 und 3: ");
        }

        private String readUserInput() {
            Scanner scanner = new Scanner(System.in);
            String userInput = scanner.nextLine();
            return userInput;
        }

        private void handleUserInput(String input) {
            switch (input) {
                case "1":
                    this.startGame();
                    break;
                case "2":
                    // ...
                    break;
                case "3":
                    break;
                default:
                    System.out.println("Ungültige Angabe. Wähle bitte eine Zahl zwischen 1 und 3");
                    break;
            }
        }


        private void startGame() {
            this.game = new ShadowRun();
            resumeGame();
        }

        private void resumeGame() {
            this.game.setGameRunning(true);
            this.game.run();
        }

        private void exitGame() {

        }
        
        private boolean isGameRunning() {
            return game != null;
        }

        private boolean isGameFinished() {
            return game != null && game.isGameFinished();
        }

}
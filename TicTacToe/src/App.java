import javax.swing.UIManager;

import data.GameDelegate;
import gui.RootFrame;
import gui.RootPanel;
import logic.GameLogic;

public class App implements GameDelegate {

    private GameLogic gameLogic;
    private RootFrame rootFrame;
    private RootPanel rootPanel;

    /**
     * Konstruktor
     */
    public App() {

        gameLogic = new GameLogic(); // erstellt die Spiellogik

        rootFrame = new RootFrame(this); // übergibt App als Delegate

        rootPanel = rootFrame.getRootPanel(); // erhält das RootPanel vom RootFrame
    }

    /**
     * Diese Methode verarbeitet die Meldung über eine angeklickte Zelle
     */
    @Override
    public void onCellClicked(int row, int col) {

        if (!gameLogic.makeMove(row, col)) { // übergibt den Spielzug an die Spiellogik

            rootPanel.showInvalidMove(); // zeigt eine Meldung bei einem ungültigen Zug

            return;
        }

        int player = gameLogic.getCellValue(row, col); // ermittelt den Spieler der angeklickten Zelle

        rootPanel.setCellColor(row, col, player); // aktualisiert die Farbe der Schaltfläche

        if (gameLogic.isGameOver()) { // prüft, ob die Spiellogik das Spiel beendet hat

            if (gameLogic.getWinner() != 0) {

                rootPanel.showWinner(gameLogic.getWinner()); // zeigt den Gewinner

            } else {

                rootPanel.showDraw(); // zeigt ein Unentschieden
            }

            rootPanel.disableButtons(); // deaktiviert alle Schaltflächen
        }
    }

    public static void main(String[] args) throws Exception {

        UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName()); // Anpassung an macOS

        new App();
    }
}
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

import data.GameDelegate;
import gui.BoardSizeDialog;
import gui.RootFrame;
import gui.RootPanel;
import logic.GameLogic;

public final class App implements GameDelegate {

    private GameLogic gameLogic;
    private RootFrame rootFrame;
    private RootPanel rootPanel;

    private int rows = 1; // Startwert für die Zeilen
    private int columns = 1; // Startwert für die Spalten

    public static void main(String[] args) throws ClassNotFoundException, InstantiationException,
            IllegalAccessException, UnsupportedLookAndFeelException {

        UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName()); // Anpassung an macOS

        new App().startGame();
    }

    /**
     * Diese Methode öffnet den Dialog zur Auswahl der Spielfeldgröße,
     * erstellt nach der Bestätigung ein leeres Spielfeld und das passende Panel,
     * erstellt beim ersten Start das Hauptfenster und zeigt darin das Spielfeld an,
     * behält bei einem Abbruch das bisherige Spielfeld bei, falls es bereits eines
     * gibt.
     */
    private void startGame() {

        int[] size = BoardSizeDialog.ask(rootFrame, rows, columns); // fragt nach der gewünschten Größe

        if (size == null) { // prüft, ob der Dialog abgebrochen wurde
            return; // beendet den Startversuch
        }

        rows = size[0]; // übernimmt die gewählte Anzahl der Zeilen
        columns = size[1]; // übernimmt die gewählte Anzahl der Spalten
        gameLogic = new GameLogic(rows, columns); // erstellt ein leeres Feld in der Spiellogik
        rootPanel = new RootPanel(this, rows, columns); // erstellt die Oberfläche und übergibt App als Delegate

        if (rootFrame == null) { // prüft, ob das Hauptfenster schon existiert
            rootFrame = new RootFrame(); // erstellt das Hauptfenster beim ersten Start
        }

        rootFrame.showBoard(rootPanel); // zeigt das neue Feld im Hauptfenster
    }

    /**
     * Diese Methode wechselt die angeklickte Zelle zwischen Wasser und Land,
     * lässt die Spiellogik dabei die Inseln neu zählen
     * und zeigt den neuen Zellwert auf dem Spielfeld an.
     *
     * @param row Zeilenindex der angeklickten Zelle, beginnend bei 0
     * @param col Spaltenindex der angeklickten Zelle, beginnend bei 0
     */
    @Override
    public void onCellClicked(int row, int col) {

        gameLogic.toggleCell(row, col); // wechselt zwischen Wasser und Land und zählt die Inseln neu
        int value = gameLogic.getCellValue(row, col); // liest den neuen Wert der Zelle
        rootPanel.setCellValue(row, col, value); // zeigt den neuen Wert im Spielfeld an
    }

    /**
     * Diese Methode setzt alle Zellen und die Anzahl der Inseln in der Spiellogik
     * auf 0.
     */
    @Override
    public void onResetClicked() {

        gameLogic.reset(); // setzt alle Werte in der Spiellogik auf 0
        rootPanel.resetCells(); // zeigt alle Zellen wieder als Wasser an
    }

    /**
     * Diese Methode liest die zuletzt berechnete Anzahl der Inseln aus der
     * Spiellogik
     * und zeigt sie in einem Dialog an.
     */
    @Override
    public void onCalculateClicked() {

        rootPanel.showResult(gameLogic.getIslandCount(), gameLogic.getSandCount()); // zeigt die aktuelle Anzahl der Inseln an
    }

    /**
     * ruft startGame() auf, um den Dialog zur Größenwahl erneut zu öffnen.
     */
    @Override
    public void onRestartClicked() {

        startGame(); // öffnet den Dialog für die Spielfeldgröße erneut
    }
}
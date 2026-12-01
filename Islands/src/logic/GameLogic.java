package logic;

import java.util.Arrays;

/**
 * verwaltet das Spielfeld und seinen aktuellen Stand
 */
public final class GameLogic {

    private final int[][] board; // Spielfeld mit 0 für Wasser und 1 für Land

    private int islandCount; // aktuelle Anzahl der Inseln
    private int sandCount; // aktuelle Anzahl der Sandflächen

    public GameLogic(int rows, int columns) {

        if (rows < 1 || rows > GameConstants.MAX_SIZE
                || columns < 1 || columns > GameConstants.MAX_SIZE) { // prüft die Anzahl der Zeilen und Spalten
            throw new IllegalArgumentException("Ungültige Spielfeldgröße."); // meldet eine ungültige Größe
        }

        board = new int[rows][columns]; // erstellt ein Feld, das nur aus Nullen besteht
    }

    /**
     * Diese Methode wechselt den Wert der Zelle zwischen 0 und 1,
     * zählt danach die Inseln auf dem gesamten Spielfeld neu
     * und speichert die neue Anzahl.
     *
     * @param row Zeilenindex der Zelle, beginnend bei 0
     * @param col Spaltenindex der Zelle, beginnend bei 0
     */
    public void toggleCell(int row, int col) {

        if (board[row][col] == 0) {
            board[row][col] = 1; // macht aus Wasser Land
        }
        else if (board[row][col] == 1) {
            board[row][col] = 2; // macht aus Land Sand
        } 
        else if (board[row][col] == 2) {
            board[row][col] = 0; // macht aus Sand Wasser
        }

        islandCount = IslandCounter.countIslands(board); // zählt die Inseln nach der Änderung neu
        sandCount = IslandCounter.countSands(board); // zählt die Sandflächen nach der Änderung neu
    }

    public int getCellValue(int row, int col) {

        return board[row][col]; // gibt 0 oder 1 für die Zelle zurück
    }

    public int getIslandCount() {

        return islandCount; // gibt die zuletzt berechnete Anzahl der Inseln zurück
    }

    public int getSandCount() {

        return sandCount; // gibt die zuletzt berechnete Anzahl der Sandflächen zurück
    }

    /**
     * Diese Methode setzt alle Zellen auf 0
     */
    public void reset() {

        for (int[] row : board) { // geht alle Zeilen des Feldes durch
            Arrays.fill(row, 0); // setzt alle Zellen dieser Zeile auf 0
        }

        islandCount = 0; // setzt die Anzahl der Inseln auf 0
        sandCount = 0; // setzt die Anzahl der Sandflächen auf 0
    }
}
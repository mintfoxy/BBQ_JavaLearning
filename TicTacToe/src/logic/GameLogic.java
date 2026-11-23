package logic;

public class GameLogic {

    private int[][] board; // das Spielfeld
    private int currentPlayer; // Spieler, der aktuell am Zug ist
    private int count = GameConstants.SIZE * GameConstants.SIZE; // Anzahl der verbleibenden Züge
    private int winner; // Gewinner des Spiels
    private boolean gameOver; // ob das Spiel beendet ist

    /**
     * Konstruktor
     */
    public GameLogic() {

        board = new int[GameConstants.SIZE][GameConstants.SIZE];
        currentPlayer = 1; // Spieler 1 beginnt
        winner = 0; // noch kein Gewinner
        gameOver = false; // das Spiel läuft
    }

    /**
     * Diese Methode wechselt den aktuellen Spieler
     */
    private int switchPlayer() {

        if (currentPlayer == 1) {
            currentPlayer = 2;
        } else {
            currentPlayer = 1;
        }

        return currentPlayer;
    }

    /**
     * Diese Methode gibt den aktuellen Spieler zurück
     */
    public int getCurrentPlayer() {

        return currentPlayer;
    }

    /**
     * Diese Methode gibt den Spieler einer Zelle zurück
     */
    public int getCellValue(int row, int col) {

        return board[row][col];
    }

    /**
     * Diese Methode gibt den Gewinner zurück
     */
    public int getWinner() {

        return winner;
    }

    /**
     * Diese Methode gibt zurück, ob das Spiel beendet ist
     */
    public boolean isGameOver() {

        return gameOver;
    }

    /**
     * Diese Methode führt einen Spielzug durch
     */
    public boolean makeMove(int row, int col) {

        if (gameOver || board[row][col] != 0) { // prüft, ob das Spiel beendet oder die Zelle bereits belegt ist

            return false; // ungültiger Zug
        }

        board[row][col] = currentPlayer; // speichert den aktuellen Spieler in der Zelle

        count--; // ein verbleibender Zug weniger

        winner = checkWinner(); // prüft, ob ein Spieler gewonnen hat

        if (winner != 0) { // prüft, ob ein Gewinner vorhanden ist

            gameOver = true; // beendet das Spiel
        }

        else if (isDraw()) { // prüft, ob das Spiel unentschieden endet

            gameOver = true; // beendet das Spiel
        }

        else {

            switchPlayer(); // wechselt den Spieler, wenn das Spiel weiterläuft
        }

        return true; // erfolgreicher Zug
    }

    /**
     * Diese Methode prüft, ob ein Spieler gewonnen hat.
     * Rückgabewerte:
     * 0 = kein Gewinner
     * 1 = Spieler 1 hat gewonnen
     * 2 = Spieler 2 hat gewonnen
     */
    public int checkWinner() {

        int playerOne = 1;
        int playerTwo = 2;
        boolean allEqual;

        // Horizontale prüfen
        for (int row = 0; row < board.length; row++) {

            allEqual = true; // Prüfung für jede neue Zeile zurücksetzen

            for (int col = 0; col < board[row].length; col++) {

                if (board[row][col] != board[row][0] || board[row][col] == 0) {
                    allEqual = false;
                }
            }

            if (allEqual) {
                if (board[row][0] == 1) {
                    return playerOne;
                } else {
                    return playerTwo;
                }
            }
        }

        // Vertikale prüfen
        for (int col = 0; col < board.length; col++) {

            allEqual = true; // Prüfung für jede neue Spalte zurücksetzen

            for (int row = 0; row < board.length; row++) {

                if (board[row][col] != board[0][col] || board[row][col] == 0) {
                    allEqual = false;
                }
            }

            if (allEqual) {
                if (board[0][col] == 1) {
                    return playerOne;
                } else {
                    return playerTwo;
                }
            }
        }

        // Hauptdiagonale prüfen
        allEqual = true;

        for (int i = 0; i < board.length; i++) {

            if (board[i][i] != board[0][0] || board[i][i] == 0) {
                allEqual = false;
            }
        }

        if (allEqual) {
            if (board[0][0] == 1) {
                return playerOne;
            } else {
                return playerTwo;
            }
        }

        // Nebendiagonale prüfen
        allEqual = true;

        for (int i = 0; i < board.length; i++) {

            if (board[i][board.length - 1 - i] != board[0][board.length - 1]
                    || board[i][board.length - 1 - i] == 0) {

                allEqual = false;
            }
        }

        if (allEqual) {
            if (board[0][board.length - 1] == 1) {
                return playerOne;
            } else {
                return playerTwo;
            }
        }

        return 0; // kein Gewinner
    }

    /**
     * Diese Methode prüft, ob alle Zellen belegt sind
     */
    public boolean isDraw() {

        return count == 0 && winner == 0;
    }
}
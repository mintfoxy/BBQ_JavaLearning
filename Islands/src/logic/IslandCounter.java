package logic;

/**
 * zählt die Inseln auf dem Spielfeld
 */
final class IslandCounter {

    private IslandCounter() {
    }

    /**
     * diese Methode zählt alle Inseln auf dem Spielfeld
     * 
     * @param board 0 für Wasser, 1 für Land
     * @return Anzahl der Inseln
     */
    static int countIslands(int[][] board) {

        boolean[][] visited = new boolean[board.length][board[0].length]; // merkt sich besuchte Landzellen
        int islandCount = 0; // beginnt bei null Inseln

        for (int row = 0; row < board.length; row++) { // geht alle Zeilen durch
            for (int col = 0; col < board[row].length; col++) { // geht alle Spalten dieser Zeile durch
                if (board[row][col] == 1 && !visited[row][col]) { // findet Land, das noch nicht besucht wurde
                    islandCount++; // zählt eine neue Insel
                    visitLand(board, visited, row, col); // markiert alle Landzellen dieser Insel
                }
            }
        }

        return islandCount; // gibt die Anzahl der Inseln zurück
    }

    static int countSands(int[][] board){

        boolean[][] visited = new boolean[board.length][board[0].length]; // merkt sich besuchte Landzellen
        int sandCount = 0; // beginnt bei null Inseln

        for (int row = 0; row < board.length; row++) { // geht alle Zeilen durch
            for (int col = 0; col < board[row].length; col++) { // geht alle Spalten dieser Zeile durch
                if (board[row][col] == 2 && !visited[row][col]) { // findet Land, das noch nicht besucht wurde
                    sandCount++; // zählt eine neue Sandfläche
                    visitLand(board, visited, row, col); // markiert alle Landzellen dieser Sandfläche
                }
            }
        }

        return sandCount; // gibt die Anzahl der Sandflächen zurück

    }

    /**
     * diese Methode markiert alle Landzellen, die zur selben Insel gehören
     * 
     * @param board   0 für Wasser, 1 für Land, 2 für Sand
     * @param visited Matrix mit den bereits besuchten Landzellen
     * @param row     Zeile der aktuellen Zelle
     * @param col     Spalte der aktuellen Zelle
     */
    private static void visitLand(int[][] board, boolean[][] visited, int row, int col) {

        if (row < 0 || row >= board.length || col < 0 || col >= board[row].length) { // prüft die Grenzen des Feldes
            return; // stoppt außerhalb des Feldes
        }

        if (board[row][col] == 0 || visited[row][col]) { // prüft, ob die Zelle Wasser oder schon besucht ist
            return; // stoppt an dieser Zelle
        }

        visited[row][col] = true; // markiert diese Landzelle als besucht

        for (int nextRow = row - 1; nextRow <= row + 1; nextRow++) { // geht die aktuelle Zeile und ihre beiden Nachbarzeilen durch
            for (int nextCol = col - 1; nextCol <= col + 1; nextCol++) { // geht die aktuelle Spalte und ihre beiden Nachbarspalten durch
                if (nextRow != row || nextCol != col) { // überspringt die aktuelle Zelle
                    visitLand(board, visited, nextRow, nextCol); // besucht die Nachbarzelle
                }
            }
        }
    }
}
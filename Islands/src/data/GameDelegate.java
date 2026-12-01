package data;

/**
 * Legt fest, welche Klicks die GUI an die App meldet
 * GameDelegate
 */
public interface GameDelegate {

    void onCellClicked(int row, int col); // meldet einen Klick auf eine Zelle

    void onResetClicked(); // meldet einen Klick auf Zurücksetzen

    void onCalculateClicked(); // meldet einen Klick auf Berechnen

    void onRestartClicked(); // meldet einen Klick auf Neustart
}
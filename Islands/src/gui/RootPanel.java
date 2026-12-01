package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import data.GameDelegate;

public final class RootPanel extends JPanel {

    private final JButton[][] buttons; // Schaltflächen für die Zellen des Spielfeldes

    private final GameDelegate delegate; // Verbindung zum Interface

    /**
     * Diese Methode erstellt die Oberfläche für das Spielfeld mit der angegebenen
     * Größe und
     * platziert das Spielfeld in der Mitte und die drei Schaltflächen darunter.
     *
     * @param delegate Empfänger der Klicks auf Zellen und Schaltflächen
     * @param rows     Anzahl der Zeilen
     * @param columns  Anzahl der Spalten
     */
    public RootPanel(GameDelegate delegate, int rows, int columns) {

        this.delegate = delegate; // speichert den übergebenen Delegate

        buttons = new JButton[rows][columns]; // erstellt Platz für alle Schaltflächen

        setLayout(new BorderLayout(0, 8)); // lässt Platz zwischen Spielfeld und Bedienleiste
        setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8)); // lässt Platz zum Fensterrand

        JPanel boardPanel = new JPanel(new GridLayout(rows, columns, 1, 1)); // ordnet die Zellen in einem Raster an
        initCells(boardPanel); // füllt das Raster mit den Schaltflächen

        JPanel boardContainer = new JPanel(new GridBagLayout()); // hält das Spielfeld in der Mitte
        boardContainer.add(boardPanel); // behält die Größe der Zellen auch bei einem kleinen Feld bei
        add(boardContainer, BorderLayout.CENTER); // fügt das Spielfeld in der Mitte ein

        add(createActionPanel(), BorderLayout.SOUTH); // fügt die drei Schaltflächen unten ein
    }

    /**
     * Diese Methode erstellt für jede Zelle des Spielfeldes eine Schaltfläche,
     * speichert sie mit ihren Koordinaten im Array
     * und fügt sie zum Spielfeld hinzu;
     * zeigt jede Zelle anfangs als Wasser an und meldet beim Klick
     * ihre Zeile und Spalte an den Delegate.
     *
     * @param boardPanel Panel mit dem Raster für die Zellen
     */
    private void initCells(JPanel boardPanel) {

        for (int row = 0; row < buttons.length; row++) { // geht alle Zeilen des Feldes durch
            for (int col = 0; col < buttons[row].length; col++) { // geht alle Spalten der Zeile durch
                JButton button = new JButton(); // erstellt die Schaltfläche für diese Zelle
                buttons[row][col] = button; // speichert die Schaltfläche an ihrer Position

                button.setPreferredSize(new Dimension(GuiConstants.CELL_SIZE, GuiConstants.CELL_SIZE)); // setzt die
                                                                                                        // ewünschte
                                                                                                        // Zellgröße
                button.setMargin(new Insets(0, 0, 0, 0)); // lässt mehr Platz für die Zahl
                button.setFont(GuiConstants.FONT); // setzt die Schrift für die Zahl
                button.setContentAreaFilled(false); // schaltet die normale Füllung der Schaltfläche aus
                button.setOpaque(true); // macht die eigene Hintergrundfarbe sichtbar
                button.setForeground(Color.WHITE); // zeigt die Zahl in Weiß an
                setCellValue(row, col, 0); // zeigt die Zelle am Anfang als Wasser an

                final int currentRow = row; // speichert die Zeile dieser Schaltfläche
                final int currentCol = col; // speichert die Spalte dieser Schaltfläche
                button.addActionListener(event -> delegate.onCellClicked(currentRow, currentCol)); // meldet den Klick
                                                                                                   // mit Koordinaten

                boardPanel.add(button); // fügt die Schaltfläche zum Spielfeld hinzu
            }
        }
    }

    /**
     * Diese Methode erstellt die Schaltflächen Zurücksetzen, Berechnen und
     * Neustart.
     *
     * @return Panel mit den drei Schaltflächen
     */
    private JPanel createActionPanel() {

        JPanel actionPanel = new JPanel(); // ordnet die drei Schaltflächen nebeneinander an

        JButton resetButton = new JButton("Zurücksetzen"); // erstellt die Schaltfläche zum Leeren des Feldes
        resetButton.addActionListener(event -> delegate.onResetClicked()); // meldet den Klick auf Zurücksetzen
        actionPanel.add(resetButton); // fügt Zurücksetzen zur Bedienleiste hinzu

        JButton calculateButton = new JButton("Berechnen"); // erstellt die Schaltfläche für das Ergebnis
        calculateButton.addActionListener(event -> delegate.onCalculateClicked()); // meldet den Klick auf Berechnen
        actionPanel.add(calculateButton); // fügt Berechnen zur Bedienleiste hinzu

        JButton restartButton = new JButton("Neustart"); // erstellt die Schaltfläche für ein neues Feld
        restartButton.addActionListener(event -> delegate.onRestartClicked()); // meldet den Klick auf Neustart
        actionPanel.add(restartButton); // fügt Neustart zur Bedienleiste hinzu

        return actionPanel; // gibt die fertige Bedienleiste zurück
    }

    /**
     * Diese Methode aktualisiert die Zahl und die Hintergrundfarbe einer Zelle:
     * zeigt 0 auf blauem Hintergrund für Wasser und 1 auf grünem Hintergrund für
     * Land an.
     *
     * @param row   Zeilenindex der Zelle
     * @param col   Spaltenindex der Zelle
     * @param value 0 für Wasser, 1 für Land, 2 für Sand
     */
    public void setCellValue(int row, int col, int value) {

        JButton button = buttons[row][col]; // holt die Schaltfläche für diese Zelle
        button.setText(String.valueOf(value)); // zeigt den Feldwert als Zahl an

        if (value == 0) { // prüft, ob die Zelle Wasser ist
            button.setBackground(GuiConstants.WATER_COLOR); // färbt die Zelle blau
        } else if (value == 1) {
            button.setBackground(GuiConstants.LAND_COLOR); // färbt die Zelle grün
        } else if (value == 2) {
            button.setBackground(GuiConstants.SAND_COLOR); // färbt die Zelle gelb
        }
    }

    /**
     * Diese Methode setzt das Spielfeld zurück
     */
    public void resetCells() {

        for (int row = 0; row < buttons.length; row++) { // geht alle Zeilen durch
            for (int col = 0; col < buttons[row].length; col++) { // geht alle Zellen der Zeile durch
                setCellValue(row, col, 0); // zeigt die Zelle wieder als Wasser an
            }
        }
    }

    /**
     * Diese Methode zeigt die Anzahl der Inseln als Popup an
     * 
     * @param count
     */
    public void showResult(int islandCount, int sandCount) {
        JOptionPane.showMessageDialog(
                this, "Anzahl der Inseln: " + islandCount + "\n"+ "Anzahl der Sandzellen: " + sandCount, "Ergebnis",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
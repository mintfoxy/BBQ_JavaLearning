package gui;

import java.awt.*;
import javax.swing.*;

import data.GameDelegate;
import logic.GameConstants;

public class RootPanel extends JPanel {

    private JButton[][] buttons = new JButton[GameConstants.SIZE][GameConstants.SIZE];

    private GameDelegate delegate; // Verbindung zum Controller

    /**
     * Konstruktor
     */
    protected RootPanel(GameDelegate delegate) {

        super();

        this.delegate = delegate; // speichert den übergebenen Delegate

        initLayout();
        initComponents();
    }

    /**
     * Diese Methode erstellt das Layout
     */
    protected void initLayout() {

        setLayout(new GridLayout(GameConstants.SIZE, GameConstants.SIZE, 1, 1));
    }

    /**
     * Diese Methode erstellt alle Schaltflächen des Spielfeldes
     */
    protected void initComponents() {

        for (int row = 0; row < buttons.length; row++) {

            for (int col = 0; col < buttons[row].length; col++) {

                buttons[row][col] = new JButton();
                buttons[row][col].setBackground(Color.BLACK); // alle Zellen sind schwarz
                buttons[row][col].setFont(GuiConstants.FONT);

                final int currentRow = row; // speichert die Zeilenkoordinate der aktuellen Schaltfläche
                final int currentCol = col; // speichert die Spaltenkoordinate der aktuellen Schaltfläche

                buttons[row][col].addActionListener(event -> { // übergibt die Koordinaten der angeklickten Schaltfläche
                    delegate.onCellClicked(currentRow, currentCol);
                });

                add(buttons[row][col]);
            }
        }
    }

    /**
     * Diese Methode ändert die Farbe der angeklickten Schaltfläche
     */
    public void setCellColor(int row, int col, int player) {

        if (player == 1) {

            buttons[row][col].setBackground(Color.RED);

        } else if (player == 2) {

            buttons[row][col].setBackground(Color.WHITE);
        }
    }

    /**
     * Diese Methode zeigt eine Meldung bei einem ungültigen Spielzug
     */
    public void showInvalidMove() {

        JOptionPane.showMessageDialog(this, "Dieses Feld ist bereits belegt!");
    }

    /**
     * Diese Methode zeigt den Gewinner
     */
    public void showWinner(int player) {

        JOptionPane.showMessageDialog(this, "Spieler " + player + " hat gewonnen!");
    }

    /**
     * Diese Methode zeigt ein Unentschieden
     */
    public void showDraw() {

        JOptionPane.showMessageDialog(this, "Unentschieden!");
    }

    /**
     * Diese Methode deaktiviert alle Schaltflächen nach dem Spielende
     */
    public void disableButtons() {

        for (int row = 0; row < buttons.length; row++) {

            for (int col = 0; col < buttons[row].length; col++) {

                buttons[row][col].setEnabled(false);
            }
        }
    }
}
package gui;

import java.awt.Component;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import logic.GameConstants;

public final class BoardSizeDialog {

    private BoardSizeDialog() {
    }

    /**
     * Diese Methode zeigt einen Dialog zur Auswahl der Spielfeldgröße.
     *
     * @param parent         übergeordnetes Fenster oder null beim ersten Start
     * @param currentRows    vorausgewählte Anzahl der Zeilen
     * @param currentColumns vorausgewählte Anzahl der Spalten
     * @return gewählte Größe als Array mit Zeilen an Index 0 und Spalten an Index 1
     *         oder null, wenn der Dialog ohne OK geschlossen wird
     */
    public static int[] ask(Component parent, int currentRows, int currentColumns) { // Component parent sorgt dafür, dass der Dialog immer über dem Hauptfenster angezeigt wirc

        JComboBox<Integer> rowsInput = createSizeInput(currentRows); // Auswahl für die Zeilen
        JComboBox<Integer> columnsInput = createSizeInput(currentColumns); // Auswahl für die Spalten

        JLabel rowsLabel = new JLabel("Zeilen"); // Beschriftung für die Zeilenauswahl
        JLabel columnsLabel = new JLabel("Spalten"); // Beschriftung für die Spaltenauswahl

        rowsLabel.setLabelFor(rowsInput); // verbindet die Beschriftung mit der Zeilenauswahl
        columnsLabel.setLabelFor(columnsInput); // verbindet die Beschriftung mit der Spaltenauswahl

        Object[] fields = {rowsLabel, rowsInput, columnsLabel, columnsInput}; // Inhalt des Dialogs

        int choice = JOptionPane.showConfirmDialog(parent, fields, "Spielfeldgröße", // öffnet den Dialog
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE); // bietet OK und Abbrechen an

        if (choice != JOptionPane.OK_OPTION) { // prüft, ob der Dialog ohne OK geschlossen wurde
            return null; // gibt keine neue Größe zurück
        }

        int rows = (Integer) rowsInput.getSelectedItem(); // liest die gewählte Zeilenanzahl; (Integer) bedeutet cast: nutze das Objekt als Integer
        int columns = (Integer) columnsInput.getSelectedItem(); // liest die gewählte Spaltenanzahl

        return new int[] {rows, columns}; // gibt die Zeilen und Spalten zurück
    }

    /**
     * Diese Methode erstellt eine Auswahlliste mit allen erlaubten Größen,
     * fügt die ganzen Zahlen von 1 bis GameConstants.MAX_SIZE hinzu
     * und wählt den übergebenen Wert vor.
     *
     * @param currentValue Wert, der beim Öffnen des Dialogs ausgewählt ist
     * @return fertige Auswahlliste
     */
    private static JComboBox<Integer> createSizeInput(int currentValue) {

        JComboBox<Integer> input = new JComboBox<>(); // erstellt eine Auswahlliste (als Objekt) für Zahlen

        for (int size = 1; size <= GameConstants.MAX_SIZE; size++) { // geht die erlaubten Größen durch
            input.addItem(size); // fügt die Zahl zur Liste hinzu
        }

        input.setSelectedItem(currentValue); // wählt den aktuellen Wert vor

        return input; // gibt die fertige Liste zurück
    }
}
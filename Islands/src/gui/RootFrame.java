package gui;

import javax.swing.JFrame;

public final class RootFrame extends JFrame {

    public RootFrame() {

        super(GuiConstants.APP_NAME); // übergibt den Fenstertitel an den Konstruktor von JFrame
        setDefaultCloseOperation(EXIT_ON_CLOSE); // beendet die App beim Schließen des Fensters
        setResizable(false); // lässt die App die Fenstergröße bestimmen
    }

    /**
     * Diese Methode setzt das übergebene Panel als Inhalt des Hauptfensters
     * @param rootPanel das Panel mit dem Spielfeld und den drei Buttons
     */
    public void showBoard(RootPanel rootPanel) {

        setContentPane(rootPanel); // setzt das neue Spielfeld als Fensterinhalt
        pack(); // passt die Fenstergröße an den Inhalt an
        setLocationRelativeTo(null); // setzt das Fenster in die Mitte des Bildschirms
        setVisible(true); // zeigt das Fenster
    }
}
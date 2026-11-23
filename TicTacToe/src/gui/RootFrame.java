package gui;

import javax.swing.JFrame;

import data.GameDelegate;

public class RootFrame extends JFrame {

    private RootPanel rootPanel;

    /**
     * Konstruktor
     */
    public RootFrame(GameDelegate delegate) {

        super(GuiConstants.APP_NAME); // übergibt den Fenstertitel an den Konstruktor von JFrame
        setBounds(GuiConstants.FRAME_BOUNDS); // Position und Größe des Fensters
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        initComponents(delegate); // erstellt die Inhalte und fügt sie dem Fenster zu
        setVisible(true); // zeigt das Fenster
    }

    /**
     * Diese Methode erstellt die Komponenten
     */
    private void initComponents(GameDelegate delegate) {

        rootPanel = new RootPanel(delegate);
        add(rootPanel);
    }

    /**
     * Diese Methode gibt das RootPanel zurück
     */
    public RootPanel getRootPanel() {

        return rootPanel;
    }
}
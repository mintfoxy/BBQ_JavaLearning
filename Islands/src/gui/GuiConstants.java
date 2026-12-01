package gui;

import java.awt.Color;
import java.awt.Font;

final class GuiConstants {

    static final String APP_NAME = "Islands"; // Name der App
    static final int CELL_SIZE = 45; // Seitenlänge einer Zelle in Pixeln
    static final Font FONT = new Font("Helvetica", Font.PLAIN, 14); // Schrift für die Zahlen in den Zellen
    static final Color WATER_COLOR = new Color(136, 204, 221); // Hintergrundfarbe für Wasser
    static final Color LAND_COLOR = new Color(53, 53, 53); // Hintergrundfarbe für Land
    static final Color SAND_COLOR = new Color(255, 248, 0); // Hintergrundfarbe für Sand

    private GuiConstants() {
    }
}
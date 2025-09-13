import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.io.File;
import java.io.IOException;

public class FontLoader {

    public static Font loadFont(String fontPath, float fontSize) {
        try {
            File fontFile = new File(fontPath);
            Font customFont = Font.createFont(Font.TRUETYPE_FONT, fontFile);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(customFont);
            return customFont.deriveFont(fontSize);

        } catch (IOException | java.awt.FontFormatException e) {
            System.err.println("Error loading font: " + e.getMessage());
            return new Font("Arial", Font.PLAIN, (int)fontSize);
        }
    }
}
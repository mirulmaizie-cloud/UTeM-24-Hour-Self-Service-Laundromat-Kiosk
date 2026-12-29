import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

/**
 * Generates crisp vector-style icons programmatically for menus, toolbars, buttons, and panels.
 * Ensures >12 added icon features without external missing-file crashes.
 */
public class IconHelper {

    public static ImageIcon createIcon(String type, Color color, int size) {
        BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = img.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setStroke(new BasicStroke(2f));
        g2.setColor(color);

        int pad = 2;
        int w = size - 4;
        int h = size - 4;

        switch (type) {
            case "WASHER":
                g2.drawRect(pad, pad, w, h);
                g2.drawLine(pad, pad + 4, pad + w, pad + 4);
                g2.drawOval(pad + 3, pad + 6, w - 6, h - 8);
                break;
            case "DRYER":
                g2.drawRoundRect(pad, pad, w, h, 4, 4);
                g2.drawOval(pad + 2, pad + 3, w - 4, h - 5);
                g2.drawArc(pad + 4, pad + 5, w - 8, h - 9, 30, 180);
                break;
            case "VENDING":
                g2.drawRect(pad + 2, pad, w - 4, h);
                g2.drawLine(pad + 2, pad + h / 2, pad + w - 2, pad + h / 2);
                g2.fillRect(pad + 4, pad + h - 4, w - 8, 3);
                break;
            case "PAY":
                g2.fillRoundRect(pad, pad + 2, w, h - 4, 4, 4);
                g2.setColor(Color.WHITE);
                g2.drawLine(pad + 2, pad + 6, pad + w - 2, pad + 6);
                break;
            case "RESET":
                g2.drawArc(pad + 1, pad + 1, w - 2, h - 2, 45, 270);
                g2.fillPolygon(new int[]{size - 3, size - 7, size - 3}, new int[]{3, 3, 7}, 3);
                break;
            case "EXIT":
                g2.drawLine(pad + 2, pad + 2, size - 4, size - 4);
                g2.drawLine(size - 4, pad + 2, pad + 2, size - 4);
                break;
            case "SAVE":
                g2.drawRect(pad, pad, w, h);
                g2.fillRect(pad + 3, pad, w - 6, 5);
                g2.drawRect(pad + 3, pad + 8, w - 6, h - 8);
                break;
            case "HISTORY":
                g2.drawRect(pad + 1, pad, w - 2, h);
                g2.drawLine(pad + 4, pad + 4, size - 5, pad + 4);
                g2.drawLine(pad + 4, pad + 8, size - 5, pad + 8);
                g2.drawLine(pad + 4, pad + 12, size - 7, pad + 12);
                break;
            case "CSV":
                g2.drawRect(pad, pad + 1, w, h - 2);
                g2.drawLine(pad, pad + h / 2, pad + w, pad + h / 2);
                g2.drawLine(pad + w / 2, pad + 1, pad + w / 2, pad + h - 1);
                break;
            case "MACHINE":
                g2.fillOval(pad + 1, pad + 1, w - 2, h - 2);
                g2.setColor(Color.WHITE);
                g2.drawLine(pad + 4, size / 2, size / 2 - 1, size - 5);
                g2.drawLine(size / 2 - 1, size - 5, size - 4, pad + 4);
                break;
            case "HELP":
                g2.drawOval(pad, pad, w, h);
                g2.setFont(new Font("SansSerif", Font.BOLD, size - 5));
                g2.drawString("?", size / 2 - 3, size - 4);
                break;
            case "ABOUT":
                g2.fillOval(pad, pad, w, h);
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("SansSerif", Font.BOLD, size - 5));
                g2.drawString("i", size / 2 - 2, size - 4);
                break;
            case "EWALLET":
                g2.drawRect(pad, pad, w, h);
                g2.fillRect(pad + 3, pad + 3, 4, 4);
                g2.fillRect(size - 7, pad + 3, 4, 4);
                g2.fillRect(pad + 3, size - 7, 4, 4);
                break;
            default:
                g2.fillOval(pad, pad, w, h);
                break;
        }

        g2.dispose();
        return new ImageIcon(img);
    }
}
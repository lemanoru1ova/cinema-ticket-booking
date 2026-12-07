import java.awt.Color;
import java.awt.Font;

public class UITheme {

    public static final Color BG_COLOR     = new Color(0x111318);
    public static final Color CARD_COLOR   = new Color(0x252833);
    public static final Color GOLD         = new Color(0xE5B94B);
    public static final Color GREEN        = new Color(0x4CAF50);
    public static final Color RED          = new Color(0xE53935);
    public static final Color TEXT_COLOR   = new Color(0xF0F0F0);
    public static final Color MUTED_TEXT   = new Color(0x9AA0AB);
    public static final Color BORDER_COLOR = new Color(0x3A3F4D);

    public static final Font FONT_TITLE    = new Font("Segoe UI", Font.BOLD, 28);
    public static final Font FONT_SUBTITLE = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font FONT_BODY     = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_BUTTON   = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font FONT_SMALL    = new Font("Segoe UI", Font.PLAIN, 12);

    public static javax.swing.JButton createButton(String text, Color bgColor, Color fgColor) {
        javax.swing.JButton btn = new javax.swing.JButton(text);
        btn.setFont(FONT_BUTTON);
        btn.setBackground(bgColor);
        btn.setForeground(fgColor);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 20, 10, 20));
        return btn;
    }

    public static javax.swing.JLabel createTitleLabel(String text) {
        javax.swing.JLabel label = new javax.swing.JLabel(text);
        label.setFont(FONT_TITLE);
        label.setForeground(GOLD);
        return label;
    }

    public static javax.swing.JLabel createBodyLabel(String text) {
        javax.swing.JLabel label = new javax.swing.JLabel(text);
        label.setFont(FONT_BODY);
        label.setForeground(TEXT_COLOR);
        return label;
    }
}
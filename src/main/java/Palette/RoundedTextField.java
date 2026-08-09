package Palette;

import java.awt.*;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class RoundedTextField extends JTextField {

    public RoundedTextField() {

        setOpaque(false);

        setBorder(new EmptyBorder(10, 15, 10, 15));

        setForeground(Color.BLACK);

        setBackground(Color.WHITE);

        setFont(new Font("SansSerif", Font.PLAIN, 14));
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.setColor(getBackground());

        g2.fillRoundRect(
            0,
            0,
            getWidth(),
            getHeight(),
            25,
            25
        );

        super.paintComponent(g);
    }

    @Override
    protected void paintBorder(Graphics g) {

        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.setColor(new Color(220, 220, 220));

        g2.drawRoundRect(
            0,
            0,
            getWidth() - 1,
            getHeight() - 1,
            25,
            25
        );
    }
}
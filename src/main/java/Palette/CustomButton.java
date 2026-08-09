package Palette;

import java.awt.*;
import javax.swing.JButton;

public class CustomButton extends JButton {

    public CustomButton() {

        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);

        setForeground(Color.WHITE);

        setBackground(new Color(76, 110, 245));

        setCursor(new Cursor(Cursor.HAND_CURSOR));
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
            20,
            20
        );

        super.paintComponent(g);
    }

    @Override
    protected void paintBorder(Graphics g) {

    }
}
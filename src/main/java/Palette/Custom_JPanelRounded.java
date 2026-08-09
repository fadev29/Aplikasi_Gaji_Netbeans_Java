package Palette;

import java.awt.*;
import javax.swing.*;

public class Custom_JPanelRounded extends JPanel {

    private int radius = 30;

    public Custom_JPanelRounded() {
        setOpaque(false);
        setBackground(new Color(242, 242, 242));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);

        g2.dispose();
        super.paintComponent(g);
    }
}
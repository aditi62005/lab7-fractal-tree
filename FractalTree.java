import javax.swing.*;
import java.awt.*;

public class FractalTree extends JPanel {
    private final int md = 10;
    private final int base = 140;
    private final double k = 0.72;
    private final double da = 22.0;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int x = getWidth() / 2;
        int y = getHeight() - 60;
        drawTree(g2, x, y, -90.0, md);
    }

    private void drawTree(Graphics g, int x1, int y1, double a, int d) {
        if (d == 0) return;
        double len = base * Math.pow(k, md - d);
        int x2 = (int) (x1 + len * Math.cos(Math.toRadians(a)));
        int y2 = (int) (y1 + len * Math.sin(Math.toRadians(a)));
        g.drawLine(x1, y1, x2, y2);
        drawTree(g, x2, y2, a - da, d - 1);
        drawTree(g, x2, y2, a + da, d - 1);
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Recursive Fractal Tree");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(800, 700);
        f.add(new FractalTree());
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.time.LocalTime;

public class AnalogClockPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private final LocalTime fixedTime;

    public AnalogClockPanel() {
        this(null);
    }

    public AnalogClockPanel(LocalTime fixedTime) {
        this.fixedTime = fixedTime;
        setPreferredSize(new Dimension(360, 360));
        setBackground(new Color(245, 247, 250));
        if (fixedTime == null) {
            new Timer(1000, e -> repaint()).start();
        }
    }

    private void drawHand(Graphics2D g, int cx, int cy, double angle, int len, float width, Color c) {
        int x = cx + (int) (len * Math.sin(angle));
        int y = cy - (int) (len * Math.cos(angle));
        g.setColor(c);
        g.setStroke(new BasicStroke(width, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.drawLine(cx, cy, x, y);
    }

    @Override
    protected void paintComponent(Graphics g0) {
        super.paintComponent(g0);
        Graphics2D g = (Graphics2D) g0;
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();
        int r = Math.min(w, h) / 2 - 20;
        int cx = w / 2;
        int cy = h / 2;

        g.setColor(Color.WHITE);
        g.fillOval(cx - r, cy - r, 2 * r, 2 * r);
        g.setColor(new Color(40, 55, 90));
        g.setStroke(new BasicStroke(6));
        g.drawOval(cx - r, cy - r, 2 * r, 2 * r);

        g.setFont(new Font("SansSerif", Font.BOLD, 18));
        for (int i = 0; i < 60; i++) {
            double a = Math.toRadians(i * 6);
            int inner = (i % 5 == 0) ? r - 16 : r - 8;
            g.setStroke(new BasicStroke(i % 5 == 0 ? 3 : 1));
            g.drawLine(cx + (int) (inner * Math.sin(a)), cy - (int) (inner * Math.cos(a)),
                       cx + (int) ((r - 4) * Math.sin(a)), cy - (int) ((r - 4) * Math.cos(a)));
            if (i % 5 == 0) {
                String num = String.valueOf(i == 0 ? 12 : i / 5);
                FontMetrics fm = g.getFontMetrics();
                int nx = cx + (int) ((r - 34) * Math.sin(a)) - fm.stringWidth(num) / 2;
                int ny = cy - (int) ((r - 34) * Math.cos(a)) + fm.getAscent() / 2 - 2;
                g.drawString(num, nx, ny);
            }
        }

        LocalTime t = (fixedTime != null) ? fixedTime : LocalTime.now();
        double sec = t.getSecond();
        double min = t.getMinute() + sec / 60.0;
        double hr = (t.getHour() % 12) + min / 60.0;

        drawHand(g, cx, cy, Math.toRadians(hr * 30), (int) (r * 0.5), 7f, new Color(40, 55, 90));
        drawHand(g, cx, cy, Math.toRadians(min * 6), (int) (r * 0.75), 4.5f, new Color(40, 55, 90));
        drawHand(g, cx, cy, Math.toRadians(sec * 6), (int) (r * 0.85), 2f, new Color(210, 50, 50));

        g.setColor(new Color(210, 50, 50));
        g.fillOval(cx - 6, cy - 6, 12, 12);

        g.setFont(new Font("Monospaced", Font.PLAIN, 14));
        g.setColor(Color.DARK_GRAY);
        String digital = String.format("%02d:%02d:%02d", t.getHour(), t.getMinute(), t.getSecond());
        g.drawString(digital, cx - g.getFontMetrics().stringWidth(digital) / 2, cy + r / 2);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Analog Clock");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new AnalogClockPanel());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

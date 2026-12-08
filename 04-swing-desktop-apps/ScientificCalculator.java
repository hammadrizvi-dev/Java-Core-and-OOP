import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ScientificCalculator extends JFrame implements ActionListener {
    private static final long serialVersionUID = 1L;
    JTextField display = new JTextField("0");
    JLabel history = new JLabel(" ");
    double first = 0;
    String op = "";
    boolean fresh = true;

    String[] keys = {
        "sin", "cos", "tan", "log", "ln",
        "x²", "√", "xʸ", "1/x", "n!",
        "7", "8", "9", "÷", "C",
        "4", "5", "6", "×", "⌫",
        "1", "2", "3", "−", "π",
        "±", "0", ".", "+", "="
    };

    public ScientificCalculator() {
        super("Scientific Calculator");
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(new Color(30, 34, 45));
        top.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        history.setForeground(new Color(150, 160, 180));
        history.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setFont(new Font("SansSerif", Font.BOLD, 30));
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setEditable(false);
        display.setBorder(null);
        display.setBackground(new Color(30, 34, 45));
        display.setForeground(Color.WHITE);
        top.add(history, BorderLayout.NORTH);
        top.add(display, BorderLayout.CENTER);

        JPanel pad = new JPanel(new GridLayout(6, 5, 5, 5));
        pad.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        pad.setBackground(new Color(45, 50, 64));
        for (String k : keys) {
            JButton b = new JButton(k);
            b.setFont(new Font("SansSerif", Font.PLAIN, 16));
            b.setFocusPainted(false);
            b.setOpaque(true);
            b.setBorderPainted(false);
            if (k.matches("[0-9.]")) b.setBackground(new Color(225, 228, 235));
            else if (k.equals("=")) { b.setBackground(new Color(255, 149, 0)); b.setForeground(Color.WHITE); }
            else if (k.matches("[÷×−+]")) b.setBackground(new Color(255, 205, 140));
            else b.setBackground(new Color(170, 180, 200));
            b.addActionListener(this);
            pad.add(b);
        }
        setLayout(new BorderLayout());
        add(top, BorderLayout.NORTH);
        add(pad, BorderLayout.CENTER);
        setSize(380, 460);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    double value() { return Double.parseDouble(display.getText()); }

    void show(double v) {
        if (v == (long) v) display.setText(String.valueOf((long) v));
        else display.setText(String.valueOf(Math.round(v * 1e8) / 1e8));
        fresh = true;
    }

    static double fact(int n) { double f = 1; for (int i = 2; i <= n; i++) f *= i; return f; }

    double compute(double a, double b, String o) {
        switch (o) {
            case "+": return a + b;
            case "−": return a - b;
            case "×": return a * b;
            case "÷": return a / b;
            case "xʸ": return Math.pow(a, b);
        }
        return b;
    }

    public void press(String k) {
        if (k.matches("[0-9]")) {
            display.setText(fresh || display.getText().equals("0") ? k : display.getText() + k);
            fresh = false;
        } else if (k.equals(".")) {
            if (fresh) { display.setText("0."); fresh = false; }
            else if (!display.getText().contains(".")) display.setText(display.getText() + ".");
        } else if (k.matches("[÷×−+]|xʸ")) {
            first = value(); op = k; fresh = true;
            history.setText(display.getText() + " " + (k.equals("xʸ") ? "^" : k));
        } else if (k.equals("=")) {
            double second = value();
            history.setText(history.getText() + " " + display.getText() + " =");
            show(compute(first, second, op)); op = "";
        } else if (k.equals("C")) {
            display.setText("0"); history.setText(" "); op = ""; fresh = true;
        } else if (k.equals("⌫")) {
            String s = display.getText();
            display.setText(s.length() > 1 ? s.substring(0, s.length() - 1) : "0");
        } else {
            double x = value();
            double r;
            switch (k) {
                case "sin": r = Math.sin(Math.toRadians(x)); break;
                case "cos": r = Math.cos(Math.toRadians(x)); break;
                case "tan": r = Math.tan(Math.toRadians(x)); break;
                case "log": r = Math.log10(x); break;
                case "ln":  r = Math.log(x); break;
                case "x²":  r = x * x; break;
                case "√":   r = Math.sqrt(x); break;
                case "1/x": r = 1 / x; break;
                case "n!":  r = fact((int) x); break;
                case "π":   r = Math.PI; break;
                case "±":   r = -x; break;
                default:    r = x;
            }
            history.setText(k.equals("π") ? "π" : k + "(" + display.getText() + ")");
            show(r);
        }
    }

    public void actionPerformed(ActionEvent e) { press(e.getActionCommand()); }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ScientificCalculator().setVisible(true));
    }
}

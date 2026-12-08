import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.io.*;

public class MiniWord extends JFrame {
    private static final long serialVersionUID = 1L;
    JTextPane editor = new JTextPane();
    JLabel status = new JLabel("  Words: 0   Characters: 0");
    JComboBox<String> fontBox = new JComboBox<>(new String[]{"Serif", "SansSerif", "Monospaced", "Georgia"});
    JComboBox<Integer> sizeBox = new JComboBox<>(new Integer[]{10, 12, 14, 16, 18, 24, 32});
    File current;

    public MiniWord() {
        super("MiniWord - Untitled");
        setJMenuBar(buildMenu());

        JToolBar bar = new JToolBar();
        bar.setFloatable(false);
        bar.add(button("B", new StyledEditorKit.BoldAction(), Font.BOLD));
        bar.add(button("I", new StyledEditorKit.ItalicAction(), Font.ITALIC));
        bar.add(button("U", new StyledEditorKit.UnderlineAction(), Font.PLAIN));
        bar.addSeparator();
        bar.add(fontBox);
        bar.add(sizeBox);
        bar.addSeparator();
        bar.add(button("Left",   new StyledEditorKit.AlignmentAction("L", StyleConstants.ALIGN_LEFT), Font.PLAIN));
        bar.add(button("Center", new StyledEditorKit.AlignmentAction("C", StyleConstants.ALIGN_CENTER), Font.PLAIN));
        bar.add(button("Right",  new StyledEditorKit.AlignmentAction("R", StyleConstants.ALIGN_RIGHT), Font.PLAIN));
        JButton colour = new JButton("Colour");
        colour.addActionListener(e -> {
            Color c = JColorChooser.showDialog(this, "Text colour", Color.BLACK);
            if (c != null) new StyledEditorKit.ForegroundAction("fg", c).actionPerformed(null);
        });
        bar.add(colour);

        sizeBox.setSelectedItem(14);
        fontBox.addActionListener(e -> new StyledEditorKit.FontFamilyAction("f", (String) fontBox.getSelectedItem()).actionPerformed(null));
        sizeBox.addActionListener(e -> new StyledEditorKit.FontSizeAction("s", (Integer) sizeBox.getSelectedItem()).actionPerformed(null));

        editor.setFont(new Font("Serif", Font.PLAIN, 14));
        editor.setMargin(new Insets(20, 30, 20, 30));
        editor.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { count(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { count(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { }
        });

        add(bar, BorderLayout.NORTH);
        add(new JScrollPane(editor), BorderLayout.CENTER);
        add(status, BorderLayout.SOUTH);
        setSize(720, 480);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    JButton button(String text, Action a, int style) {
        JButton b = new JButton(a);
        b.setText(text);
        b.setFont(new Font("Serif", style, 14));
        b.setFocusable(false);
        return b;
    }

    JMenuBar buildMenu() {
        JMenuBar mb = new JMenuBar();
        JMenu file = new JMenu("File");
        JMenuItem n = new JMenuItem("New"), o = new JMenuItem("Open"), s = new JMenuItem("Save"), x = new JMenuItem("Exit");
        n.addActionListener(e -> { editor.setText(""); current = null; setTitle("MiniWord - Untitled"); });
        o.addActionListener(e -> openFile());
        s.addActionListener(e -> saveFile());
        x.addActionListener(e -> System.exit(0));
        file.add(n); file.add(o); file.add(s); file.addSeparator(); file.add(x);

        JMenu edit = new JMenu("Edit");
        JMenuItem cut = new JMenuItem(new DefaultEditorKit.CutAction()); cut.setText("Cut");
        JMenuItem copy = new JMenuItem(new DefaultEditorKit.CopyAction()); copy.setText("Copy");
        JMenuItem paste = new JMenuItem(new DefaultEditorKit.PasteAction()); paste.setText("Paste");
        JMenuItem all = new JMenuItem("Select All");
        all.addActionListener(e -> editor.selectAll());
        edit.add(cut); edit.add(copy); edit.add(paste); edit.add(all);

        JMenu help = new JMenu("Help");
        JMenuItem about = new JMenuItem("About");
        about.addActionListener(e -> JOptionPane.showMessageDialog(this, "MiniWord v1.0\nBuilt with Java Swing"));
        help.add(about);

        mb.add(file); mb.add(edit); mb.add(help);
        return mb;
    }

    void count() {
        String t = editor.getText().trim();
        int words = t.isEmpty() ? 0 : t.split("\\s+").length;
        status.setText("  Words: " + words + "   Characters: " + editor.getText().length());
    }

    void openFile() {
        JFileChooser fc = new JFileChooser();
        if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            current = fc.getSelectedFile();
            try (BufferedReader br = new BufferedReader(new FileReader(current))) {
                editor.read(br, null);
                setTitle("MiniWord - " + current.getName());
                count();
            } catch (IOException ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
        }
    }

    void saveFile() {
        if (current == null) {
            JFileChooser fc = new JFileChooser();
            if (fc.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;
            current = fc.getSelectedFile();
        }
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(current))) {
            editor.write(bw);
            setTitle("MiniWord - " + current.getName());
        } catch (IOException ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MiniWord().setVisible(true));
    }
}

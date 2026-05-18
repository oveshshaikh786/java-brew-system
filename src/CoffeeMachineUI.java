import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class CoffeeMachineUI extends JFrame {

    // Palette
    private static final Color BG          = new Color(28, 18, 10);
    private static final Color CARD        = new Color(48, 32, 18);
    private static final Color CARD_BORDER = new Color(90, 60, 30);
    private static final Color ACCENT      = new Color(195, 130, 55);
    private static final Color ACCENT_HOV  = new Color(220, 155, 75);
    private static final Color TEXT        = new Color(240, 220, 185);
    private static final Color TEXT_MUTED  = new Color(155, 130, 95);
    private static final Color TAB_OFF     = new Color(60, 42, 22);
    private static final Color SUCCESS     = new Color(38, 68, 28);
    private static final Color ERROR_COL   = new Color(88, 28, 28);
    private static final Color CLEAR_COL   = new Color(70, 45, 20);
    private static final Color HISTORY_BG  = new Color(35, 22, 10);

    // Espresso controls
    private JComboBox<String> espressoRoastBox;
    private JSpinner          servingsSpinner;

    // Latte controls
    private JComboBox<String> latteRoastBox;
    private JComboBox<String> milkTypeBox;
    private JCheckBox         syrupCheck;
    private JComboBox<String> syrupFlavorBox;
    private JLabel            syrupFlavorLabel;

    // Shared
    private JPanel     formCards;
    private CardLayout cardLayout;
    private JButton    espressoTab;
    private JButton    latteTab;
    private JTextArea  receiptArea;
    private DefaultListModel<String> historyModel;
    private JList<String>            historyList;
    private String     activeTab = "espresso";

    private static final DateTimeFormatter TIME_FMT =
        DateTimeFormatter.ofPattern("HH:mm:ss");

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CoffeeMachineUI().setVisible(true));
    }

    public CoffeeMachineUI() {
        super("Java Brew System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 820);
        setMinimumSize(new Dimension(480, 700));
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BG);
        root.add(buildHeader(),  BorderLayout.NORTH);
        root.add(buildCenter(),  BorderLayout.CENTER);
        root.add(buildFooter(),  BorderLayout.SOUTH);
        setContentPane(root);
    }

    // ── Header ─────────────────────────────────────────────────────────────
    private JPanel buildHeader() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(CARD);
        p.setBorder(new MatteBorder(0, 0, 2, 0, CARD_BORDER));

        JLabel title = new JLabel("Java Brew System", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 26));
        title.setForeground(ACCENT);
        title.setBorder(new EmptyBorder(16, 0, 4, 0));

        JLabel sub = new JLabel("Your personal coffee machine", SwingConstants.CENTER);
        sub.setFont(new Font("SansSerif", Font.PLAIN, 12));
        sub.setForeground(TEXT_MUTED);
        sub.setBorder(new EmptyBorder(0, 0, 12, 0));

        p.add(title, BorderLayout.CENTER);
        p.add(sub,   BorderLayout.SOUTH);
        return p;
    }

    // ── Centre ─────────────────────────────────────────────────────────────
    private JPanel buildCenter() {
        JPanel p = new JPanel(new BorderLayout(0, 0));
        p.setBackground(BG);

        // Top: tabs + form
        JPanel top = new JPanel(new BorderLayout(0, 12));
        top.setBackground(BG);
        top.setBorder(new EmptyBorder(16, 20, 12, 20));
        top.add(buildTabs(),     BorderLayout.NORTH);
        top.add(buildFormArea(), BorderLayout.CENTER);
        p.add(top, BorderLayout.NORTH);

        // Bottom: receipt + history
        JPanel bottom = new JPanel(new BorderLayout(0, 10));
        bottom.setBackground(BG);
        bottom.setBorder(new EmptyBorder(0, 20, 10, 20));
        bottom.add(buildReceiptPanel(), BorderLayout.NORTH);
        bottom.add(buildHistoryPanel(), BorderLayout.CENTER);
        p.add(bottom, BorderLayout.CENTER);

        return p;
    }

    // ── Tabs ───────────────────────────────────────────────────────────────
    private JPanel buildTabs() {
        JPanel p = new JPanel(new GridLayout(1, 2, 6, 0));
        p.setBackground(BG);

        espressoTab = tabButton("Espresso", true);
        latteTab    = tabButton("Latte",    false);

        espressoTab.addActionListener(e -> switchTab("espresso"));
        latteTab   .addActionListener(e -> switchTab("latte"));

        p.add(espressoTab);
        p.add(latteTab);
        return p;
    }

    private JButton tabButton(String text, boolean active) {
        JButton b = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                                    RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        b.setFont(new Font("SansSerif", Font.BOLD, 14));
        b.setForeground(active ? BG : TEXT_MUTED);
        b.setBackground(active ? ACCENT : TAB_OFF);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setContentAreaFilled(false);
        b.setOpaque(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(0, 40));
        return b;
    }

    private void switchTab(String tab) {
        activeTab = tab;
        cardLayout.show(formCards, tab);
        boolean isEspresso = tab.equals("espresso");
        espressoTab.setBackground(isEspresso ? ACCENT : TAB_OFF);
        espressoTab.setForeground(isEspresso ? BG : TEXT_MUTED);
        latteTab   .setBackground(isEspresso ? TAB_OFF : ACCENT);
        latteTab   .setForeground(isEspresso ? TEXT_MUTED : BG);
        clearReceipt();
    }

    // ── Form cards ─────────────────────────────────────────────────────────
    private JPanel buildFormArea() {
        cardLayout = new CardLayout();
        formCards  = new JPanel(cardLayout);
        formCards.setBackground(BG);
        formCards.add(buildEspressoForm(), "espresso");
        formCards.add(buildLatteForm(),    "latte");
        return formCards;
    }

    private JPanel buildEspressoForm() {
        JPanel card = card();

        card.add(sectionLabel("Espresso Options"), gbc(0, 0, 2));

        card.add(fieldLabel("Roast"),    gbc(0, 1));
        espressoRoastBox = styledCombo(new String[]{"light", "medium", "dark"});
        card.add(espressoRoastBox,       gbc(1, 1));

        card.add(fieldLabel("Servings"), gbc(0, 2));
        servingsSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 20, 1));
        styleSpinner(servingsSpinner);
        card.add(servingsSpinner,        gbc(1, 2));

        card.add(buildButtonRow(),       gbcFull(0, 3, 2));
        return card;
    }

    private JPanel buildLatteForm() {
        JPanel card = card();

        card.add(sectionLabel("Latte Options"), gbc(0, 0, 2));

        card.add(fieldLabel("Roast"),      gbc(0, 1));
        latteRoastBox = styledCombo(new String[]{"light", "medium", "dark"});
        card.add(latteRoastBox,            gbc(1, 1));

        card.add(fieldLabel("Milk Type"),  gbc(0, 2));
        milkTypeBox = styledCombo(new String[]{"whole", "skim", "almond", "oat"});
        card.add(milkTypeBox,              gbc(1, 2));

        card.add(fieldLabel("Add Syrup?"), gbc(0, 3));
        syrupCheck = new JCheckBox();
        syrupCheck.setOpaque(false);
        syrupCheck.addActionListener(e -> {
            boolean on = syrupCheck.isSelected();
            syrupFlavorLabel.setVisible(on);
            syrupFlavorBox  .setVisible(on);
        });
        card.add(syrupCheck,               gbc(1, 3));

        syrupFlavorLabel = fieldLabel("Syrup Flavor");
        syrupFlavorLabel.setVisible(false);
        card.add(syrupFlavorLabel,         gbc(0, 4));

        syrupFlavorBox = styledCombo(new String[]{"vanilla", "caramel", "hazelnut"});
        syrupFlavorBox.setVisible(false);
        card.add(syrupFlavorBox,           gbc(1, 4));

        card.add(buildButtonRow(),         gbcFull(0, 5, 2));
        return card;
    }

    // ── Button row (Order + Clear) ──────────────────────────────────────────
    private JPanel buildButtonRow() {
        JPanel row = new JPanel(new GridLayout(1, 2, 8, 0));
        row.setOpaque(false);
        row.setBorder(new EmptyBorder(12, 0, 0, 0));
        row.add(buildOrderButton());
        row.add(buildClearButton());
        return row;
    }

    private JButton buildOrderButton() {
        JButton btn = roundButton("Order Now", ACCENT, ACCENT_HOV, BG);
        btn.addActionListener(e -> placeOrder());
        return btn;
    }

    private JButton buildClearButton() {
        JButton btn = roundButton("Clear", CLEAR_COL, new Color(95, 65, 30), TEXT_MUTED);
        btn.addActionListener(e -> clearReceipt());
        return btn;
    }

    private JButton roundButton(String label, Color bg, Color hover, Color fg) {
        JButton btn = new JButton(label) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                                    RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ? hover : bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setForeground(fg);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(0, 42));
        return btn;
    }

    // ── Receipt panel ──────────────────────────────────────────────────────
    private JPanel buildReceiptPanel() {
        JPanel wrapper = new JPanel(new BorderLayout(0, 6));
        wrapper.setBackground(BG);

        JLabel lbl = new JLabel("Last Order");
        lbl.setFont(new Font("SansSerif", Font.BOLD, 12));
        lbl.setForeground(TEXT_MUTED);
        wrapper.add(lbl, BorderLayout.NORTH);

        receiptArea = new JTextArea(7, 0);
        receiptArea.setEditable(false);
        receiptArea.setBackground(CARD);
        receiptArea.setForeground(TEXT);
        receiptArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        receiptArea.setBorder(new EmptyBorder(10, 12, 10, 12));
        receiptArea.setLineWrap(true);

        JScrollPane scroll = new JScrollPane(receiptArea);
        scroll.setBorder(new LineBorder(CARD_BORDER, 1));
        scroll.setPreferredSize(new Dimension(0, 160));
        wrapper.add(scroll, BorderLayout.CENTER);
        return wrapper;
    }

    // ── History panel ──────────────────────────────────────────────────────
    private JPanel buildHistoryPanel() {
        JPanel wrapper = new JPanel(new BorderLayout(0, 6));
        wrapper.setBackground(BG);

        // Header row: label + clear history button
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG);

        JLabel lbl = new JLabel("Order History");
        lbl.setFont(new Font("SansSerif", Font.BOLD, 12));
        lbl.setForeground(TEXT_MUTED);
        header.add(lbl, BorderLayout.WEST);

        JButton clearHist = new JButton("Clear History");
        clearHist.setFont(new Font("SansSerif", Font.PLAIN, 11));
        clearHist.setForeground(TEXT_MUTED);
        clearHist.setBackground(BG);
        clearHist.setBorderPainted(false);
        clearHist.setFocusPainted(false);
        clearHist.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        clearHist.addActionListener(e -> historyModel.clear());
        header.add(clearHist, BorderLayout.EAST);

        wrapper.add(header, BorderLayout.NORTH);

        historyModel = new DefaultListModel<>();
        historyList  = new JList<>(historyModel);
        historyList.setBackground(HISTORY_BG);
        historyList.setForeground(TEXT_MUTED);
        historyList.setFont(new Font("Monospaced", Font.PLAIN, 12));
        historyList.setSelectionBackground(CARD);
        historyList.setSelectionForeground(TEXT);
        historyList.setBorder(new EmptyBorder(6, 10, 6, 10));
        historyList.setFixedCellHeight(22);

        JScrollPane scroll = new JScrollPane(historyList);
        scroll.setBorder(new LineBorder(CARD_BORDER, 1));
        scroll.setPreferredSize(new Dimension(0, 130));
        wrapper.add(scroll, BorderLayout.CENTER);

        return wrapper;
    }

    // ── Footer ─────────────────────────────────────────────────────────────
    private JPanel buildFooter() {
        JPanel p = new JPanel();
        p.setBackground(CARD);
        p.setBorder(new MatteBorder(1, 0, 0, 0, CARD_BORDER));
        JLabel lbl = new JLabel("Java Brew System  -  Swing Edition");
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 11));
        lbl.setForeground(TEXT_MUTED);
        lbl.setBorder(new EmptyBorder(8, 0, 8, 0));
        p.add(lbl);
        return p;
    }

    // ── Order logic ────────────────────────────────────────────────────────
    private void placeOrder() {
        if (activeTab.equals("espresso")) orderEspresso();
        else orderLatte();
    }

    private void orderEspresso() {
        String roast    = (String) espressoRoastBox.getSelectedItem();
        int    servings = (int)    servingsSpinner.getValue();
        try {
            Espresso e = new Espresso("Espresso", roast, 2.50, servings);
            String receipt =
                "+--------------------------+\n" +
                "|     ORDER CONFIRMED      |\n" +
                "+--------------------------+\n" +
                "\n" +
                "  Drink     : Espresso\n" +
                "  Roast     : " + roast + "\n" +
                "  Caffeine  : " + e.caffeineLevelInMg + " mg\n" +
                "  Servings  : " + servings + "\n" +
                "  Price/cup : $2.50\n" +
                "  Total     : $" + String.format("%.2f", 2.50 * servings) + "\n" +
                "\n" +
                "  Grinding beans...  [done]\n" +
                "  Brewing espresso... [done]\n" +
                "\n" +
                "  Enjoy your coffee!";
            showReceipt(SUCCESS, receipt);
            addHistory("Espresso", roast, servings + " serving(s)",
                       "$" + String.format("%.2f", 2.50 * servings));
        } catch (ArithmeticException ex) {
            showReceipt(ERROR_COL, "Error: " + ex.getMessage());
        }
    }

    private void orderLatte() {
        String roast = (String) latteRoastBox.getSelectedItem();
        String milk  = (String) milkTypeBox.getSelectedItem();
        String syrup = syrupCheck.isSelected()
                       ? (String) syrupFlavorBox.getSelectedItem()
                       : "none";
        try {
            Latte l = new Latte("Latte", roast, 3.50, milk, syrup);
            String receipt =
                "+--------------------------+\n" +
                "|     ORDER CONFIRMED      |\n" +
                "+--------------------------+\n" +
                "\n" +
                "  Drink     : Latte\n" +
                "  Roast     : " + roast + "\n" +
                "  Caffeine  : " + l.caffeineLevelInMg + " mg\n" +
                "  Milk      : " + milk + "\n" +
                "  Syrup     : " + syrup + "\n" +
                "  Total     : $3.50\n" +
                "\n" +
                "  Grinding beans... [done]\n" +
                "  Steaming milk...  [done]\n" +
                "  Brewing latte...  [done]\n" +
                "\n" +
                "  Enjoy your coffee!";
            showReceipt(SUCCESS, receipt);
            addHistory("Latte", roast, milk + " milk", "$3.50");
        } catch (IllegalArgumentException ex) {
            showReceipt(ERROR_COL, "Error: " + ex.getMessage());
        }
    }

    private void addHistory(String drink, String roast, String detail, String total) {
        String time = LocalTime.now().format(TIME_FMT);
        String entry = String.format("[%s]  %-9s  %-8s  %-16s  %s",
                                     time, drink, roast, detail, total);
        historyModel.add(0, entry);          // newest at top
        historyList.ensureIndexIsVisible(0);
    }

    private void showReceipt(Color bg, String text) {
        receiptArea.setBackground(bg);
        receiptArea.setText(text);
    }

    private void clearReceipt() {
        receiptArea.setBackground(CARD);
        receiptArea.setText("");
    }

    // ── UI helpers ─────────────────────────────────────────────────────────
    private JPanel card() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(CARD);
        p.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(CARD_BORDER, 1, true),
            new EmptyBorder(18, 22, 18, 22)
        ));
        return p;
    }

    private JLabel sectionLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.BOLD, 15));
        l.setForeground(ACCENT);
        l.setBorder(new EmptyBorder(0, 0, 8, 0));
        return l;
    }

    private JLabel fieldLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.PLAIN, 13));
        l.setForeground(TEXT_MUTED);
        return l;
    }

    private JComboBox<String> styledCombo(String[] items) {
        JComboBox<String> cb = new JComboBox<>(items);
        cb.setBackground(new Color(65, 45, 25));
        cb.setForeground(TEXT);
        cb.setFont(new Font("SansSerif", Font.PLAIN, 13));
        cb.setFocusable(false);
        return cb;
    }

    private void styleSpinner(JSpinner spinner) {
        JFormattedTextField tf =
            ((JSpinner.DefaultEditor) spinner.getEditor()).getTextField();
        tf.setBackground(new Color(65, 45, 25));
        tf.setForeground(TEXT);
        tf.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tf.setCaretColor(TEXT);
    }

    // GridBagConstraints helpers
    private GridBagConstraints gbc(int x, int y) {
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = x; g.gridy = y;
        g.anchor = (x == 0) ? GridBagConstraints.WEST : GridBagConstraints.EAST;
        g.insets = new Insets(6, (x == 0) ? 0 : 10, 6, 0);
        if (x == 1) { g.fill = GridBagConstraints.HORIZONTAL; g.weightx = 1; }
        return g;
    }

    private GridBagConstraints gbc(int x, int y, int width) {
        GridBagConstraints g = gbc(x, y);
        g.gridwidth = width;
        g.anchor = GridBagConstraints.WEST;
        return g;
    }

    private GridBagConstraints gbcFull(int x, int y, int width) {
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = x; g.gridy = y; g.gridwidth = width;
        g.fill = GridBagConstraints.HORIZONTAL; g.weightx = 1;
        g.insets = new Insets(14, 0, 0, 0);
        return g;
    }
}

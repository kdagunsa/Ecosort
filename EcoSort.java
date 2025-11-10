import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class EcoSort extends JFrame implements ActionListener {

    // GUI Components
    private JTextField inputField;
    private JTextArea outputArea;
    private JLabel bioLabel, recLabel, nonBioLabel;
    private int bioCount = 0, recCount = 0, nonBioCount = 0;

    // Buttons
    private JButton classifyBtn, statsBtn, creditBtn, clearBtn, exitBtn;

    public EcoSort() {
        setTitle("EcoSort - Smart Waste Classifier");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(Color.white);

        // --- HEADER PANEL ---
        JLabel title = new JLabel("EcoSort", SwingConstants.CENTER);
        title.setFont(new Font("Poppins", Font.BOLD, 32));
        title.setForeground(new Color(0x0078FF));
        title.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));
        add(title, BorderLayout.NORTH);

        // --- CENTER PANEL ---
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(Color.white);

        // Input section
        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.setBackground(Color.white);
        JLabel inputLabel = new JLabel("Enter Waste Item:");
        inputField = new JTextField(20);
        classifyBtn = new JButton("Classify");
        classifyBtn.setBackground(new Color(0x0078FF));
        classifyBtn.setForeground(Color.white);
        classifyBtn.setFocusPainted(false);
        classifyBtn.setBorderPainted(false);
        classifyBtn.addActionListener(this);

        inputPanel.add(inputLabel);
        inputPanel.add(inputField);
        inputPanel.add(classifyBtn);

        // Output display
        outputArea = new JTextArea(10, 40);
        outputArea.setFont(new Font("Poppins", Font.PLAIN, 14));
        outputArea.setEditable(false);
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(0x0078FF), 1));

        centerPanel.add(inputPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        // --- SIDE PANEL (STATS + MENU) ---
        JPanel sidePanel = new JPanel();
        sidePanel.setLayout(new GridLayout(5, 1, 10, 10));
        sidePanel.setBackground(Color.white);
        sidePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        statsBtn = createMenuButton("View Statistics");
        creditBtn = createMenuButton("Credits");
        clearBtn = createMenuButton("Clear");
        exitBtn = createMenuButton("Exit");

        sidePanel.add(statsBtn);
        sidePanel.add(creditBtn);
        sidePanel.add(clearBtn);
        sidePanel.add(exitBtn);

        add(sidePanel, BorderLayout.EAST);

        // --- FOOTER STATS ---
        JPanel footer = new JPanel(new GridLayout(1, 3));
        footer.setBackground(new Color(0xF1F9FF));
        bioLabel = new JLabel("Biodegradable: 0", SwingConstants.CENTER);
        recLabel = new JLabel("Recyclable: 0", SwingConstants.CENTER);
        nonBioLabel = new JLabel("Non-Biodegradable: 0", SwingConstants.CENTER);
        footer.add(bioLabel);
        footer.add(recLabel);
        footer.add(nonBioLabel);
        add(footer, BorderLayout.SOUTH);

        // Button actions
        statsBtn.addActionListener(this);
        creditBtn.addActionListener(this);
        clearBtn.addActionListener(this);
        exitBtn.addActionListener(this);
    }

    // Helper to style buttons
    private JButton createMenuButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(new Color(0x0078FF));
        btn.setForeground(Color.white);
        btn.setFont(new Font("Poppins", Font.PLAIN, 13));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.addActionListener(this);
        return btn;
    }

    // --- ACTION EVENTS ---
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == classifyBtn) {
            classifyWaste();
        } else if (e.getSource() == statsBtn) {
            showStats();
        } else if (e.getSource() == creditBtn) {
            showCredits();
        } else if (e.getSource() == clearBtn) {
            outputArea.setText("");
        } else if (e.getSource() == exitBtn) {
            System.exit(0);
        }
    }

    // --- FUNCTION: Classify Waste ---
    private void classifyWaste() {
        String item = inputField.getText().trim().toLowerCase();
        if (item.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a waste item.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String result = getWasteType(item);
        outputArea.append("Item: " + item + "\nClassification: " + result + "\n");
        outputArea.append("Tip: " + getRandomTip() + "\n\n");

        switch (result) {
            case "Biodegradable" -> bioLabel.setText("Biodegradable: " + (++bioCount));
            case "Recyclable" -> recLabel.setText("Recyclable: " + (++recCount));
            case "Non-Biodegradable" -> nonBioLabel.setText("Non-Biodegradable: " + (++nonBioCount));
        }

        inputField.setText("");
    }

    // --- FUNCTION: Determine Waste Type ---
    private String getWasteType(String item) {
        List<String> biodegradable = Arrays.asList("food", "banana peel", "paper", "leaves");
        List<String> recyclable = Arrays.asList("plastic bottle", "can", "glass", "cardboard");
        List<String> nonBio = Arrays.asList("styrofoam", "diaper", "battery", "rubber");

        if (biodegradable.contains(item)) return "Biodegradable";
        if (recyclable.contains(item)) return "Recyclable";
        if (nonBio.contains(item)) return "Non-Biodegradable";
        return "Unknown (not in database)";
    }

    // --- FUNCTION: Show Stats ---
    private void showStats() {
        JOptionPane.showMessageDialog(this,
            "Biodegradable: " + bioCount +
            "\nRecyclable: " + recCount +
            "\nNon-Biodegradable: " + nonBioCount,
            "Classification Summary", JOptionPane.INFORMATION_MESSAGE);
    }

    // --- FUNCTION: Show Credits ---
    private void showCredits() {
        JOptionPane.showMessageDialog(this,
            """
            EcoSort Project Team:
            
            [Member 1] – [Role] – [Non-ADDU Email] – [Active Mobile Number]
            [Member 2] – [Role] – [Non-ADDU Email] – [Active Mobile Number]
            [Member 3] – [Role] – [Non-ADDU Email] – [Active Mobile Number]
            """,
            "Credits", JOptionPane.PLAIN_MESSAGE);
    }

    // --- FUNCTION: Random Tips ---
    private String getRandomTip() {
        String[] tips = {
            "Reduce waste by reusing containers.",
            "Segregate waste properly before disposal.",
            "Compost biodegradable materials at home.",
            "Use cloth bags instead of plastic.",
            "Recycle paper, glass, and metal products."
        };
        return tips[new Random().nextInt(tips.length)];
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            EcoSort frame = new EcoSort();
            frame.setVisible(true);
        });
    }
}

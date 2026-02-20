import javax.swing.*;
import java.awt.*;

public class TankGame extends JFrame {

    private final JTextField armorField, weaponField, camoField;
    private final JSpinner hpSpinner, speedSpinner;
    private final JTextArea outputArea;
    private final JButton cloneButton;

    private Tank originalTank;

    public TankGame() {
        setTitle("Tank Factory - Builder & Prototype");
        setSize(650, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));


        JPanel topPanel = new JPanel(new BorderLayout(5, 5));

        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("1. Design Your Tank (Builder)"));

        inputPanel.add(new JLabel("Armor Type:"));
        armorField = new JTextField("Titanium Plating");
        inputPanel.add(armorField);

        inputPanel.add(new JLabel("Primary Weapon:"));
        weaponField = new JTextField("120mm Cannon");
        inputPanel.add(weaponField);

        inputPanel.add(new JLabel("Health Points (HP):"));
        hpSpinner = new JSpinner(new SpinnerNumberModel(5000, 100, 10000, 100));
        inputPanel.add(hpSpinner);

        inputPanel.add(new JLabel("Movement Speed:"));
        speedSpinner = new JSpinner(new SpinnerNumberModel(25.5, 5.0, 100.0, 0.5));
        inputPanel.add(speedSpinner);

        inputPanel.add(new JLabel("Camouflage Color:"));
        camoField = new JTextField("Desert Sand");
        inputPanel.add(camoField);


        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));

        JButton buildButton = new JButton("Build Original Tank");
        buildButton.setPreferredSize(new Dimension(200, 35));
        buildButton.setBackground(new Color(34, 139, 34));
        buildButton.setForeground(Color.WHITE);
        buildButton.setFont(new Font("Arial", Font.BOLD, 13));

        cloneButton = new JButton("Clone Tank 3 Times (Prototype)");
        cloneButton.setPreferredSize(new Dimension(250, 35));
        cloneButton.setBackground(new Color(30, 100, 180));
        cloneButton.setForeground(Color.WHITE);
        cloneButton.setFont(new Font("Arial", Font.BOLD, 13));
        cloneButton.setEnabled(false);

        buttonPanel.add(buildButton);
        buttonPanel.add(cloneButton);

        topPanel.add(inputPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);


        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        outputArea.setBackground(new Color(20, 20, 20));
        outputArea.setForeground(new Color(0, 255, 100));
        outputArea.setMargin(new Insets(8, 8, 8, 8));

        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Console Output"));

        add(scrollPane, BorderLayout.CENTER);

        // --- ACTION LISTENERS ---
        buildButton.addActionListener(e -> {
            originalTank = new TankBuilder()
                    .setArmorType(armorField.getText())
                    .setPrimaryWeapon(weaponField.getText())
                    .setHealthPoints((Integer) hpSpinner.getValue())
                    .setMovementSpeed((Double) speedSpinner.getValue())
                    .setCamouflageColor(camoField.getText())
                    .build();

            outputArea.setText("--- Original Tank Built Successfully ---\n");
            outputArea.append(originalTank.getStats() + "\n\n");
            cloneButton.setEnabled(true);
        });

        cloneButton.addActionListener(e -> {
            if (originalTank != null) {
                outputArea.append("--- Cloning Protocol Initiated ---\n");
                for (int i = 1; i <= 3; i++) {
                    Tank clonedTank = originalTank.clone();
                    outputArea.append("Squadron Tank " + i + ": " + clonedTank.getStats() + "\n");
                }
                outputArea.append("\n");
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TankGame().setVisible(true));
    }
}

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LeakyFaucetGame extends JFrame {
    private int waterWasted = 0;
    private boolean leaking = true;
    private JLabel statusLabel;
    private JButton knobButton;
    private Timer timer;

    public LeakyFaucetGame() {
        setTitle("Leaky Faucet Game");
        setSize(400, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        statusLabel = new JLabel("Water Wasted: 0 drops", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(statusLabel, BorderLayout.CENTER);

        knobButton = new JButton("Turn Knob!");
        knobButton.setFont(new Font("Arial", Font.BOLD, 20));
        knobButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                leaking = false;
                statusLabel.setText("✅ Leak Stopped! Total Wasted: " + waterWasted + " drops");
                timer.stop();
                knobButton.setEnabled(false);
            }
        });
        add(knobButton, BorderLayout.SOUTH);

        timer = new Timer(1000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (leaking) {
                    waterWasted++;
                    statusLabel.setText("Water Wasted: " + waterWasted + " drops");
                    if (waterWasted >= 10) {
                        statusLabel.setText("❌ Too much water wasted! Game Over.");
                        knobButton.setEnabled(false);
                        timer.stop();
                    }
                }
            }
        });
        timer.start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LeakyFaucetGame().setVisible(true);
        });
    }
}

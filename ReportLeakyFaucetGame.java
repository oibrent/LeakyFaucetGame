import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ReportLeakyFaucetGame extends JFrame {
    private int waterWasted = 0;
    private int secondsPassed = 0;
    private final int MAX_SECONDS = 15;
    private boolean leaking = true;
    private boolean reported = false;

    private JLabel statusLabel;
    private JLabel faucetLabel;
    private JButton reportButton;
    private JButton knobButton;
    private Timer timer;
    private ImageIcon faucetOn;
    private ImageIcon faucetOff;

    public ReportLeakyFaucetGame() {
        setTitle("Report Leaky Faucet Mini-Game");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Load images with spaces and parentheses in path
        faucetOn = new ImageIcon("faucet_on.png.png");
        faucetOff = new ImageIcon("faucet_off.png");


        // Faucet image label
        faucetLabel = new JLabel(faucetOn);
        faucetLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(faucetLabel, BorderLayout.CENTER);

        // Status label
        statusLabel = new JLabel("💧 Water Wasted: 0 drops", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 20));
        add(statusLabel, BorderLayout.NORTH);

        // Button panel at bottom
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());

        // Report button
        reportButton = new JButton("📝 Report Leaky Faucet");
        reportButton.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
        reportButton.setEnabled(false);
        reportButton.addActionListener(e -> {
            reported = true;
            reportButton.setEnabled(false);
            knobButton.setEnabled(true);
            JOptionPane.showMessageDialog(
                null,
                "✅ Faucet reported! Now you can safely turn it off.",
                "Report Successful",
                JOptionPane.INFORMATION_MESSAGE
            );
        });
        buttonPanel.add(reportButton);

        // Faucet knob button
        knobButton = new JButton("🚰 Turn Faucet Off");
        knobButton.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
        knobButton.setEnabled(false);
        knobButton.addActionListener(e -> turnFaucetOff());
        buttonPanel.add(knobButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // Clicking faucet image also turns it off (if reported)
        faucetLabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (leaking && reported) {
                    turnFaucetOff();
                }
            }
        });

        // Timer for dripping water
        timer = new Timer(1000, e -> {
            if (leaking) {
                waterWasted++;
                secondsPassed++;
                statusLabel.setText("💧 Water Wasted: " + waterWasted + " drops");

                if (waterWasted >= 3 && !reported) {
                    reportButton.setEnabled(true);
                }

                if (secondsPassed >= MAX_SECONDS) {
                    leaking = false;
                    reportButton.setEnabled(false);
                    knobButton.setEnabled(false);
                    statusLabel.setText("⏱ Time's up! Total wasted: " + waterWasted + " drops");
                    timer.stop();
                    JOptionPane.showMessageDialog(
                        null,
                        "❌ Time's up! Try to report and turn off the faucet faster next time.",
                        "Game Over",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                }
            }
        });
        timer.start();
    }

    private void turnFaucetOff() {
        leaking = false;
        timer.stop();
        faucetLabel.setIcon(faucetOff);
        statusLabel.setText("🎉 Faucet turned off! Total wasted: " + waterWasted + " drops");

        // Bonus messages
        JOptionPane.showMessageDialog(
            null,
            "🐞 Friendly bugs may appear on walls.\n☠️ Dangerous bugs may lurk too!",
            "Bugs Alert",
            JOptionPane.INFORMATION_MESSAGE
        );

        JOptionPane.showMessageDialog(
            null,
            "🚫 Don’t pour fats, oils, and grease down the drain!",
            "Grease Warning",
            JOptionPane.INFORMATION_MESSAGE
        );

        knobButton.setEnabled(false);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ReportLeakyFaucetGame().setVisible(true));
    }
}

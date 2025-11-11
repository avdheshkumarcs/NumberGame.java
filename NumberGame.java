import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class NumberGame extends JFrame implements ActionListener {
    private int randomNumber;
    private JTextField guessField;
    private JLabel messageLabel;
    private JButton checkButton;

    public NumberGame() {
        // Frame setup
        setTitle("Number Guess Game");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(230, 255, 240));

        JLabel title = new JLabel(" Guess the Number (1 - 100)");
        title.setBounds(80, 20, 300, 30);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        add(title);

        JLabel prompt = new JLabel("Enter your guess:");
        prompt.setBounds(50, 70, 150, 30);
        add(prompt);

        guessField = new JTextField();
        guessField.setBounds(180, 70, 120, 30);
        add(guessField);

        checkButton = new JButton("Check");
        checkButton.setBounds(150, 120, 100, 30);
        checkButton.addActionListener(this);
        add(checkButton);

        messageLabel = new JLabel("");
        messageLabel.setBounds(50, 170, 300, 30);
        messageLabel.setFont(new Font("Arial", Font.BOLD, 14));
        messageLabel.setForeground(Color.BLUE);
        add(messageLabel);

        // Generate a random number between 1 and 100
        randomNumber = (int)(Math.random() * 100 + 1);

        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            int userGuess = Integer.parseInt(guessField.getText());

            if (userGuess == randomNumber) {
                messageLabel.setText("Correct! The number was " + randomNumber);
                messageLabel.setForeground(new Color(0, 128, 0));
                checkButton.setEnabled(false);
            } else if (userGuess < randomNumber) {
                messageLabel.setText("Too low! Try again.");
                messageLabel.setForeground(Color.RED);
            } else {
                messageLabel.setText("Too high! Try again.");
                messageLabel.setForeground(Color.RED);
            }
        } catch (NumberFormatException ex) {
            messageLabel.setText(" Please enter a valid number!");
            messageLabel.setForeground(Color.RED);
        }
        guessField.setText("");
    }

    public static void main(String[] args) {
        new NumberGame();
    }
}

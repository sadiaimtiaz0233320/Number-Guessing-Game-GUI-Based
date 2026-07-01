/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject3;

/**
 *
 * @author Sadia
 */
  import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class NumberGameGUI {

    // Game variables
    private int secretNumber;
    private int attempts;
    private Random random;

    // GUI Components
    private JFrame frame;
    private JTextField guessField;
    private JTextArea messageArea;
    private JButton guessButton;
    private JButton hintButton;
    private JButton playAgainButton;
    private JLabel attemptsLabel;

    public NumberGameGUI() {
        random = new Random();
        initGame(); 
        createAndShowGUI(); 
    }

    // Dynamic game initialization
    private void initGame() {
        secretNumber = random.nextInt(100) + 1;
        attempts = 0;
    }

    private void createAndShowGUI() {
        // Main window setup
        frame = new JFrame("Number Guessing Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(450, 420);
        frame.setLayout(new BorderLayout(10, 10));
        frame.getContentPane().setBackground(new Color(240, 244, 248));

        // Top Header
        JLabel titleLabel = new JLabel("NUMBER GUESSING GAME", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setForeground(new Color(33, 150, 243));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(15, 10, 10, 10));
        frame.add(titleLabel, BorderLayout.NORTH);

        // Center Panel for Messages and Input
        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));
        centerPanel.setBackground(new Color(240, 244, 248));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));

        // Output Display Area (Modified Line Here)
        messageArea = new JTextArea("Choose a number between 1 to 100\n");
        messageArea.setEditable(false);
        messageArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        messageArea.setBackground(Color.WHITE);
        messageArea.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        JScrollPane scrollPane = new JScrollPane(messageArea);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        // Input Box Panel
        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.setBackground(new Color(240, 244, 248));
        JLabel inputLabel = new JLabel("Enter your guess: ");
        inputLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        inputPanel.add(inputLabel);
        
        guessField = new JTextField(6);
        guessField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputPanel.add(guessField);
        centerPanel.add(inputPanel, BorderLayout.SOUTH);

        frame.add(centerPanel, BorderLayout.CENTER);

        // Bottom Action Panel
        JPanel bottomPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        bottomPanel.setBackground(new Color(240, 244, 248));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(5, 20, 15, 20));

        JPanel buttonRow = new JPanel(new FlowLayout());
        buttonRow.setBackground(new Color(240, 244, 248));
        
        guessButton = new JButton("Guess");
        hintButton = new JButton("Get Hint");
        playAgainButton = new JButton("Play Again");
        playAgainButton.setEnabled(false); // Initially disabled until user wins

        buttonRow.add(guessButton);
        buttonRow.add(hintButton);
        buttonRow.add(playAgainButton);
        bottomPanel.add(buttonRow);

        // Performance tracker label
        attemptsLabel = new JLabel("Attempts: 0", SwingConstants.CENTER);
        attemptsLabel.setFont(new Font("Arial", Font.BOLD, 13));
        bottomPanel.add(attemptsLabel);

        frame.add(bottomPanel, BorderLayout.SOUTH);

        // --- Action Listeners ---

        // Guess Button Logic
        guessButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                processGuess();
            }
        });

        // Hint Button Logic
        hintButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                giveHint();
            }
        });

        // Play Again Button Logic (Modified Reset Line Here Too)
        playAgainButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                initGame();
                messageArea.setText("New game started!\nChoose a number between 1 to 100\n");
                attemptsLabel.setText("Attempts: 0");
                guessField.setText("");
                guessButton.setEnabled(true);
                hintButton.setEnabled(true);
                playAgainButton.setEnabled(false);
            }
        });

        // Center window on viewport and present
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void processGuess() {
        String inputText = guessField.getText().trim();
        if (inputText.isEmpty()) {
            return;
        }

        try {
            int guess = Integer.parseInt(inputText);

            if (guess < 1 || guess > 100) {
                messageArea.append("-> Out of range! Enter a number between 1 and 100.\n");
                return;
            }

            attempts++;
            attemptsLabel.setText("Attempts: " + attempts);

            if (guess < secretNumber) {
                messageArea.append("-> Guessed " + guess + ": Too Low! Try Again.\n");
            } else if (guess > secretNumber) {
                messageArea.append("-> Guessed " + guess + ": Too High! Try Again.\n");
            } else {
                messageArea.append("\n====================================\n");
                messageArea.append("       CONGRATULATIONS! \n");
                messageArea.append("====================================\n");
                messageArea.append("You guessed the correct number: " + secretNumber + "\n");
                
                // Toggle action controls upon completion
                guessButton.setEnabled(false);
                hintButton.setEnabled(false);
                playAgainButton.setEnabled(true);
            }
            guessField.setText(""); 
        } catch (NumberFormatException ex) {
            messageArea.append("-> Invalid input! Please enter a valid number.\n");
            guessField.setText("");
        }
    }

    private void giveHint() {
        messageArea.append("\n-----------  HINT -----------\n");
        if (secretNumber % 2 == 0) {
            messageArea.append("-> The secret number is EVEN.\n");
        } else {
            messageArea.append("-> The secret number is ODD.\n");
        }

        if (secretNumber <= 50) {
            messageArea.append("-> The number is between 1 and 50.\n");
        } else {
            messageArea.append("-> The number is between 51 and 100.\n");
        }
        messageArea.append("--------------------------------\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new NumberGameGUI();
            }
        });
    }
}
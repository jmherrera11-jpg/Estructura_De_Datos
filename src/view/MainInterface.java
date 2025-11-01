package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;
import controller.NotationConverter;

public class MainInterface extends JFrame {
	
	private JTextArea textAreaResult;
    private JTextField textFieldExpression;
    private Map<Character, Double> variables;

    // Constructor
    public MainInterface() {
        variables = new HashMap<>();
        initializeComponents();
        assignDefaultVariableValues();
    }
    
    // Initialize interface components
    private void initializeComponents() {
        setTitle("Notation Converter");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        getContentPane().setLayout(new BorderLayout(10, 10));

        // Main panel with padding
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(new Color(245, 245, 245));

        // Title
        JLabel labelTitle = new JLabel("MATHEMATICAL NOTATION CONVERTER", JLabel.CENTER);
        labelTitle.setFont(new Font("Arial", Font.BOLD, 18));
        labelTitle.setForeground(new Color(0, 51, 102));
        mainPanel.add(labelTitle, BorderLayout.NORTH);

        // Central panel
        JPanel centralPanel = new JPanel(new BorderLayout(10, 10));

        // Input panel
        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Input Expression"));
        
        JLabel labelExpression = new JLabel("Enter infix or postfix expression:");
        textFieldExpression = new JTextField();
        textFieldExpression.setFont(new Font("Consolas", Font.PLAIN, 14));
        
        inputPanel.add(labelExpression, BorderLayout.NORTH);
        inputPanel.add(textFieldExpression, BorderLayout.CENTER);

        // Buttons panel
        JPanel buttonsPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        buttonsPanel.setBorder(BorderFactory.createTitledBorder("Conversion Operations"));

        JButton btnPostfix = createButton("Convert to Postfix", new Color(70, 130, 180));
        JButton btnEvaluatePostfix = createButton("Evaluate Postfix", new Color(60, 179, 113));
        JButton btnPrefix = createButton("Convert to Prefix", new Color(255, 140, 0));
        JButton btnClear = createButton("Clear", new Color(128, 128, 128));

        buttonsPanel.add(btnPostfix);
        buttonsPanel.add(btnEvaluatePostfix);
        buttonsPanel.add(btnPrefix);
        buttonsPanel.add(btnClear);

        // Results panel
        JPanel resultPanel = new JPanel(new BorderLayout(5, 5));
        resultPanel.setBorder(BorderFactory.createTitledBorder("Results and Evaluation Steps"));
        
        textAreaResult = new JTextArea(15, 50);
        textAreaResult.setEditable(false);
        textAreaResult.setFont(new Font("Consolas", Font.PLAIN, 12));
        textAreaResult.setBackground(new Color(253, 245, 230));
        textAreaResult.setLineWrap(true);
        textAreaResult.setWrapStyleWord(true);
        
        JScrollPane scrollResult = new JScrollPane(textAreaResult);
        scrollResult.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        
        resultPanel.add(scrollResult, BorderLayout.CENTER);

        // Variables panel
        JPanel variablesPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        variablesPanel.setBorder(BorderFactory.createTitledBorder("Variable Values (A=1, B=2, C=3, etc.)"));
        variablesPanel.add(new JLabel("Use default values or enter expression with numbers"));

        // Assemble components
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(inputPanel, BorderLayout.NORTH);
        topPanel.add(variablesPanel, BorderLayout.CENTER);
        
        centralPanel.add(topPanel, BorderLayout.NORTH);
        centralPanel.add(buttonsPanel, BorderLayout.CENTER);
        centralPanel.add(resultPanel, BorderLayout.SOUTH);

        mainPanel.add(centralPanel, BorderLayout.CENTER);
        getContentPane().add(mainPanel);

        // Action Listeners
        btnPostfix.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                convertToPostfix();
            }
        });

        btnEvaluatePostfix.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                evaluatePostfix();
            }
        });

        btnPrefix.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                convertToPrefix();
            }
        });

        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearInterface();
            }
        });
    }

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createRaisedBevelBorder());
        button.setPreferredSize(new Dimension(180, 40));
        return button;
    }

    private void assignDefaultVariableValues() {
        // Assign default values to variables
        variables.put('A', 1.0);
        variables.put('B', 2.0);
        variables.put('C', 3.0);
        variables.put('D', 4.0);
        variables.put('E', 5.0);
        variables.put('F', 6.0);
        variables.put('X', 10.0);
        variables.put('Y', 20.0);
        variables.put('Z', 30.0);
    }

    private void convertToPostfix() {
        String infixExpression = textFieldExpression.getText().trim();
        if (infixExpression.isEmpty()) {
            showError("Please enter an infix expression");
            return;
        }
        
        try {
            String postfixExpression = NotationConverter.convertInfixToPostfix(infixExpression);
            textAreaResult.append("=== CONVERSION TO POSTFIX ===\n");
            textAreaResult.append("Infix Expression: " + infixExpression + "\n");
            textAreaResult.append("Postfix Expression: " + postfixExpression + "\n");
            textAreaResult.append("----------------------------------------\n\n");
        } catch (Exception ex) {
            showError("Error in conversion: " + ex.getMessage());
        }
    }

    private void evaluatePostfix() {
        String expression = textFieldExpression.getText().trim();
        if (expression.isEmpty()) {
            showError("Please enter an expression to evaluate");
            return;
        }
        
        try {
            textAreaResult.append("=== POSTFIX EVALUATION ===\n");
            
            // Determine if it's infix or postfix
            String postfixExpression;
            if (expression.contains("(") || expression.contains(")")) {
                // It's infix, convert first
                postfixExpression = NotationConverter.convertInfixToPostfix(expression);
                textAreaResult.append("Infix Expression: " + expression + "\n");
                textAreaResult.append("Postfix Expression: " + postfixExpression + "\n");
            } else {
                // Assume it's postfix
                postfixExpression = expression;
                textAreaResult.append("Postfix Expression: " + postfixExpression + "\n");
            }
            
            // Get evaluation steps
            String steps = NotationConverter.getEvaluationSteps(postfixExpression, variables);
            textAreaResult.append(steps);
            textAreaResult.append("----------------------------------------\n\n");
            
        } catch (Exception ex) {
            showError("Error in evaluation: " + ex.getMessage());
        }
    }

    private void convertToPrefix() {
        String infixExpression = textFieldExpression.getText().trim();
        if (infixExpression.isEmpty()) {
            showError("Please enter an infix expression");
            return;
        }
        
        try {
            String prefixExpression = NotationConverter.convertInfixToPrefix(infixExpression);
            textAreaResult.append("=== CONVERSION TO PREFIX ===\n");
            textAreaResult.append("Infix Expression: " + infixExpression + "\n");
            textAreaResult.append("Prefix Expression: " + prefixExpression + "\n");
            textAreaResult.append("----------------------------------------\n\n");
        } catch (Exception ex) {
            showError("Error in prefix conversion: " + ex.getMessage());
        }
    }

    private void clearInterface() {
        textFieldExpression.setText("");
        textAreaResult.setText("");
        textAreaResult.append("=== INTERFACE CLEARED ===\n");
        textAreaResult.append("Ready for new operations...\n");
        textAreaResult.append("Default values: A=1, B=2, C=3, D=4, E=5, X=10, Y=20, Z=30\n");
        textAreaResult.append("----------------------------------------\n\n");
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}

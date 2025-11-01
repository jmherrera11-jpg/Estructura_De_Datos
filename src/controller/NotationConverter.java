package controller;
import java.util.Map;
import model.StackList;

public class NotationConverter {
	// Check if it's an operand
    private static boolean isOperand(char c) {
        return Character.isLetterOrDigit(c);
    }
    
    // Check if it's an operator
    private static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }
    
    // Precedence - Hierarchical order of notation
    private static int precedence(char operator) {
        switch (operator) {
            case '^':
                return 3;
            case '*':
            case '/':
                return 2;
            case '+':
            case '-':
                return 1;
            default:
                return 0;
        }
    }
    
    // Infix to Postfix Conversion
    public static String convertInfixToPostfix(String infixExpression) throws Exception {
        StackList stack = new StackList();
        StringBuilder postfix = new StringBuilder();
        
        infixExpression = infixExpression.replaceAll("\\s+", "");
        
        for (int i = 0; i < infixExpression.length(); i++) {
            char character = infixExpression.charAt(i);
            
            if (isOperand(character)) {
                postfix.append(character);
            } else if (character == '(') {
                stack.pushStack(character);
            } else if (character == ')') {
                while (!stack.isEmpty() && (char)stack.peekStack() != '(') {
                    postfix.append(stack.popStack());
                }
                if (!stack.isEmpty() && (char)stack.peekStack() == '(') {
                    stack.popStack();
                }
            } else if (isOperator(character)) {
                while (!stack.isEmpty() && precedence((char)stack.peekStack()) >= precedence(character)) {
                    postfix.append(stack.popStack());
                }
                stack.pushStack(character);
            }
        }
        
        while (!stack.isEmpty()) {
            postfix.append(stack.popStack());
        }
        
        return postfix.toString();
    }
    
    // Infix to Prefix Conversion
    public static String convertInfixToPrefix(String infixExpression) throws Exception {
        // Invert the expression
        String invertedExpression = invertExpression(infixExpression);
        
        // Convert to postfix the inverted expression
        String invertedPostfix = convertInfixToPostfix(invertedExpression);
        
        // Invert the result to get prefix
        return invertExpression(invertedPostfix);
    }
    
    private static String invertExpression(String expression) {
        StringBuilder inverted = new StringBuilder();
        for (int i = expression.length() - 1; i >= 0; i--) {
            char c = expression.charAt(i);
            if (c == '(') {
                inverted.append(')');
            } else if (c == ')') {
                inverted.append('(');
            } else {
                inverted.append(c);
            }
        }
        return inverted.toString();
    }
    
    // Postfix Expression Evaluation
    public static double evaluatePostfix(String postfixExpression, Map<Character, Double> variables) throws Exception {
        StackList stack = new StackList();
        postfixExpression = postfixExpression.replaceAll("\\s+", "");
        
        for (int i = 0; i < postfixExpression.length(); i++) {
            char character = postfixExpression.charAt(i);
            
            if (isOperand(character)) {
                if (Character.isDigit(character)) {
                    stack.pushStack(Double.parseDouble(String.valueOf(character)));
                } else {
                    // It's a variable
                    if (variables != null && variables.containsKey(character)) {
                        stack.pushStack(variables.get(character));
                    } else {
                        throw new Exception("Value not assigned for variable: " + character);
                    }
                }
            } else if (isOperator(character)) {
                double operand2 = (Double) stack.popStack();
                double operand1 = (Double) stack.popStack();
                double result = performOperation(operand1, operand2, character);
                stack.pushStack(result);
            }
        }
        
        return (Double) stack.popStack();
    }
    
    // Overload for evaluation without variables (only numbers)
    public static double evaluatePostfix(String postfixExpression) throws Exception {
        return evaluatePostfix(postfixExpression, null);
    }
    
    private static double performOperation(double op1, double op2, char operator) {
        switch (operator) {
            case '+': return op1 + op2;
            case '-': return op1 - op2;
            case '*': return op1 * op2;
            case '/': 
                if (op2 == 0) throw new ArithmeticException("Division by zero");
                return op1 / op2;
            case '^': return Math.pow(op1, op2);
            default: return 0;
        }
    }
    
    // Method to get evaluation steps
    public static String getEvaluationSteps(String postfixExpression, Map<Character, Double> variables) throws Exception {
        StringBuilder steps = new StringBuilder();
        StackList stack = new StackList();
        postfixExpression = postfixExpression.replaceAll("\\s+", "");
        
        steps.append("Evaluation steps:\n");
        
        for (int i = 0; i < postfixExpression.length(); i++) {
            char character = postfixExpression.charAt(i);
            
            if (isOperand(character)) {
                double value;
                if (Character.isDigit(character)) {
                    value = Double.parseDouble(String.valueOf(character));
                } else {
                    value = variables.get(character);
                }
                stack.pushStack(value);
                steps.append("  Push: ").append(value).append("\n");
            } else if (isOperator(character)) {
                double operand2 = (Double) stack.popStack();
                double operand1 = (Double) stack.popStack();
                double result = performOperation(operand1, operand2, character);
                
                steps.append("  Operation: ").append(operand1)
                     .append(" ").append(character).append(" ")
                     .append(operand2).append(" = ").append(result).append("\n");
                
                stack.pushStack(result);
                steps.append("  Push result: ").append(result).append("\n");
            }
        }
        
        double finalResult = (Double) stack.popStack();
        steps.append("Final result: ").append(finalResult).append("\n");
        
        return steps.toString();
    }
}

package designPattern;

/*
 * 15. Interpreter Pattern
 *
 * Define a grammar as classes and use them to evaluate sentences in that grammar.
 * Grammar: number ( ("+" | "-") number )*   e.g. "10 + 5 - 3"
 *  1. Create Expression interface.
 *  2. Create AddExpression and SubExpression.
 *  3. Parse input string.
 *  4. Interpret expression.
 */
public class InterpreterPattern {

    // Every part of the grammar evaluates to a number
    interface Expression {
        int interpret();
    }

    // Terminal expression: a plain number
    static class NumberExpression implements Expression {
        private final int numberValue;

        NumberExpression(int numberValue) {
            this.numberValue = numberValue;
        }

        @Override
        public int interpret() {
            return numberValue;
        }
    }

    // Non-terminal expression: left + right
    static class AddExpression implements Expression {
        private final Expression leftExpression;
        private final Expression rightExpression;

        AddExpression(Expression leftExpression, Expression rightExpression) {
            this.leftExpression = leftExpression;
            this.rightExpression = rightExpression;
        }

        @Override
        public int interpret() {
            return leftExpression.interpret() + rightExpression.interpret();
        }
    }

    // Non-terminal expression: left - right
    static class SubExpression implements Expression {
        private final Expression leftExpression;
        private final Expression rightExpression;

        SubExpression(Expression leftExpression, Expression rightExpression) {
            this.leftExpression = leftExpression;
            this.rightExpression = rightExpression;
        }

        @Override
        public int interpret() {
            return leftExpression.interpret() - rightExpression.interpret();
        }
    }

    // Turns "10 + 5 - 3" into a tree of Expression objects
    static Expression parse(String inputExpression) {
        // Tokens must be separated by spaces: number operator number ...
        String[] tokens = inputExpression.trim().split("\\s+");
        if (tokens.length % 2 == 0) {
            throw new IllegalArgumentException("Incomplete expression");
        }

        // Start with the first number, then fold in each operator left to right
        Expression parsedExpression = toNumber(tokens[0]);
        for (int tokenIndex = 1; tokenIndex < tokens.length; tokenIndex += 2) {
            String operator = tokens[tokenIndex];
            Expression nextNumber = toNumber(tokens[tokenIndex + 1]);
            if ("+".equals(operator)) {
                parsedExpression = new AddExpression(parsedExpression, nextNumber);
            } else if ("-".equals(operator)) {
                parsedExpression = new SubExpression(parsedExpression, nextNumber);
            } else {
                throw new IllegalArgumentException("Unknown operator: " + operator);
            }
        }
        return parsedExpression;
    }

    // Converts one token into a NumberExpression
    private static Expression toNumber(String token) {
        try {
            return new NumberExpression(Integer.parseInt(token));
        } catch (NumberFormatException notANumber) {
            throw new IllegalArgumentException("Not a number: " + token);
        }
    }

    public static void main(String[] args) {
        String[] inputExpressions = {"10 + 5", "20 - 7 + 3", "100 - 30 - 20 + 5", "8 * 2", "5 +"};

        // Parse each string into a tree, then evaluate it
        for (String inputExpression : inputExpressions) {
            try {
                System.out.println(inputExpression + " = " + parse(inputExpression).interpret());
            } catch (IllegalArgumentException invalidExpression) {
                System.out.println(inputExpression + " -> Error: " + invalidExpression.getMessage());
            }
        }
    }
}
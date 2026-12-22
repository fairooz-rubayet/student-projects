import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

/**
 * Infix arithmetic evaluator (shunting-yard → RPN).
 * Operators: + - * / % ^ (power, right-associative), parentheses,
 * unary minus, decimal numbers. Division/modulo by zero → ArithmeticException.
 */
public class ExpressionEval {

    private static final Map<String, Integer> PREC = Map.of(
            "+", 1, "-", 1, "*", 2, "/", 2, "%", 2, "u-", 3, "^", 4);
    private static final Map<String, Boolean> RIGHT_ASSOC = Map.of("u-", true, "^", true);

    public static double eval(String expr) {
        if (expr == null || expr.isBlank()) throw new IllegalArgumentException("empty expression");
        Deque<Double> values = new ArrayDeque<>();
        Deque<String> ops = new ArrayDeque<>();
        boolean expectOperand = true;
        int i = 0;
        String s = expr.trim();
        while (i < s.length()) {
            char c = s.charAt(i);
            if (Character.isWhitespace(c)) { i++; continue; }
            if (Character.isDigit(c) || c == '.') {
                int j = i;
                while (j < s.length() && (Character.isDigit(s.charAt(j)) || s.charAt(j) == '.')) j++;
                values.push(Double.parseDouble(s.substring(i, j)));
                expectOperand = false;
                i = j;
                continue;
            }
            if (c == '(') { ops.push("("); expectOperand = true; i++; continue; }
            if (c == ')') {
                boolean matched = false;
                while (!ops.isEmpty()) {
                    if (ops.peek().equals("(")) { ops.pop(); matched = true; break; }
                    apply(ops.pop(), values);
                }
                if (!matched) throw new IllegalArgumentException("unbalanced parentheses");
                expectOperand = false;
                i++;
                continue;
            }
            String op = (c == '-' && expectOperand) ? "u-" : String.valueOf(c);
            if (!PREC.containsKey(op)) throw new IllegalArgumentException("unexpected character: " + c);
            while (!ops.isEmpty() && !ops.peek().equals("(")) {
                String top = ops.peek();
                int pTop = PREC.get(top), pCur = PREC.get(op);
                if (pTop > pCur || (pTop == pCur && !RIGHT_ASSOC.getOrDefault(op, false))) {
                    apply(ops.pop(), values);
                } else break;
            }
            ops.push(op);
            expectOperand = true;
            i++;
        }
        if (expectOperand && !values.isEmpty()) throw new IllegalArgumentException("trailing operator");
        while (!ops.isEmpty()) {
            String op = ops.pop();
            if (op.equals("(")) throw new IllegalArgumentException("unbalanced parentheses");
            apply(op, values);
        }
        if (values.size() != 1) throw new IllegalArgumentException("malformed expression");
        return values.pop();
    }

    private static void apply(String op, Deque<Double> st) {
        if (op.equals("u-")) {
            if (st.isEmpty()) throw new IllegalArgumentException("missing operand for unary minus");
            st.push(-st.pop());
            return;
        }
        if (st.size() < 2) throw new IllegalArgumentException("missing operand for " + op);
        double b = st.pop(), a = st.pop();
        st.push(switch (op) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> { if (b == 0) throw new ArithmeticException("division by zero"); yield a / b; }
            case "%" -> { if (b == 0) throw new ArithmeticException("modulo by zero"); yield a % b; }
            case "^" -> Math.pow(a, b);
            default -> throw new IllegalArgumentException("unknown operator: " + op);
        });
    }

    public static void main(String[] args) {
        String[] samples = {"2+3*4", "(2+3)*4", "2^3^2", "-3+5", "10/4", "2*-3+1"};
        for (String s : samples) System.out.println(s + " = " + eval(s));
    }
}

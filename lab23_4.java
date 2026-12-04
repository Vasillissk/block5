package block5;

interface TripleExpression {
    int evaluate(int x, int y, int z);
}

class Const1 implements TripleExpression {
    private int value;
    public Const1(int value) {
        this.value = value; }
    public int evaluate(int x, int y, int z) {
        return value; }
}

class Variable1 implements TripleExpression {
    private String name;
    public Variable1(String name) {
        this.name = name; }
    public int evaluate(int x, int y, int z) {
        if (name.equals("x")) return x;
        if (name.equals("y")) return y;
        if (name.equals("z")) return z;
        return 0;
    }
}

class Add1 implements TripleExpression {
    TripleExpression l, r;
    public Add1(TripleExpression l, TripleExpression r) {
        this.l = l;
        this.r = r; }
    public int evaluate(int x, int y, int z) {
        return l.evaluate(x,y,z) + r.evaluate(x,y,z); }
}
class Subtract1 implements TripleExpression {
    TripleExpression l, r;
    public Subtract1(TripleExpression l, TripleExpression r) {
        this.l = l;
        this.r = r; }
    public int evaluate(int x, int y, int z) {
        return l.evaluate(x,y,z) - r.evaluate(x,y,z); }
}
class Multiply1 implements TripleExpression {
    TripleExpression l, r;
    public Multiply1(TripleExpression l, TripleExpression r) {
        this.l = l;
        this.r = r; }
    public int evaluate(int x, int y, int z) {
        return l.evaluate(x,y,z) * r.evaluate(x,y,z); }
}
class Divide implements TripleExpression {
    TripleExpression l, r;
    public Divide(TripleExpression l, TripleExpression r) {
        this.l = l;
        this.r = r; }
    public int evaluate(int x, int y, int z) {
        int right = r.evaluate(x,y,z);
        if (right == 0) throw new ArithmeticException("Деление на 0 невозможно");
        return l.evaluate(x,y,z) / right;
    }
}

class ExpressionParser {
    private String expression;
    private int pos;

    public TripleExpression parse(String str) {
        this.expression = str.replaceAll("\\s+", ""); // Убираем все пробелы
        this.pos = 0;
        return parseExpression();
    }

    // Сложение и вычитание
    private TripleExpression parseExpression() {
        TripleExpression left = parseTerm();
        while (pos < expression.length() && (expression.charAt(pos) == '+' || expression.charAt(pos) == '-')) {
            char op = expression.charAt(pos++);
            TripleExpression right = parseTerm();
            left = (op == '+') ? new Add1(left, right) : new Subtract1(left, right);
        }
        return left;
    }

    // Умножение и деление
    private TripleExpression parseTerm() {
        TripleExpression left = parseFactor();
        while (pos < expression.length() && (expression.charAt(pos) == '*' || expression.charAt(pos) == '/')) {
            char op = expression.charAt(pos++);
            TripleExpression right = parseFactor();
            left = (op == '*') ? new Multiply1(left, right) : new Divide(left, right);
        }
        return left;
    }

    // Скобки и унарный минус
    private TripleExpression parseFactor() {
        if (expression.charAt(pos) == '(') {
            pos++; // пропускаем '('
            TripleExpression expr = parseExpression();
            pos++; // пропускаем ')'
            return expr;
        }

        // Унарный минус
        if (expression.charAt(pos) == '-') {
            pos++;
            return new Multiply1(new Const1(-1), parseFactor());
        }

        // Переменные x, y, z
        if (Character.isLetter(expression.charAt(pos))) {
            char var = expression.charAt(pos++);
            return new Variable1(String.valueOf(var));
        }

        // Число (состоит из цифр)
        int start = pos;
        while (pos < expression.length() && Character.isDigit(expression.charAt(pos))) {
            pos++;
        }
        int value = Integer.parseInt(expression.substring(start, pos));
        return new Const1(value);
    }
}

public class lab23_4 {
    public static void main(String[] args) {
        ExpressionParser parser = new ExpressionParser();
        TripleExpression expr = parser.parse("x * (y - 2)*z + 1");

        System.out.println("x * (y - 2)*z + 1/ Результат для x=2, y=5, z=3:");
        System.out.println(expr.evaluate(2, 5, 3));
    }
}

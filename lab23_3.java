package block5;

import java.util.Scanner;

interface Expression {
    int evaluate(int x);
}
//Константа
class Const implements Expression {
    private int value;
    public Const(int value) { this.value = value; }

    @Override
    public int evaluate(int x) { return value; }
}
// Переменная x
class Variable implements Expression {
    private String name;
    public Variable(String name) {
        this.name = name; }

    @Override
    public int evaluate(int x) {
        return x; }
}

// операции (Сложение, Вычитание, Умножение)
class Add implements Expression {
    private Expression left, right;
    public Add(Expression left, Expression right) {
        this.left = left;
        this.right = right; }

    @Override
    public int evaluate(int x) {
        return left.evaluate(x) + right.evaluate(x); }
}

class Subtract implements Expression {
    private Expression left, right;
    public Subtract(Expression left, Expression right) {
        this.left = left;
        this.right = right; }

    @Override
    public int evaluate(int x) {
        return left.evaluate(x) - right.evaluate(x); }
}

class Multiply implements Expression {
    private Expression left, right;
    public Multiply(Expression left, Expression right) {
        this.left = left;
        this.right = right; }

    @Override
    public int evaluate(int x) {
        return left.evaluate(x) * right.evaluate(x); }
}


public class lab23_3 {
    public static void main(String[] args) {
        System.out.println("Введите значение х");
        Scanner scanner = new Scanner(System.in);
        int x = scanner.nextInt();
        Expression xSquared = new Multiply(new Variable("x"), new Variable("x"));
        Expression twoX = new Multiply(new Const(2), new Variable("x"));
        Expression part1 = new Subtract(xSquared, twoX);
        Expression fullExpression = new Add(part1, new Const(1));
        int result = fullExpression.evaluate(x);
        System.out.println("Для x = " + x + ", значение выражения x^2 - 2x + 1 = " + result);
    }
}
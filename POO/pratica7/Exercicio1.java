package POO.pratica7;

abstract class Expression {
    public abstract int evaluate();
}

class Constant extends Expression {
    private int value;

    public Constant(int value) {
        this.value = value;
    }

    @Override
    public int evaluate() {
        return value;
    }

    @Override
    public String toString() {
        return String.format("%d", value);
    }
}

class Addition extends Expression {
    private final Expression left;
    private final Expression right;

    public Addition(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public int evaluate() {
        return left.evaluate() + right.evaluate();
    }

    @Override
    public String toString() {
        return String.format("(%s + %s)", left, right);
    }
}

class Subtraction extends Expression {
    private final Expression left;
    private final Expression right;

    public Subtraction(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public int evaluate() {
        return left.evaluate() - right.evaluate();
    }

    @Override
    public String toString() {
        return String.format("(%s - %s)", left, right);
    }
}

class Multiplication extends Expression {
    private final Expression left;
    private final Expression right;

    public Multiplication(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public int evaluate() {
        return left.evaluate() * right.evaluate();
    }

    @Override
    public String toString() {
        return String.format("(%s * %s)", left, right);
    }
}

class Division extends Expression {
    private final Expression left;
    private final Expression right;

    public Division(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public int evaluate() {
        return left.evaluate() / right.evaluate();
    }

    @Override
    public String toString() {
        return String.format("(%s / %s)", left, right);
    }
}

class Negative extends Expression {
    private final Expression expression;

    public Negative(Expression expression) {
        this.expression = expression;
    }

    @Override
    public int evaluate() {
        return -expression.evaluate();
    }

    @Override
    public String toString() {
        return String.format("(-%s)", expression);
    }
}

public class Exercicio1 {
    public static void main(String[] args) {

        // Expressao: (8 + 3) - (-(7 * 4))

        Expression expression = new Subtraction(
            new Addition(
                new Constant(8),
                new Constant(3)
            ),
            new Negative(
                new Multiplication(
                    new Constant(7),
                    new Constant(4)
                )
            )
        );

        System.out.println("Expressao: " + expression);
        System.out.println("Resultado: " + expression.evaluate());
    }
}

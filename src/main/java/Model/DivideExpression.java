package Model;

public class DivideExpression implements Expression {
    private Expression left;
    private Expression right;

    public DivideExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public int interpret() {

        if(right.interpret() == 0) {
            throw new ArithmeticException("No se puede dividir entre 0");
        }

        return left.interpret() / right.interpret();
    }
}

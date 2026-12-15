package Exceptions;

public class DivisaoException {
    public int divisao(int n1, int n2) {
        try {
            return n1 / n2;
        } catch (ArithmeticException e) {
            e.printStackTrace();
        }
        return 0;
    }
}

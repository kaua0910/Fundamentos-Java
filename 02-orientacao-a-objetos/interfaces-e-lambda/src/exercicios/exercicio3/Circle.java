package exercicios.exercicio3;

public record Circle(double redius) implements Geometricform {
    @Override
    public double getArea() {
        return PI * (redius * redius);
    }

    private static final double PI = 3.14;
}

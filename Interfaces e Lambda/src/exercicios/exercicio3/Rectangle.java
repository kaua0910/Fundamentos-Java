package exercicios.exercicio3;

public record Rectangle(double heigh, double base) implements Geometricform {
    @Override
    public double getArea() {
        return heigh * base;
    }
}

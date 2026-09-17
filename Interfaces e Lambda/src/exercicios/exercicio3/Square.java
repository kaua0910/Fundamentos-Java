package exercicios.exercicio3;

public record Square(double slides) implements Geometricform {
    @Override
    public double getArea() {
        return slides * slides;
    }
}

package BiFunction;

public class Rectangulo {
    private double base;
    private double altura;

    public Rectangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    public double area() {
        return base * altura;
    }

    @Override
    public String toString() {
        return "Rectángulo [base=" + base + ", altura=" + altura + ", área=" + area() + "]";
    }
}


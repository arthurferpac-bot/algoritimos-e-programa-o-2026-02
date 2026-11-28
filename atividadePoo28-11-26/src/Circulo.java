public class Circulo {
    private double raio;
    private Ponto2d centro;


    public Circulo(double raio, Ponto2d centro) {
        this.raio = raio;
        this.centro = new Ponto2d(centro); // cópia defensiva
    }


    public Circulo(double raio) {
        this(raio, new Ponto2d());
    }


    public double getRaio() { return raio; }

    public void setRaio(double raio) {
        if (raio >= 0) {
            this.raio = raio;
        }
    }

    public Ponto2d getCentro() {
        return centro.clonar();
    }


    public void inflar() {
        raio += 1;
    }

    public void desinflar() {
        if (raio >= 1) {
            raio -= 1;
        } else {
            raio = 0;
        }
    }


    public void mover() {
        centro.mover();
    }

    public void mover(double x, double y) {
        centro.mover(x, y);
    }

    public void mover(Ponto2d novoCentro) {
        centro.mover(novoCentro);
    }


    public double area() {
        return Math.PI * raio * raio;
    }

    @Override
    public String toString() {
        return "Círculo[centro=" + centro + ", raio=" + raio + "]";
    }
}

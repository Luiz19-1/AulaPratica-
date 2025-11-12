public class Circulo extends FormaBidimensional{

    double raio;

    public Circulo(double raio) {
        super("Círculo");
        this.raio = raio;
    }
    @Override
    double calcularPerimetro(){

       return  2*Math.PI*raio;
    }

    @Override
    double calcularArea() {
        return Math.PI*Math.pow(raio, 2);

    }
}

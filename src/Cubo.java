public class Cubo extends FormaTridimensional{

    double aresta;
    public Cubo(double aresta) {
        super("Cubo");
        this.aresta = aresta;
    }


    @Override
    double calcularVolume(){
        return Math.pow(aresta, 3);
    }
    public double calcularArea() {
        return 6 * Math.pow(aresta, 2);
    }
}


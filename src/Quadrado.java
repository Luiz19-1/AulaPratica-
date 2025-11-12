public class Quadrado extends FormaBidimensional{

   double base;
    public Quadrado(double base) {
        super("Quadrado");
        this.base = base;
    }

    @Override
    double calcularArea(){
        return base*base;

    }

    @Override
    double calcularPerimetro(){
        return base*4;

    }


}

public class Retangulo extends FormaBidimensional{

    double base;
    double altura;

    public Retangulo(double base, double altura) {
        super("Retângulo");
        this.base = base;
        this.altura = altura;
    }
    @Override
    double calcularPerimetro(){
        return (base*2)+(altura*2);

    }

    @Override
    double calcularArea(){
        return base*altura;
    }

}

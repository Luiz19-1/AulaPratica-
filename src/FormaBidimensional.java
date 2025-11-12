abstract class FormaBidimensional extends FormaGeometrica{


    public FormaBidimensional(String nome) {
        super(nome);
    }
    abstract double calcularPerimetro();


    @Override
    double calcularArea(){
        return 0;
    }
}

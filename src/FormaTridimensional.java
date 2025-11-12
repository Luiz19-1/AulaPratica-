abstract class FormaTridimensional extends FormaGeometrica{



    public FormaTridimensional(String nome) {
            super(nome);
        }
    abstract double calcularVolume();


    @Override
    double calcularArea() {

        return 0;
    }
}

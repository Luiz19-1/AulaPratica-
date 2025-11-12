import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<FormaBidimensional> FormaBidimensional = new ArrayList<>();

        FormaBidimensional.add(new Quadrado(5.0));
        FormaBidimensional.add(new Circulo(5.0));
        FormaBidimensional.add(new Retangulo(5.0, 5.0));
        for (FormaBidimensional forma2d : FormaBidimensional) {
            System.out.printf(" Forma: %s", forma2d.getNome());
            System.out.printf(" Area: %.2f", forma2d.calcularArea());
            System.out.printf(" Perimetro: %.2f", forma2d.calcularPerimetro());

        }


        List<FormaTridimensional> FormaTridimensional = new ArrayList<>();
        FormaTridimensional.add(new Cubo(5.0));
        for (FormaTridimensional forma3d : FormaTridimensional) {
            System.out.printf(" Forma %s", forma3d.getNome());
            System.out.printf(" Area %.2f", forma3d.calcularArea());
            System.out.printf(" Volume %.2f", forma3d.calcularVolume());
        }
    }
}
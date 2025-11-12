abstract class FormaGeometrica {
    protected String nome;

    abstract double calcularArea();

    public FormaGeometrica(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }


}

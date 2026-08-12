class Bicicleta extends Veiculo {

    public int quantidadeMarchas;
    public String materialQuadro;

    // Construtor 1
    public Bicicleta(String marca, String modelo, int ano, int quantidadeMarchas, String materialQuadro) {
        super(marca, modelo, ano);
        this.quantidadeMarchas = quantidadeMarchas;
        this.materialQuadro = materialQuadro;
    }

    // Construtor 2 (Quadro de alumínio por padrão)
    public Bicicleta(String marca, String modelo, int ano, int quantidadeMarchas) {
        this(marca, modelo, ano, quantidadeMarchas, "Alumínio");
    }

    // Métodos
    public void pedalar() {
        System.out.println("Pedalando a bicicleta " + modelo + "!");
    }

    public void trocarMarcha(int novaMarcha) {
        System.out.println("Marcha alterada para " + novaMarcha + " na " + modelo + ".");
    }

    @Override
    public String toString() {
        return super.toString() + " | Marchas: " + quantidadeMarchas + " | Quadro: " + materialQuadro;
    }
}
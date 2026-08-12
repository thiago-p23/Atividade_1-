class Caminhao extends Veiculo {

    public double capacidadeCargaToneladas;
    public int quantidadeEixos;

    // Construtor 1
    public Caminhao(String marca, String modelo, int ano, double capacidadeCargaToneladas, int quantidadeEixos) {
        super(marca, modelo, ano);
        this.capacidadeCargaToneladas = capacidadeCargaToneladas;
        this.quantidadeEixos = quantidadeEixos;
    }

    // Construtor 2 (2 eixos por padrão)
    public Caminhao(String marca, String modelo, int ano, double capacidadeCargaToneladas) {
        this(marca, modelo, ano, capacidadeCargaToneladas, 2);
    }

    // Métodos
    public void carregar(double peso) {
        System.out.println(modelo + " carregado com " + peso + " toneladas.");
    }

    public void descarregar() {
        System.out.println("Descarregando mercadoria do " + modelo + ".");
    }

    @Override
    public String toString() {
        return super.toString() + " | Carga: " + capacidadeCargaToneladas + "t | Eixos: " + quantidadeEixos;
    }
}
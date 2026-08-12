class Carro extends Veiculo {

    public int quantidadePortas;
    public String tipoCombustivel;

    // Construtor 1
    public Carro(String marca, String modelo, int ano, int quantidadePortas, String tipoCombustivel) {
        super(marca, modelo, ano);
        this.quantidadePortas = quantidadePortas;
        this.tipoCombustivel = tipoCombustivel;
    }

    // Construtor 2
    public Carro(String marca, String modelo, int ano) {
        this(marca, modelo, ano, 4, "Flex");
    }

    // Métodos
    public void abrirPortaMalas() {
        System.out.println("Porta-malas do " + modelo + " aberto.");
    }

    public void ligarArCondicionado() {
        System.out.println("Ar-condicionado ligado no " + modelo + ".");
    }

    @Override
    public String toString() {
        return super.toString() + " | Portas: " + quantidadePortas + " | Combustível: " + tipoCombustivel;
    }
}

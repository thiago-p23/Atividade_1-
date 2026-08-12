class Veiculo {

    public String marca;
    public String modelo;
    public int ano;

    // Construtor 1
    public Veiculo(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    // Construtor 2
    public Veiculo(String marca, String modelo) {
        this(marca, modelo, 2026);
    }

    // Métodos
    public void ligar() {
        System.out.println(this.modelo + " está pronto para rodar!");
    }

    public void buzinar() {
        System.out.println(this.modelo + " buzina: Beep! Beep!");
    }

    @Override
    public String toString() {
        return "Marca: " + marca + " | Modelo: " + modelo + " | Ano: " + ano;
    }
}

class Moto extends Veiculo {

    public int cilindradas;
    public boolean possuiAbs;

    // Construtor 1
    public Moto(String marca, String modelo, int ano, int cilindradas, boolean possuiAbs) {
        super(marca, modelo, ano);
        this.cilindradas = cilindradas;
        this.possuiAbs = possuiAbs;
    }

    // Construtor 2 (Sem ABS por padrão)
    public Moto(String marca, String modelo, int ano, int cilindradas) {
        this(marca, modelo, ano, cilindradas, false);
    }

    // Métodos
    public void empinar() {
        System.out.println(modelo + " empinando a roda dianteira!");
    }

    public void darPartidaEletrica() {
        System.out.println("Partida elétrica acionada na " + modelo + ".");
    }

    @Override
    public String toString() {
        return super.toString() + " | Cilindradas: " + cilindradas + "cc | ABS: " + (possuiAbs ? "Sim" : "Não");
    }
}

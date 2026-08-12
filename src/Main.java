void main() {

    // Instanciando objetos
    Carro carro = new Carro("Toyota", "Corolla", 2024, 4, "Híbrido");
    Moto moto = new Moto("Honda", "CB 500F", 2023, 500);
    Caminhao caminhao = new Caminhao("Volvo", "FH 540", 2025, 30.5, 6);
    Bicicleta bicicleta = new Bicicleta("Caloi", "Elite", 2024, 12);

    // Impressão direta dos objetos
    System.out.println("=== OBJETOS INSTANCIADOS ===");
    System.out.println(carro);
    System.out.println(moto);
    System.out.println(caminhao);
    System.out.println(bicicleta);

    // Atributos públicos
    System.out.println("\n=== ACESSO DIRETO AOS ATRIBUTOS PÚBLICOS ===");
    System.out.println("Modelo do carro: " + carro.modelo);
    System.out.println("Cilindradas da moto: " + moto.cilindradas + "cc");

    // Métodos
    System.out.println("\n=== EXECUÇÃO DOS MÉTODOS ===");
    carro.ligarArCondicionado();
    moto.empinar();
    caminhao.carregar(20.0);
    bicicleta.pedalar();
}
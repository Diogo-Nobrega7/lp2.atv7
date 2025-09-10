public class Criador {
    public static void main(String[] args) {
        Motor motor1 = new Motor("V8", 450);
        Rodas rodas1 = new Rodas(18, "Aço");
        Direcao direcao1 = new Direcao("Hidráulica");
        Carro carro1 = new Carro(motor1, rodas1, direcao1);

        carro1.mostrarConfiguracao();
        System.out.println("-------------------------");

        Motor motor2 = new Motor("Turbo", 250);
        Rodas rodas2 = new Rodas(17, "Aço");
        Direcao direcao2 = new Direcao("Manual");
        Carro carro2 = new Carro(motor2, rodas2, direcao2);

        carro2.mostrarConfiguracao();
        System.out.println("-------------------------");

        Motor motor3 = new Motor("Elétrico", 300);
        Rodas rodas3 = new Rodas(20, "Carbono");
        Direcao direcao3 = new Direcao("Hidráulica");
        Carro carro3 = new Carro(motor3, rodas3, direcao3);

        carro3.mostrarConfiguracao();
    }
}
public class Carro {
    private Motor motor;
    private Rodas rodas;
    private Direcao direcao;

    public Carro(Motor motor, Rodas rodas, Direcao direcao) {
        this.motor = motor;
        this.rodas = rodas;
        this.direcao = direcao;
    }

    public void mostrarConfiguracao() {
        System.out.println("Configuração do Carro:");
        System.out.println("Modelo do Motor: " + this.motor.getModelo());
        System.out.println("Tamanho das Rodas: " + this.rodas.getTamanho() + " polegadas");
        System.out.println("Tipo de Direção: " + this.direcao.getTipo());
    }
}
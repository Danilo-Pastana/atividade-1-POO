public class ProjetoCarro {
    String marca;
    String modelo;
    int ano;

    public ProjetoCarro(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    public void mostrarInfo() {
        System.out.println("Carro: " + marca + " " + modelo + " - Ano: " + ano);
    }

    public void ligar() {
        System.out.println("O carro " + modelo + " está ligado!");
    }
}

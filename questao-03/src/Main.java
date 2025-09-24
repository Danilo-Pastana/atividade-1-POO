public class Main {
    public static void main(String[] args) {
        // Criando dois objetos da classe Carro
        ProjetoCarro carro1 = new ProjetoCarro("Toyota", "Corolla", 2020);
        ProjetoCarro carro2 = new ProjetoCarro("Honda", "Civic", 2019);

        carro1.mostrarInfo();
        carro2.mostrarInfo();

        System.out.println("--------------------------------");

        carro2.marca = "Ford";
        carro2.modelo = "Focus";
        carro2.ano = 2022;

        carro2.mostrarInfo();

        System.out.println("--------------------------------");

        carro1.ligar();
        carro2.ligar();
    }
}

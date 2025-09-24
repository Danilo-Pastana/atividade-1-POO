public class Main {
    public static void main(String[] args) {

        ContaBancaria conta1 = new ContaBancaria("001", "Danilo", 800.0);
        ContaBancaria conta2 = new ContaBancaria("002", "Gustavo", 700.0);

        conta1.consultarSaldo();
        conta1.depositar(300);
        conta1.sacar(400);
        conta1.consultarSaldo();

        System.out.println("--------------------------------");

        conta2.consultarSaldo();
        conta2.depositar(500);
        conta2.sacar(10000);
        conta2.consultarSaldo();
    }
}

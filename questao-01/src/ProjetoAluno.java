public class ProjetoAluno {
    public static void main(String[] args) {

        Aluno aluno1 = new Aluno("Danilo Pastana", 101, 6.0, 8.0);
        Aluno aluno2 = new Aluno("Gustavo Costa", 102, 5.0, 6.0);

        System.out.println(" Dados Iniciais: ");
        aluno1.mostrarDados();
        aluno2.mostrarDados();

        aluno2.setNotaAv2(8.5);

        System.out.println(" atualizando dados: ");
        aluno2.mostrarDados();

        System.out.println(" verificando se foi aprovado: ");
        aluno1.verificarAprovacao();
        aluno2.verificarAprovacao();
    }
}


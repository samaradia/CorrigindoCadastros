public class Main {
    public static void main(String[] args) {
        Colaborador colaborador = new Colaborador();

        colaborador.nome = "Jane santos";
        colaborador.cargo = "Pessoa Desenvolvedora Java";
        colaborador.nivelDeAcesso = 1;

        colaborador.atualizarDados("Especialista Java", 3);


    }
}
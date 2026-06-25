public class Colaborador {
    String nome;
    String cargo;
    int nivelDeAcesso;

    void atualizarDados(String novoCargo, int novoNivel){
        System.out.printf("--- Antes da atualização ---");
        System.out.printf("\nNome: %s", nome);
        System.out.printf("\nCargo: %s", cargo);
        System.out.printf("\nNível de acesso: %d", nivelDeAcesso);

        cargo = novoCargo;
        nivelDeAcesso = novoNivel;

        System.out.printf("\n--- Após atualização ---");
        System.out.printf("\nNome: %s", nome);
        System.out.printf("\nCargo: %s ", novoCargo);
        System.out.printf("\nNível de acesso: %d", novoNivel);

    }
}

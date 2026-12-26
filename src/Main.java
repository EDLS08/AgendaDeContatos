
public class Main {

    public static void main(String[] args) {

        GerenciadorDeContatos gerenciador = new GerenciadorDeContatos();

        // 1. Adicionar contatos
        System.out.println("=== ADICIONANDO CONTATOS ===");

        gerenciador.adicionarContato(new Contato("Ana Silva", "(11) 91234-5678"));
        gerenciador.adicionarContato(new Contato("Bruno Souza", "(21) 99876-5432"));
        gerenciador.adicionarContato(new Contato("Carla Mendes", "(31) 98765-4321"));

        gerenciador.listarContatos();

        // 2. Editar contato
        System.out.println("\n=== EDITANDO CONTATO ===");

        gerenciador.editarContato("Ana Silva", "(11) 99999-9999");
        gerenciador.listarContatos();

        // 3. Remover contato
        System.out.println("\n=== REMOVENDO CONTATO ===");

        Contato contato = gerenciador.buscarContato("Bruno Souza");

        if (contato != null) {
            gerenciador.removerContato(contato);
        }

        gerenciador.listarContatos();

        // 4. Salvar contatos
        System.out.println("\n=== SALVANDO CONTATOS ===");

        gerenciador.salvarContatos();

        // 5. Criar novo gerenciador e carregar arquivo
        System.out.println("\n=== CARREGANDO CONTATOS ===");

        GerenciadorDeContatos novoGerenciador = new GerenciadorDeContatos();

        novoGerenciador.carregarContatos();
        novoGerenciador.listarContatos();

    }
}

import java.io.*;
import java.util.ArrayList;

public class GerenciadorDeContatos {
    private ArrayList<Contato> contatos = new ArrayList<>();

    public void adicionarContato(Contato contato) {
        contatos.add(contato);
    }

    public void listarContatos() {
        if (vazio()) {
            System.out.println("Nenhum contato salvo");
        } else {
            for (Contato contato : contatos) {
                System.out.println(contato);
            }
        }
    }

    public void removerContato(Contato contato) {
        contatos.remove(contato);
    }

    public boolean vazio() {
        return contatos.isEmpty();
    }

    public Contato buscarContato(String nome) {
        for (Contato contato : contatos) {
            if (contato.getNome().equalsIgnoreCase(nome)) {
                return contato;
            }
        }
        System.out.println("Nao encontramos");
        return null;
    }

    public boolean editarContato (String nome, String novoTelefone) {
        Contato contato = buscarContato(nome);
        if(contato == null) {
            System.out.println("Não encontramos essa conta");
            return false;

        } else {
            contato.setTelefone(novoTelefone);
            return true;
        }

    }

    public void salvarContatos () {
        try (ObjectOutputStream saida = new ObjectOutputStream(new FileOutputStream("contato.ser"))){

            for (Contato contato : contatos) {
                saida.writeObject(contato);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("Contatos Salvos com sucesso");
    }

    public void carregarContatos() {
        File arquivo = new File("contato.ser");

        contatos.clear();

        if (!arquivo.exists()) {
            System.out.println("Nenhum arquivo encontrado. Agenda iniciada vazia.");
            return;
        }

        try (ObjectInputStream entrada =
                     new ObjectInputStream(new FileInputStream(arquivo))) {

            while (true) {
                try {
                    Contato contato = (Contato) entrada.readObject();
                    contatos.add(contato);

                } catch (EOFException e) {
                    break;

                } catch (IOException | ClassNotFoundException e) {
                    e.printStackTrace();
                    break;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

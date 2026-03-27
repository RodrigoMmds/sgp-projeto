import java.util.ArrayList;

public class Equipe {
    String nome;
    ArrayList<Usuario> membros = new ArrayList<>();

    public Equipe(String nome) {
        this.nome = nome;
    }

    public void adicionarMembro(Usuario usuario) {
        membros.add(usuario);
    }

    public void exibirEquipe() {
        System.out.println("Equipe: " + nome);
        for (Usuario u : membros) {
            u.exibirUsuario();
        }
    }
}
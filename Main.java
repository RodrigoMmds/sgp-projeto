public class Main {
    public static void main(String[] args) {

        Usuario u1 = new Usuario("Rodrigo", "123", "email@email.com", "Analista", "rodrigo", "123", "Administrador");

        Projeto p1 = new Projeto("SGP", "Sistema de Gestão", "Em andamento");

        Equipe equipe = new Equipe("Equipe Dev");
        equipe.adicionarMembro(u1);

        u1.exibirUsuario();
        p1.exibirProjeto();
        equipe.exibirEquipe();
    }
}
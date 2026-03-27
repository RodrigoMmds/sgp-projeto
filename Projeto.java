public class Projeto {
    String nome;
    String descricao;
    String status;

    public Projeto(String nome, String descricao, String status) {
        this.nome = nome;
        this.descricao = descricao;
        this.status = status;
    }

    public void exibirProjeto() {
        System.out.println("Projeto: " + nome + " | Status: " + status);
    }
}
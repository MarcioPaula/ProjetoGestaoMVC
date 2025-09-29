package gestao;

import java.util.ArrayList;
import java.util.List;

public class Team {
    private String nome;
    private String descricao;
    private List<User> membros = new ArrayList<>();

    public Team(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public List<User> getMembros() { return membros; }

    public void adicionarMembro(User u) {
        membros.add(u);
    }

    @Override
    public String toString() {
        return nome + " - Membros: " + membros.size();
    }
}

package gestao;

import java.util.List;

public class TeamController {
    private TeamRepository repo;

    public TeamController(TeamRepository repo) {
        this.repo = repo;
    }

    public void cadastrarEquipe(String nome, String descricao) {
        Team t = new Team(nome, descricao);
        repo.add(t);
    }

    public List<Team> listarEquipes() {
        return repo.getAll();
    }
}

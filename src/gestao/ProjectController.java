package gestao;

import java.util.List;

public class ProjectController {
    private ProjectRepository repo;

    public ProjectController(ProjectRepository repo) {
        this.repo = repo;
    }

    public void cadastrarProjeto(String nome, String descricao, String dataInicio,
                                 String dataFim, String status, User gerente) {
        Project p = new Project(nome, descricao, dataInicio, dataFim, status, gerente);
        repo.add(p);
    }

    public List<Project> listarProjetos() {
        return repo.getAll();
    }
}

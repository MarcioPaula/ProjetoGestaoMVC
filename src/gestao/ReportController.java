package gestao;

import java.util.List;

public class ReportController {
    private ProjectRepository repo;

    public ReportController(ProjectRepository repo) {
        this.repo = repo;
    }

    public void gerarRelatorio() {
        List<Project> projetos = repo.getAll();
        System.out.println("===== Relatório de Projetos =====");
        for (Project p : projetos) {
            System.out.println(p);
            System.out.println("Entregáveis: " + p.getEntregaveis());
        }
        System.out.println("=================================");
    }
}

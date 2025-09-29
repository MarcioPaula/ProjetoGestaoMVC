package gestao;

import java.util.ArrayList;
import java.util.List;

public class ProjectRepository {
    private List<Project> projetos = new ArrayList<>();

    public void add(Project p) {
        projetos.add(p);
    }

    public List<Project> getAll() {
        return projetos;
    }
}

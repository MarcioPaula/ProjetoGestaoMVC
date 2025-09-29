package gestao;

import java.util.ArrayList;
import java.util.List;

public class TeamRepository {
    private List<Team> equipes = new ArrayList<>();

    public void add(Team t) {
        equipes.add(t);
    }

    public List<Team> getAll() {
        return equipes;
    }
}

package gestao;

public class Main {
    public static void main(String[] args) {
        UserRepository ur = new UserRepository();
        ProjectRepository pr = new ProjectRepository();
        TeamRepository tr = new TeamRepository();

        UserController uc = new UserController(ur);
        ProjectController pc = new ProjectController(pr);
        TeamController tc = new TeamController(tr);
        ReportController rc = new ReportController(pr);

        ConsoleView view = new ConsoleView(uc, pc, tc, rc);
        view.start();
    }
}

package gestao;

import java.util.Scanner;

public class ConsoleView {
    private UserController uc;
    private ProjectController pc;
    private TeamController tc;
    private ReportController rc;
    private Scanner sc = new Scanner(System.in);

    public ConsoleView(UserController uc, ProjectController pc,
                       TeamController tc, ReportController rc) {
        this.uc = uc;
        this.pc = pc;
        this.tc = tc;
        this.rc = rc;
    }

    public void start() {
        while (true) {
            System.out.println("\n==== Sistema de Gestão de Projetos ====");
            System.out.println("1 - Cadastrar Usuário");
            System.out.println("2 - Listar Usuários");
            System.out.println("3 - Cadastrar Projeto");
            System.out.println("4 - Listar Projetos");
            System.out.println("5 - Cadastrar Equipe");
            System.out.println("6 - Listar Equipes");
            System.out.println("7 - Relatório de Projetos");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            int op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1 -> cadastrarUsuario();
                case 2 -> listarUsuarios();
                case 3 -> cadastrarProjeto();
                case 4 -> listarProjetos();
                case 5 -> cadastrarEquipe();
                case 6 -> listarEquipes();
                case 7 -> rc.gerarRelatorio();
                case 0 -> { return; }
                default -> System.out.println("Opção inválida!");
            }
        }
    }

    private void cadastrarUsuario() {
        System.out.print("Nome: "); String nome = sc.nextLine();
        System.out.print("CPF: "); String cpf = sc.nextLine();
        System.out.print("Email: "); String email = sc.nextLine();
        System.out.print("Cargo: "); String cargo = sc.nextLine();
        System.out.print("Login: "); String login = sc.nextLine();
        System.out.print("Senha: "); String senha = sc.nextLine();
        System.out.print("Perfil (admin/gerente/colaborador): "); String perfil = sc.nextLine();

        uc.cadastrarUsuario(nome, cpf, email, cargo, login, senha, perfil);
        System.out.println("Usuário cadastrado!");
    }

    private void listarUsuarios() {
        System.out.println("=== Usuários ===");
        for (User u : uc.listarUsuarios()) {
            System.out.println(u);
        }
    }

    private void cadastrarProjeto() {
        System.out.print("Nome: "); String nome = sc.nextLine();
        System.out.print("Descrição: "); String desc = sc.nextLine();
        System.out.print("Data Início: "); String di = sc.nextLine();
        System.out.print("Data Fim Prevista: "); String df = sc.nextLine();
        System.out.print("Status (planejado/em andamento/concluído/cancelado): "); String status = sc.nextLine();

        User gerente = null;
        if (!uc.listarUsuarios().isEmpty()) {
            gerente = uc.listarUsuarios().get(0); // só exemplo: pega primeiro usuário
        }

        pc.cadastrarProjeto(nome, desc, di, df, status, gerente);
        System.out.println("Projeto cadastrado!");
    }

    private void listarProjetos() {
        System.out.println("=== Projetos ===");
        for (Project p : pc.listarProjetos()) {
            System.out.println(p);
        }
    }

    private void cadastrarEquipe() {
        System.out.print("Nome: "); String nome = sc.nextLine();
        System.out.print("Descrição: "); String desc = sc.nextLine();

        tc.cadastrarEquipe(nome, desc);
        System.out.println("Equipe cadastrada!");
    }

    private void listarEquipes() {
        System.out.println("=== Equipes ===");
        for (Team t : tc.listarEquipes()) {
            System.out.println(t);
        }
    }
}

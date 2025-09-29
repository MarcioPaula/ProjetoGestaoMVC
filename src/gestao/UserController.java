package gestao;

import java.util.List;

public class UserController {
    private UserRepository repo;

    public UserController(UserRepository repo) {
        this.repo = repo;
    }

    public void cadastrarUsuario(String nome, String cpf, String email, String cargo,
                                 String login, String senha, String perfil) {
        User u = new User(nome, cpf, email, cargo, login, senha, perfil);
        repo.add(u);
    }

    public List<User> listarUsuarios() {
        return repo.getAll();
    }
}

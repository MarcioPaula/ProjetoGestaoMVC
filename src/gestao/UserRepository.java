package gestao;

import java.util.ArrayList;
import java.util.List;

public class UserRepository {
    private List<User> usuarios = new ArrayList<>();

    public void add(User u) {
        usuarios.add(u);
    }

    public List<User> getAll() {
        return usuarios;
    }
}

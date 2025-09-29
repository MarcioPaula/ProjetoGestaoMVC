package gestao;

import java.util.ArrayList;
import java.util.List;

public class Project {
    private String nome;
    private String descricao;
    private String dataInicio;
    private String dataFimPrevista;
    private String status;
    private User gerente;
    private List<String> entregaveis = new ArrayList<>();

    public Project(String nome, String descricao, String dataInicio, String dataFimPrevista, String status, User gerente) {
        this.nome = nome;
        this.descricao = descricao;
        this.dataInicio = dataInicio;
        this.dataFimPrevista = dataFimPrevista;
        this.status = status;
        this.gerente = gerente;
    }

    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public String getDataInicio() { return dataInicio; }
    public String getDataFimPrevista() { return dataFimPrevista; }
    public String getStatus() { return status; }
    public User getGerente() { return gerente; }
    public List<String> getEntregaveis() { return entregaveis; }

    public void adicionarEntregavel(String entregavel) {
        entregaveis.add(entregavel);
    }

    @Override
    public String toString() {
        return nome + " (" + status + ") - Gerente: " + (gerente != null ? gerente.getNome() : "N/A");
    }
}

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;



public abstract class Membro{
    public static final int LIMITE_EMPRESTIMOS_ATIVOS = 3;

    private String nome;
    private String matricula;
    private boolean cadastroValido;
    private final List<Emprestimo> emprestimosAtivos = new ArrayList<>();

    public Membro(String nome, String matricula, boolean cadastradoValido){
        this.nome = nome;
        this.matricula = matricula;
        this.cadastroValido = cadastradoValido;
    }

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        if(nome == null || nome.isBlank()){
            throw new IllegalArgumentException("Nome do membro não pode ser vazio!!");
        }
        this.nome = nome.trim();
    }

    public String getMatricula(){
        return  matricula;
    }

    public boolean isCadastroValido(){
        return cadastroValido;
    }

    public void setCadastroValido(boolean cadastroValido){
        this.cadastroValido = cadastroValido;
    }

    public List<Emprestimo> getEmprestimosAtivos(){
        return Collections.unmodifiableList(emprestimosAtivos);
    }
    public int getQuantidadeEmprestimosAtivos(){
        return emprestimosAtivos.size();
    }
    public boolean podeRealizarEmprestimo(){
        if(cadastroValido && emprestimosAtivos.size() < LIMITE_EMPRESTIMOS_ATIVOS){
            return true;
        }
        else{
            return false;
        }
    }

    public void adicionarEmprestimo(Emprestimo emprestimo){
        if(emprestimo != null && !emprestimosAtivos.contains(emprestimo)){
            emprestimosAtivos.add(emprestimo);
        }

    }

    public void removerEmprestimo(Emprestimo emprestimo){
        emprestimosAtivos.remove(emprestimo);
    }

    public abstract double calcularValorMultaDiaria();

    public abstract int getPrazoEmprestimoDias();

    @Override
    public String toString() {
        return String.format("%s (%s) - matriicula: %s | Ativos: %d/%d",
            nome, getClass().getSimpleName(), matricula,emprestimosAtivos.size(), LIMITE_EMPRESTIMOS_ATIVOS);
    }






}
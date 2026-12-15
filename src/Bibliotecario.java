import java.time.LocalDate;

public class Bibliotecario {
    private String nome;
    private String matricula;

    public Bibliotecario(String nome, String matricula) {
        setNome(nome);
        setMatricula(matricula);
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome esta vazio!!");
        }
        this.nome = nome.trim();
    }


    public String getMatricula() {
        return matricula;
    }
    public void setMatricula(String matricula) {
        if (matricula == null || matricula.isBlank()) {
            throw new IllegalArgumentException("Matricula do bibliotecário não pode ser vazia");
        }
        this.matricula = matricula.trim();
    }

    public Emprestimo realizarEmprestimo(Membro membro, Exemplar exemplar) {
        if (membro == null || exemplar == null) {
            throw new IllegalArgumentException("O emprestimo tem que ter membro e um exemplar");
        }
        return new Emprestimo(membro, exemplar);
    }
    public Multa realizarDevolucao(Emprestimo emprestimo, LocalDate dataDevolucao) {
        if (emprestimo == null) {
            throw new IllegalArgumentException("Erro: deve ter um emprestimo para ter devolucão");
        }
        emprestimo.registrarDevolucao(dataDevolucao);
        return emprestimo.getMulta();
    }
    public Reserva registrarReserva(Membro membro, Livro livro) {
        if (membro == null || livro == null) {
            throw new IllegalArgumentException("membro e livro são obrigatorios para fazer reserva não podem ser nulos");
        }if (!membro.isCadastroValido()) {
            throw new IllegalStateException("Cadastro do membro invalido");
        }if (livro.possuiExemplarDisponivel()) {
            throw new IllegalStateException("Erro:Regra de negocio - So pode fazer reserva quando não tiver exemplar disponivel ");
        }
        return new Reserva(membro, livro);
    }

    @Override
    public String toString() {
        return String.format("Bibliotecario: %s - Matricula: %s", nome, matricula);
    }
}

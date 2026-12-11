package src;
public class Aluno extends Membro{

    private String curso;

    public Aluno(String nome, String matricula, boolean cadastroValido, String curso){
        super(nome,matricula,cadastroValido);
        this.curso = curso;
    }

    public String getCurso(){
        return curso;
    }
    public void setCurso(){
        this.curso = curso;
    }

    @Override
    public double calcularValorMultaDiaria(){
        return 1.50;
    }
    @Override
    public int getPrazoEmprestimoDias(){
        return 14;
    }
}
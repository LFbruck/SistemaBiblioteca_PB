package src;

public class Professor extends Membro{
    private String departamento;

    public Professor(String nome, String matricula, boolean cadastroValido, String departamento){
        super(nome, matricula,cadastroValido);
        this.departamento = departamento;
    }

    public String getDepartamento(){
        return departamento;
    }
    public void setDepartamento(String departamento){
        this.departamento = departamento;
    }

    @Override
    public double calcularValorMultaDiaria(){
        return 2.00;
    }

    @Override
    public int getPrazoEmprestimoDias(){
        return 14;
    }
}
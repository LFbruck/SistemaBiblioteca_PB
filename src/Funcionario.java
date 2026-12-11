
public class Funcionario extends Membro {

    private String setor;

    public Funcionario(String nome, String matricula, boolean cadastroValido, String setor){
        super(nome,matricula,cadastroValido);
        this.setor = setor;
    }
    
    public String getSetor(){
        return setor;
    }
    public void setSetor(String setor){
        this.setor = setor;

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

package src;

public class Multa {
    private final Emprestimo emprestimo;
    private int diasAtraso;
    private double valor;
    private boolean paga;

    public Multa(Emprestimo emprestimo, int diasAtraso){
        if(emprestimo == null){
            throw new IllegalArgumentException("A mult aprecisa esta junto de um emprestimo ativo");

        
        }
        if(diasAtraso <=0){
            throw new IllegalArgumentException("Dias de atraso deve ser mais que 0, se não não tme multa");

        }
        this.emprestimo = emprestimo;
        this.diasAtraso = diasAtraso;
        this.valor = diasAtraso * emprestimo.getMembro().calcularValorMultaDiaria();
        this.paga = false;

    }

    public Emprestimo getEmprestimo(){
        return emprestimo;
    }
    public int getDiasAtraso(){
        return diasAtraso;
    }

    public double getValor(){
        return valor;
    }
    public boolean isPaga(){
        return paga;
    }

    public void registrarPagamento(){
        this.paga = true;
    }
    @Override
        public String toString() {
            String status = paga ? "Paga" : "Pendente";
            return String.format("Multa (%s): %d dias de atraso | Valor: %.2f",status, diasAtraso, valor);
        }
}

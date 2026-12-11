package src;
import java.lang.management.MemoryMXBean;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo {
    private final Membro membro;
    private final Exemplar exemplar;
    private final LocalDate dataEmprestimo;
    private final LocalDate dataPrevistaDevolucao;
    private LocalDate dataDevolucao;
    private Multa multa;
    public Emprestimo(Membro membro, Exemplar exemplar) {
        if (membro == null) {
            throw new IllegalArgumentException("Emprestimo precisa de um membro");
        }if (exemplar == null) {
            throw new IllegalArgumentException("o empresitmo rpecisa de um exemplar");
        }
        if (!membro.podeRealizarEmprestimo()) {
           
            throw new IllegalStateException("membro não apto a realziar emprestimo.");
        }
        exemplar.marcarComoEmprestado();
        this.membro = membro;
        this.exemplar = exemplar;
        this.dataEmprestimo = LocalDate.now();
        this.dataPrevistaDevolucao = this.dataEmprestimo.plusDays(membro.getPrazoEmprestimoDias());
        membro.adicionarEmprestimo(this);
    }

    public Membro getMembro(){
        return membro;

    }
    public Exemplar getExemplar(){
        return exemplar;
    }
    public LocalDate getDataEmprestimo(){
        return dataEmprestimo;
    }

    public LocalDate getDataPrevistaDevolucao(){
        return dataPrevistaDevolucao;
    }

    public LocalDate getDataDevolucao(){
        return dataDevolucao;
    }
    public Multa getMulta(){
        return multa;
    }
    public boolean isAtivo(){
        return dataDevolucao == null;
    }
    public long calcularDiasAtraso(LocalDate dataReferencia) {
        if (dataReferencia == null) {
            throw new IllegalArgumentException("Data de referencia nao pdoe se nula!");
        }
        long dias = ChronoUnit.DAYS.between(dataPrevistaDevolucao, dataReferencia);
        return Math.max(0, dias);
    }

    public void registrarDevolucao(LocalDate dataDevolucao) {
        if (!isAtivo()) {
            throw new IllegalStateException("Emprestimo ja devolvido");
        }
        if (dataDevolucao == null) {
            throw new IllegalArgumentException("data de devolucão não pode ser nula");
        }
        if (dataDevolucao.isBefore(dataEmprestimo)) {
            throw new IllegalArgumentException("Erro: data de devolucao anterior a data de emprestimo.");
        }




        this.dataDevolucao = dataDevolucao;

        
        long diasAtraso = calcularDiasAtraso(dataDevolucao);
        if (diasAtraso > 0) {
            this.multa = new Multa(this, (int) diasAtraso);
        }

        exemplar.marcarComoDisponivel();
        membro.removerEmprestimo(this);
    }

}

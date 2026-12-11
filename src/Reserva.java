package src;
import java.time.LocalDate;

public class Reserva {
    
    private final Membro membro;
    private final Livro livro;
    private final LocalDate dataReserva;
    private boolean ativa;

    public Reserva(Membro membro, Livro livro){
        if(membro == null){
            throw new IllegalArgumentException("Membro nao pode ser nulo");
        }
        if(livro == null){
            throw new IllegalArgumentException("Reserva tem que esta vincula a alguma livro");

        }
        this.membro = membro;
        this.livro = livro;
        this.dataReserva = LocalDate.now();
        this.ativa = true;


  }
  public Membro getMembro(){
    return membro;

  }
  public Livro getLivro(){
    return livro;
  }

  public LocalDate getDataReserva(){
    return dataReserva;
  }

  public boolean isAtiva(){
    return ativa;
  }
  public void cancelar(){
    this.ativa = false;
  }

  public void atender(){
    this.ativa=false;
  }
    @Override
    public String toString() {
        String estado = ativa ? "Ativa" : "Encerrada";
        return String.format("Reserva (%s): %s reservou \"%s\" em %s",estado, membro.getNome(), livro.getTitulo(), dataReserva);
    }
}

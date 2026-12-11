package src;

public class Exemplar {
    private String codigoPatrimonio;
    private String estadoConservacao;
    private boolean disponivel;
    private final Livro livro;

    public Exemplar(String codigoPatirmonio, String estadoConservacao, boolean disponivel, Livro livro){
        if(livro == null){
            throw new IllegalArgumentException("O livro nao pode se rnull");
        }
        setCodigoPatrimonio(codigoPatirmonio);
        setEstadoConservacao(estadoConservacao);
        this.livro = livro;
        this.disponivel = true;
        livro.adicionarExemplar(this);
    }

    public String getCodigoPatrimonio(){
        return codigoPatrimonio;
    }
    public void setCodigoPatrimonio(String codigoPatrimonio){
        if(codigoPatrimonio == null || codigoPatrimonio.isBlank()){
            throw new IllegalArgumentException("O codigo do livro não pode ser null");

        }
        this.codigoPatrimonio = codigoPatrimonio.trim();
    }

    public String getEstadoConservacao(){
        return estadoConservacao;
    }
    public void setEstadoConservacao(String estadoConservacao){
        if(estadoConservacao == null || estadoConservacao.isBlank()){
            throw new IllegalArgumentException("O estado de conservação não pode ser vazio");

        }
        this.estadoConservacao = estadoConservacao.trim();
    }

    public boolean isDipsonivel(){
        return disponivel;
    }
    public Livro getLivro(){
        return livro;
    }

    public void marcarComoEmprestado(){
        if(!disponivel){
            throw new  IllegalArgumentException("Esse livro não disponivel pra emprestar");

        }
        this.disponivel = false;
    }
    
    public void maracarComoDisponivel(){
        this.disponivel = true;
    }

    @Override
    public String toString() {
        String status = disponivel ? "Disponviel" : "Indisponivel";
        return String.format("[%s] %s - Conservação: %s (%s)",
                codigoPatrimonio, livro.getTitulo(), estadoConservacao, status);
    }

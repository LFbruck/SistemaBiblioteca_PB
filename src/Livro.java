package src;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Livro {
    
    private String titulo;
    private String autor;
    private String isbn;
    private final List<Exemplar> exemplares = new ArrayList<>();

    public Livro(String titulo, String autor, String isbn){
        setTitulo(titulo);
        setAutor(autor);
        setIsbn(isbn);

    }

    public String getTitulo(){
        return titulo;
    }

    public void setTitulo(String titulo){
        if(titulo == null || titulo.isBlank()){
            throw new IllegalArgumentException("Titulo invalido, nõa pdoe ser vazio nem nulo");
        }
        this.titulo = titulo.trim();

    }

    public String getAutor(){
        return autor;
    }
    public void setAuotor(String autor){
        if(autor == null || autor.isBlank()){
            throw new IllegalArgumentException("O autor nõa pode ser vazio nem nulo");

        }
        this.autor = autor.trim();
    }

    public String getIsbn(){
        return isbn;
    }

    public void setIsbn(String isbn){
        if(isbn == null || isbn.isBlank()){
            throw new IllegalArgumentException("O isbn nao pode ser vazio");
        }
        this.isbn = isbn.trim();
    }

    public List<Exemplar> getExemplares(){
        return Collections.unmodifiableList(exemplares);
    }
    public void adicionarExemplar( Exemplar exemplar){
        if(exemplar != null && !exemplares.contains(exemplar)){
            exemplares.add(exemplar);
        }
    }

    public boolean possuiExemplarDisponivel(){
        return buscarExemplarDisponivel() != null;
    }

    public Exemplar buscarExempalrDisponivel(){
        for(Exemplar exemplar : exemplares){
            if(exemplar.isDisponivel()){
                return exemplar;
            }
            return null;
        }
    }
    @Override
    public String toString() {
        return String.format("%s - %s (ISBN: %s) | Exemplares: %d",
                titulo, autor, isbn, exemplares.size());
    }
}
}

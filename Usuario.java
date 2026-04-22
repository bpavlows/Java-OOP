import java.util.ArrayList;
import java.util.List;

public class Usuario{
    private int id;
    private String nome;
    private List<Livros> livrosEmprestados;

    public Usuario(int id, String nome){
        this.id = id;
        this.nome = nome;
        this.livrosEmprestados = new ArrayList<>();
    }

    public String getNome() { return nome; }
    public List<Livros> getLivrosEmprestados() { return livrosEmprestados; }

    public void adicionarLivro(Livros livro){
        livrosEmprestados.add(livro);
    }

    public void removerLivro(Livros livro) {
        livrosEmprestados.remove(livro);
    }
	
}

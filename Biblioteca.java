import java.util.ArrayList;
import java.util.List;

public class Biblioteca{
    private List<Livros> acervo = new ArrayList<>();

    public void registarLivro (Livros livro) {
        acervo.add(livro);
    }

    public void emprestarLivros (Livros livro, Usuario usuario){
        if(livro.isDisponivel()){
            livro.setDisponivel(false);
            usuario.adicionarLivro(livro);
            System.out.println("SUCESSO: " + usuario.getNome() + " levantou o livro '" + livro.getTitulo() + "'.");
        }else{
            System.out.println("ERRO: O livro '" + livro.getTitulo() + "' não encontra-se disponível.");
        }
    }

    public void devolverLivros(Livros livro, Usuario usuario){
        if(usuario.getLivrosEmprestados().contains(livro)){
            livro.setDisponivel(true);
            usuario.removerLivro(livro);
                System.out.println("SUCESSO: Livro '" + livro.getTitulo() + "' devolvido por " + usuario.getNome() + ".");
        }else {
            System.out.println("ERRO: O usuário " + usuario.getNome() + " não possui o livro " + livro.getTitulo() + ".");
        }
    }

    public void listarDisponiveis(){
        System.out.println("\n--- LIVROS DISPONÍVEIS NA BIBLIOTECA ---");
        for (Livros l: acervo){
            if(l.isDisponivel()){
                System.out.println(l);
            }
        }
    }
}

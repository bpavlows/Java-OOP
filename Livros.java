public class Livros{
    private String titulo;
    private String autor;
    private String isbn;
    private boolean disponivel;


    public Livros(String titulo, String autor, String isbn){
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.disponivel = true;
    }

    public String getTitulo() { return titulo; };
    public boolean isDisponivel() { return disponivel; };
    public void setDisponivel(boolean disponivel) {this.disponivel = disponivel;};

    @Override
    public String toString(){
        String estado = disponivel ? "Disponível" : "Emprestado";
        return "Titulo: " + titulo + " | Autor: " + autor + " ["+ estado + "]";
	}
}

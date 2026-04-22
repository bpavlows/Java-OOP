public class Main {
    public static void main(String[] args){
        Biblioteca minhaBiblio = new Biblioteca();

        Livros l1 = new Livros("Java para Iniciantes", "Herbert Schildt", "001");
        Livros l2 = new Livros("Código Limpo", "Robert Martin", "002");

        minhaBiblio.registarLivro(l1);
        minhaBiblio.registarLivro(l2);

        Usuario u1 = new Usuario(101, "Beatriz");
		Usuario u2 = new Usuario(100, "Betania");

        minhaBiblio.listarDisponiveis();

        System.out.println("\n--- Testando Empréstimo ---");

		minhaBiblio.emprestarLivros(l1, u1);
		minhaBiblio.emprestarLivros(l2, u2);
        minhaBiblio.listarDisponiveis();

        System.out.println("\n--- Testando Devolução ---");
        minhaBiblio.devolverLivros(l1, u1);
		minhaBiblio.devolverLivros(l1, u2);
        minhaBiblio.listarDisponiveis();

    }
}

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        Livro livro1 = new Livro("Stranger Things: Raízes do Mal", "Gwenda Bond", 1);
        Livro livro2 = new Livro("Luka Doncic: A Biografia", "Autor Desconhecido", 2);
        Livro livro3 = new Livro("Clean Code", "Robert C. Martin", 3);

        biblioteca.adicionarLivro(livro1);
        biblioteca.adicionarLivro(livro2);
        biblioteca.adicionarLivro(livro3);

        System.out.println("--- Listando após o cadastro ---");
        biblioteca.listarLivros();

        System.out.println("\n--- Testando Empréstimo (Livro ID 2) ---");
        biblioteca.emprestarLivro(2);

        System.out.println("\n--- Tentando pegar o mesmo livro de novo ---");
        biblioteca.emprestarLivro(2);

        System.out.println("\n--- Devolvendo o livro ---");
        biblioteca.devolverLivro(2);


        System.out.println("\n--- Status Final ---");
        biblioteca.listarLivros();




    }
}
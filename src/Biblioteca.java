
import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<Livro> acervo;

    public Biblioteca() {
        this.acervo = new ArrayList<>();
    }

    // Métodos principais
    public String adicionarLivro(Livro livro) {
        acervo.add(livro);
        return "Livro cadastrado!";
    }

    public void listarLivros(){
        for (Livro livro : acervo) {
            System.out.println("Título: " + livro.getTitulo());
            System.out.println("Autor: " + livro.getAutor());
            System.out.println("ID: " + livro.getId());
            System.out.println("---------------------------");
        }
    }

    public void emprestarLivro(int id){
        for (Livro livro : acervo) {
            if (livro.getId() == id) {
                if (livro.isDisponivel()) {
                    livro.emprestar();
                    System.out.println("Sucesso");
                    return;
                } else {
                    System.out.println("Esse livro já está emprestado.");
                    return;
                }
            }
        }
        System.out.println("Livro não encontrado.");
    }

    public void devolverLivro(int id){
        for (Livro livro : acervo){
            if (livro.getId() == id){
                if (!livro.isDisponivel()){
                    livro.devolver();
                    System.out.println("Livro devolvido com sucesso!");
                    return;
                } else {
                    System.out.println("Esse livro já está na biblioteca");
                    return;
                }
            }
        }
        System.out.println("Livro não encontrado.");
    }

}

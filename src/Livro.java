public class Livro {
    private String titulo;
    private String autor;
    private int id;
    private boolean disponivel;

    public Livro(String titulo, String autor, int id){
        this.autor = autor;
        this.titulo = titulo;
        this.id = id;
        this.disponivel = true;
    }

    // getters e setters
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isDisponivel() {
        return disponivel;
    }



    //métodos principais
    public void emprestar(){
        this.disponivel = false;
    }
    public void devolver(){
        this.disponivel = true;
    }

}

public class Libro {

    private String titulo;
    private String autor;
    private String isbn;

    private int anyo;
    private boolean prestado;

    public Libro(String titulo, String autor, String isbn, int anyo) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.anyo = anyo;
        this.prestado = false;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getAnyo() {
        return anyo;
    }

    public boolean isPrestado() {
        return prestado;
    }

    public void setPrestado(boolean prestado) {
        this.prestado = prestado;
    }
    public boolean esNovedad() {
        return anyo >= Biblioteca.ANIO_NOVEDAD;
    }
}

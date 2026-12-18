public class Prestamo {

    private Libro libro;
    private Socio socio;
    private int diaPrestamo;

    public Prestamo(Libro l, Socio s, int d) {
        this.libro = l;
        this.socio = s;
        this.diaPrestamo = d;
    }

    public Libro getLibro() {
        return libro;
    }

    public Socio getSocio() {
        return socio;
    }

    public int getDiaPrestamo() {
        return diaPrestamo;
    }

    public double calcularMulta(int diaActual) {
        int diasRetraso = diaActual - diaPrestamo;
        double multa = 0;

        if (diasRetraso > Biblioteca.DIAS_PRESTAMO) {
            multa = (diasRetraso - Biblioteca.DIAS_PRESTAMO) * Biblioteca.MULTA_POR_DIA;

            if (multa > Biblioteca.MULTA_MAXIMA) {
                multa = Biblioteca.MULTA_MAXIMA;
            }
        }

        return multa;
    }
}

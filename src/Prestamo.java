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
        if (diasRetraso > 15) {
            multa = (diasRetraso - 15) * 0.25;
            if (multa > 5) {
                multa = 5;
            }
        }
        return multa;
    }
}

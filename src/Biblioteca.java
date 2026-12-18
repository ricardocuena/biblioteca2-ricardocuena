import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private String nombre;
    private List<Libro> libros = new ArrayList<>();
    private List<Socio> socios = new ArrayList<>();
    private List<Prestamo> prestamos = new ArrayList<>();
    private List<Prestamo> historico = new ArrayList<>();

    public Biblioteca(String nombre) {
        this.nombre = nombre;
    }

    public void addLibro(Libro libro) {
        libros.add(libro);
    }

    public void addSocio(Socio socio) {
        socios.add(socio);
    }

    public Libro buscarPorTitulo(String titulo) {
        for (Libro l : libros) {
            if (l.getTitulo() == titulo) {
                return l;
            }
        }
        return null;
    }

    public boolean prestar(Libro l, Socio s, int dia) {
        int cantidadPrestamos = 0;
        for (Prestamo p : prestamos) {
            if (p.getSocio().getDni().equals(s.getDni())) {
                cantidadPrestamos++;
            }
        }
        if (l.isPrestado() == true) {
            System.out.println("ERROR: " + l.getTitulo() + " ya esta prestado");
            return false;
        }
        if (!(cantidadPrestamos < s.getMaximoPrestamos())) {
            System.out.println("ERROR: " + s.getNombre() + " ha llegado al maximo de prestamos");
            return false;
        }
        l.setPrestado(true);
        prestamos.add(new Prestamo(l, s, dia));
        System.out.println("Prestamo: " + l.getTitulo() + " -> " + s.getNombre() + " " + s.getApellidos());
        return true;
    }

    public double devolver(Libro l, int diaActual) {
        Prestamo prestamoEncontrado = null;
        for (Prestamo p : prestamos) {
            if (p.getLibro() == l) {
                prestamoEncontrado = p;
            }
        }
        if (prestamoEncontrado == null) {
            System.out.println("ERROR: " + l.getTitulo() + " no esta prestado");
            return 0;
        }

        int diasTranscurridos = diaActual - prestamoEncontrado.getDiaPrestamo();
        double multa = 0;
        if (diasTranscurridos > 15) {
            multa = (diasTranscurridos - 15) * 0.25;
            if (multa > 5) {
                multa = 5;
            }
        }
        prestamos.remove(prestamoEncontrado);
        historico.add(prestamoEncontrado);
        l.setPrestado(false);
        System.out.println("Devolucion: " + l.getTitulo() + " (" + diasTranscurridos + " dias) multa: " + multa);
        return multa;
    }

    public boolean esNovedad(Libro l) {
        return l.getAnyo() >= 2025;
    }

    public void informe(int hoy) {
        String textoAuxiliar = "";
        System.out.println("==============================");
        System.out.println("INFORME " + nombre + " - dia " + hoy);
        System.out.println("==============================");
        int disponibles = 0;
        int prestados = 0;
        for (Libro l : libros) {
            if (l.isPrestado()) {
                prestados++;
            } else {
                disponibles++;
            }
        }
        System.out.println("Libros: " + libros.size() + " (disponibles: " + disponibles + ", prestados: " + prestados + ")");
        System.out.println("--- Prestamos activos ---");
        double total = 0;
        for (Prestamo p : prestamos) {
            // calcular multa
            int x = hoy - p.getDiaPrestamo();
            double m = 0;
            if (x > 15) {
                m = (x - 15) * 0.25;
                if (m > 5) {
                    m = 5;
                }
            }
            total = total + m;
            System.out.println(p.getLibro().getTitulo() + " | " + p.getSocio().getNombre() + " " + p.getSocio().getApellidos()
                    + " | " + x + " dias | multa: " + m);
        }
        System.out.println("Multas pendientes: " + total);
        System.out.println("--- Novedades disponibles ---");
        for (Libro l : libros) {
            if (esNovedad(l) && !l.isPrestado()) {
                System.out.println(l.getTitulo() + " (" + l.getAutor() + ", " + l.getAnyo() + ")");
            }
        }
        System.out.println("--- Socios ---");
        int sociosInfantiles = 0;
        int sociosAdultos = 0;
        for (Socio s : socios) {
            if (s.getEdad() < 14) {
                sociosInfantiles++;
            } else {
                sociosAdultos++;
            }
        }
        System.out.println("Infantiles: " + sociosInfantiles + " | Adultos: " + sociosAdultos);
        System.out.println("Devoluciones registradas: " + historico.size());
    }

    private void imprimirLibro(Libro l) {
        System.out.println(l.getTitulo() + " (" + l.getAutor() + ")");
    }
}

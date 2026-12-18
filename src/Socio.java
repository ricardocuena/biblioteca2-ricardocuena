public class Socio {

    public static final int EDAD_MINIMA_ADULTO = 14;
    private static final int MAX_PRESTAMOS_INFANTIL = 2;
    private static final int MAX_PRESTAMOS_ADULTO = 5;

    private String nombre;
    private String apellidos;
    private String dni;
    private String telefono;
    private String email;
    private int edad;

    public Socio(DatosSocio datosSocio) {
        this.nombre = datosSocio.getNombre();
        this.apellidos = datosSocio.getApellidos();
        this.dni = datosSocio.getDni();
        this.telefono = datosSocio.getTelefono();
        this.email = datosSocio.getEmail();
        this.edad = datosSocio.getEdad();
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getDni() {
        return dni;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmail() {
        return email;
    }

    public int getEdad() {
        return edad;
    }

    public int getMaximoPrestamos() {
        if (edad < EDAD_MINIMA_ADULTO) {
            return MAX_PRESTAMOS_INFANTIL;
        } else {
            return MAX_PRESTAMOS_ADULTO;
        }
    }
}

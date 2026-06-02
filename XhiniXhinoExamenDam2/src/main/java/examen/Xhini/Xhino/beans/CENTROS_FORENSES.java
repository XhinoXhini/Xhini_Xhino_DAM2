package examen.Xhini.Xhino.beans;

public class CENTROS_FORENSES {

    private int    id;
    private String nombre;
    private String pais;
    private int nivel_Seguridad;

    public  CENTROS_FORENSES() {}

    public  CENTROS_FORENSES(String nombre, String pais, int nivel_Seguridad) {
        this.nombre          = nombre;
        this.pais            = pais;
        this.nivel_Seguridad = nivel_Seguridad;

    }

    public  CENTROS_FORENSES(int id, String nombre, String pais, int nivel_Seguridad) {
        this.id              = id;
        this.nombre          = nombre;
        this.pais            = pais;
        this.nivel_Seguridad  = nivel_Seguridad;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public int getNivel_Seguridad() {
        return nivel_Seguridad;
    }

    public void setNivel_Seguridad(int nivel_Seguridad) {
        this.nivel_Seguridad = nivel_Seguridad;
    }

    @Override
    public String toString() {
        return "CENTROS_FORENSES{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", pais='" + pais + '\'' +
                ", nivel_Seguridad=" + nivel_Seguridad +
                '}';
    }
}

package examen.Xhini.Xhino.beans;

public class MUESTRAS_FORENSES {
    private int             id;
    private int          codigo_caso;
    private String          tipo_muestra;
    private String          fecha_recogida;
    private CENTROS_FORENSES  centros_forenses;
    private INFORMES_FORENSES  informes_forenses;

    public MUESTRAS_FORENSES() {
    }

    public MUESTRAS_FORENSES(int id, int codigo_caso, String tipo_muestra, String fecha_recogida, CENTROS_FORENSES centros_forenses, INFORMES_FORENSES informes_forenses) {
        this.id = id;
        this.codigo_caso = codigo_caso;
        this.tipo_muestra = tipo_muestra;
        this.fecha_recogida = fecha_recogida;
        this.centros_forenses = centros_forenses;
        this.informes_forenses = informes_forenses;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCodigo_caso() {
        return codigo_caso;
    }

    public void setCodigo_caso(int codigo_caso) {
        this.codigo_caso = codigo_caso;
    }

    public String getTipo_muestra() {
        return tipo_muestra;
    }

    public void setTipo_muestra(String tipo_muestra) {
        this.tipo_muestra = tipo_muestra;
    }

    public String getFecha_recogida() {
        return fecha_recogida;
    }

    public void setFecha_recogida(String fecha_recogida) {
        this.fecha_recogida = fecha_recogida;
    }

    public CENTROS_FORENSES getCentros_forenses() {
        return centros_forenses;
    }

    public void setCentros_forenses(CENTROS_FORENSES centros_forenses) {
        this.centros_forenses = centros_forenses;
    }

    public INFORMES_FORENSES getInformes_forenses() {
        return informes_forenses;
    }

    public void setInformes_forenses(INFORMES_FORENSES informes_forenses) {
        this.informes_forenses = informes_forenses;
    }

    @Override
    public String toString() {
        return "MUESTRAS_FORENSES{" +
                "id=" + id +
                ", codigo_caso=" + codigo_caso +
                ", tipo_muestra='" + tipo_muestra + '\'' +
                ", fecha_recogida='" + fecha_recogida + '\'' +
                ", centros_forenses=" + centros_forenses +
                ", informes_forenses=" + informes_forenses +
                '}';
    }
}

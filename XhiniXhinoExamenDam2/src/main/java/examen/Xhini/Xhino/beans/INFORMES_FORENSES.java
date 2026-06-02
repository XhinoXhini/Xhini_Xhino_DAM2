package examen.Xhini.Xhino.beans;

public class INFORMES_FORENSES {
    private int id;
    private String adn_positivo;
    private int nivel_riesgo;
    private String conclusion;

    public INFORMES_FORENSES() {
    }

    public INFORMES_FORENSES(int id, String adn_positivo, int nivel_riesgo, String conclusion) {
        this.id = id;
        this.adn_positivo = adn_positivo;
        this.nivel_riesgo = nivel_riesgo;
        this.conclusion = conclusion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAdn_positivo() {
        return adn_positivo;
    }

    public void setAdn_positivo(String adn_positivo) {
        this.adn_positivo = adn_positivo;
    }

    public int getNivel_riesgo() {
        return nivel_riesgo;
    }

    public void setNivel_riesgo(int nivel_riesgo) {
        this.nivel_riesgo = nivel_riesgo;
    }

    public String getConclusion() {
        return conclusion;
    }

    public void setConclusion(String conclusion) {
        this.conclusion = conclusion;
    }

    @Override
    public String toString() {
        return "INFORMES_FORENSES{" +
                "id=" + id +
                ", adn_positivo='" + adn_positivo + '\'' +
                ", nivel_riesgo=" + nivel_riesgo +
                ", conclusion='" + conclusion + '\'' +
                '}';
    }
}

package examen.Xhini.Xhino.dao;
import examen.Xhini.Xhino.beans.INFORMES_FORENSES;
import examen.Xhini.Xhino.beans.MUESTRAS_FORENSES;

import java.util.ArrayList;
public interface MuestrasQueryable {
    ArrayList<MUESTRAS_FORENSES> findByAgencia(int agenciaId);

    MUESTRAS_FORENSES findWithDetalle(int id);

    ArrayList<MUESTRAS_FORENSES> findActivos();

    void addDetalle(int id, INFORMES_FORENSES informes_forenses);
}


package examen.Xhini.Xhino.dao;

import examen.Xhini.Xhino.beans.CENTROS_FORENSES;
import examen.Xhini.Xhino.motores.MotorSQL;

import java.sql.ResultSet;
import java.util.ArrayList;

public class CentrosForensesDAOImpl
extends AbstractDAO<CENTROS_FORENSES>{
    private static final String AUTOR_EXAMEN = "Xhini_Xhino_DAM2";

    private static final String SQL_INSERT = """
            INSERT INTO CENTROS_FORENSES (NOMBRE, PAIS, NIVEL_SEGURIDAD, AUTOR_EXAMEN)
            VALUES (?, ?, ?, ?)
            """;

    private static final String SQL_UPDATE = """
            UPDATE CENTROS_FORENSES
               SET nombre = ?, pais = ?, fecha_fundacion = ?
             WHERE id = ?
            """;

    private static final String SQL_DELETE = """
            DELETE FROM CENTROS_FORENSES
             WHERE id = ?
            """;

    private static final String SQL_FIND = """
            SELECT id, nombre, pais, fecha_fundacion
              FROM CENTROS_FORENSES
             WHERE id = ?
            """;

    private static final String SQL_FIND_ALL = """
            SELECT id, nombre, pais, fecha_fundacion
              FROM CENTROS_FORENSES
             ORDER BY id
            """;


    public CentrosForensesDAOImpl(MotorSQL motorSQL) {
        super(motorSQL, "CENTROS_FORENSES");
    }

    // ── CRUD ───────────────────────────────────────────────────────────────
    @Override
    public void add(CENTROS_FORENSES centrosForenses) {
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_INSERT);
            motorSQL.getPs().setString(1, centrosForenses.getNombre());
            motorSQL.getPs().setString(2, centrosForenses.getPais());
            motorSQL.getPs().setInt  (3, centrosForenses.getNivel_Seguridad());
            motorSQL.getPs().setString(4, AUTOR_EXAMEN);
            int rows = motorSQL.executeUpdate();
            System.out.println("[ADD CENTROS_FORENSES] Insertadas: " + rows);
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
    }

    @Override
    public void update(int id, CENTROS_FORENSES centrosForenses) {
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_UPDATE);
            motorSQL.getPs().setString(1, centrosForenses.getNombre());
            motorSQL.getPs().setString(2, centrosForenses.getPais());
            motorSQL.getPs().setInt  (3, centrosForenses.getNivel_Seguridad());
            motorSQL.getPs().setInt   (4, id);
            int rows = motorSQL.executeUpdate();
            System.out.println("[UPDATE CENTROS_FORENSES] Actualizadas: " + rows);
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
    }

    @Override
    public void delete(int id) {
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_DELETE);
            motorSQL.getPs().setInt(1, id);
            int rows = motorSQL.executeUpdate();
            System.out.println("[DELETE CENTROS_FORENSES] Borradas: " + rows);
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
    }

    @Override
    public CENTROS_FORENSES find(int id) {
        CENTROS_FORENSES centrosForenses = null;
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_FIND);
            motorSQL.getPs().setInt(1, id);
            ResultSet rs = motorSQL.executeQuery();
            if (rs.next()) centrosForenses = mapCENTROS_FORENSES(rs);
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
        return centrosForenses;
    }

    @Override
    public ArrayList<CENTROS_FORENSES> findAll() {
        ArrayList<CENTROS_FORENSES> lista = new ArrayList<>();
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_FIND_ALL);
            ResultSet rs = motorSQL.executeQuery();
            while (rs.next()) lista.add(mapCENTROS_FORENSES(rs));
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
        return lista;
    }

    // ── Mapping ────────────────────────────────────────────────────────────
    private CENTROS_FORENSES mapCENTROS_FORENSES(ResultSet rs) throws Exception {
        CENTROS_FORENSES a = new CENTROS_FORENSES();
        a.setId(rs.getInt("id"));
        a.setNombre(rs.getString("nombre"));
        a.setPais(rs.getString("pais"));
        a.setNivel_Seguridad(rs.getInt("nivel_seguridad"));

        return a;
    }
}

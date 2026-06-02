package examen.Xhini.Xhino.dao;
import examen.Xhini.Xhino.beans.CENTROS_FORENSES;
import examen.Xhini.Xhino.beans.INFORMES_FORENSES;
import examen.Xhini.Xhino.beans.MUESTRAS_FORENSES;
import examen.Xhini.Xhino.motores.MotorSQL;

import java.sql.ResultSet;
import java.util.ArrayList;

public class MuestrasForensesDAOImpl
extends AbstractDAO<MUESTRAS_FORENSES>
implements MuestrasQueryable{

    private static final String AUTOR_EXAMEN = "Xhini_Xhino_DAM2";
    private static final String SQL_INSERT = """
            INSERT INTO  MUESTRAS_FORENSES
                       (CODIGO_CASO, TIPO_MUESTRA ,FECHA_RECOGIDA,CENTRO_ID, AUTOR_EXAMEN)
                   VALUES
                    (?, ?, ?, ?, ?)
            """;

    private static final String SQL_UPDATE = """
            UPDATE MUESTRAS_FORENSES
               SET CODIGO_CASO = ?, TIPO_MUESTRA = ?, FECHA_RECOGIDA = ?, CENTRO_ID = ?,
                   activo = ?, fecha_lanzamiento = ?
             WHERE id = ?
            """;

    private static final String SQL_DELETE = """
            DELETE FROM MUESTRAS_FORENSES
             WHERE id = ?
            """;

    private static final String SQL_FIND = """
            SELECT S.ID,
                   S.CODIGO_CASO,
                   S.TIPO_MUESTRA,
                   S.FECHA_RECOGIDA,
                   S.CENTRO_ID,
                   S.ACTIVO,
                   S.FECHA_LANZAMIENTO,
                   A.ID     AS AGENCIA_ID,
                   A.CODIGO_CASO AS AGENCIA_CODIGO_CASO,
                   A.PAIS   AS AGENCIA_PAIS
              FROM MUESTRAS_FORENSES S
             INNER JOIN AGENCIAS A ON S.AGENCIA_ID = A.ID
             WHERE S.ID = ?
            """;

    private static final String SQL_FIND_ALL = """
            SELECT S.ID,
                   S.CODIGO_CASO,
                   S.TIPO_MUESTRA,
                   S.FECHA_RECOGIDA,
                   S.CENTRO_ID,
                   S.ACTIVO,
                   S.FECHA_LANZAMIENTO,
                   A.ID     AS AGENCIA_ID,
                   A.CODIGO_CASO AS AGENCIA_CODIGO_CASO,
                   A.PAIS   AS AGENCIA_PAIS
              FROM MUESTRAS_FORENSES S
             INNER JOIN AGENCIAS A ON S.AGENCIA_ID = A.ID
             ORDER BY S.ID
            """;

    private static final String SQL_FIND_BY_AGENCIA = """
            SELECT S.ID,
                   S.CODIGO_CASO,
                   S.TIPO_MUESTRA,
                   S.FECHA_RECOGIDA,
                   S.CENTRO_ID,
                   S.ACTIVO,
                   S.FECHA_LANZAMIENTO,
                   A.ID     AS AGENCIA_ID,
                   A.CODIGO_CASO AS AGENCIA_CODIGO_CASO,
                   A.PAIS   AS AGENCIA_PAIS
              FROM MUESTRAS_FORENSES S
             INNER JOIN AGENCIAS A ON S.AGENCIA_ID = A.ID
             WHERE S.AGENCIA_ID = ?
             ORDER BY S.CODIGO_CASO
            """;

    private static final String SQL_FIND_WITH_DETALLE = """
            SELECT S.ID,
                   S.CODIGO_CASO,
                   S.TIPO_MUESTRA,
                   S.FECHA_RECOGIDA,
                   S.CENTRO_ID,
                   S.ACTIVO,
                   S.FECHA_LANZAMIENTO,
                   A.ID               AS AGENCIA_ID,
                   A.CODIGO_CASO           AS AGENCIA_NOMBRE,
                   A.PAIS             AS AGENCIA_PAIS,
                   D.ID               AS DETALLE_ID,
                   D.VELOCIDAD_MAXIMA,
                   D.COMBUSTIBLE,
                   D.VIDA_UTIL,
                   D.TEMPERATURA_MAXIMA
              FROM MUESTRAS_FORENSES S
             INNER JOIN AGENCIAS A         ON S.AGENCIA_ID  = A.ID
             INNER JOIN DETALLE_SATELITE D ON D.SATELITE_ID = S.ID
             WHERE S.ID = ?
            """;

    // ── BONUS_QUERY_ADVANCED ───────────────────────────────────────────────
    private static final String SQL_FIND_ACTIVOS = """
            SELECT S.ID,
                   S.CODIGO_CASO,
                   S.TIPO_MUESTRA,
                   S.FECHA_RECOGIDA,
                   S.CENTRO_ID,
                   S.ACTIVO,
                   S.FECHA_LANZAMIENTO,
                   A.ID               AS AGENCIA_ID,
                   A.NOMBRE           AS AGENCIA_NOMBRE,
                   A.PAIS             AS AGENCIA_PAIS,
                   D.ID               AS DETALLE_ID,
                   D.VELOCIDAD_MAXIMA,
                   D.COMBUSTIBLE,
                   D.VIDA_UTIL,
                   D.TEMPERATURA_MAXIMA
              FROM MUESTRAS_FORENSES S
             INNER JOIN AGENCIAS A         ON S.AGENCIA_ID  = A.ID
             INNER JOIN DETALLE_SATELITE D ON D.SATELITE_ID = S.ID
             WHERE S.ACTIVO = TRUE
             ORDER BY S.ID
            """;

    private static final String SQL_ADD_DETALLE = """
            INSERT INTO detalle_satelite
                (velocidad_maxima, combustible, vida_util, temperatura_maxima,
                 satelite_id, autor_examen)
            VALUES (?, ?, ?, ?, ?, ?)
            """;

    public MuestrasForensesDAOImpl(MotorSQL motorSQL) {
        super(motorSQL, "MUESTRAS_FORENSES");
    }

    @Override
    public void add(MUESTRAS_FORENSES s) {
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_INSERT);
            motorSQL.getPs().setString (1, s.getCODIGO_CASO());
            motorSQL.getPs().setString (2, s.getTIPO_MUESTRA());
            motorSQL.getPs().setDouble (3, s.getFECHA_RECOGIDA());
            motorSQL.getPs().setDouble (4, s.getCENTRO_ID());
            motorSQL.getPs().setBoolean(5, s.isActivo());
            motorSQL.getPs().setDate   (6, java.sql.Date.valueOf(s.getFechaLanzamiento()));
            motorSQL.getPs().setInt    (7, s.getAgencia().getId()); // FK mediante objeto
            motorSQL.getPs().setString (8, AUTOR_EXAMEN);
            int rows = motorSQL.executeUpdate();
            System.out.println("[ADD MUESTRAS_FORENSES] Insertadas: " + rows);
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
    }

    @Override
    public void update(int id, MUESTRAS_FORENSES s) {
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_UPDATE);
            motorSQL.getPs().setString (1, s.getCODIGO_CASO());
            motorSQL.getPs().setString (2, s.getTIPO_MUESTRA());
            motorSQL.getPs().setDouble (3, s.getFECHA_RECOGIDA());
            motorSQL.getPs().setDouble (4, s.getCENTRO_ID());
            motorSQL.getPs().setBoolean(5, s.isActivo());
            motorSQL.getPs().setDate   (6, java.sql.Date.valueOf(s.getFechaLanzamiento()));
            motorSQL.getPs().setInt    (7, id);
            int rows = motorSQL.executeUpdate();
            System.out.println("[UPDATE MUESTRAS_FORENSES] Actualizadas: " + rows);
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
            System.out.println("[DELETE MUESTRAS_FORENSES] Borradas: " + rows);
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
    }

    @Override
    public MUESTRAS_FORENSES find(int id) {
        MUESTRAS_FORENSES s = null;
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_FIND);
            motorSQL.getPs().setInt(1, id);
            ResultSet rs = motorSQL.executeQuery();
            if (rs.next()) s = mapMUESTRAS_FORENSESConAgencia(rs);
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
        return s;
    }

    @Override
    public ArrayList<MUESTRAS_FORENSES> findAll() {
        ArrayList<MUESTRAS_FORENSES> lista = new ArrayList<>();
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_FIND_ALL);
            ResultSet rs = motorSQL.executeQuery();
            while (rs.next()) lista.add(mapMUESTRAS_FORENSESConAgencia(rs));
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
        return lista;
    }

    // ═══════════════════════════════════════════════════════════════════════
    //  CONSULTAS ESPECÍFICAS — MUESTRAS_FORENSESQueryable
    // ═══════════════════════════════════════════════════════════════════════

    @Override
    public ArrayList<MUESTRAS_FORENSES> findByAgencia(int agenciaId) {
        ArrayList<MUESTRAS_FORENSES> lista = new ArrayList<>();
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_FIND_BY_AGENCIA);
            motorSQL.getPs().setInt(1, agenciaId);
            ResultSet rs = motorSQL.executeQuery();
            while (rs.next()) lista.add(mapMUESTRAS_FORENSESConAgencia(rs));
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
        return lista;
    }

    @Override
    public MUESTRAS_FORENSES findWithDetalle(int id) {
        MUESTRAS_FORENSES s = null;
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_FIND_WITH_DETALLE);
            motorSQL.getPs().setInt(1, id);
            ResultSet rs = motorSQL.executeQuery();
            if (rs.next()) s = mapMUESTRAS_FORENSESCompleto(rs);
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
        return s;
    }

    @Override
    public ArrayList<MUESTRAS_FORENSES> findActivos() {
        ArrayList<MUESTRAS_FORENSES> lista = new ArrayList<>();
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_FIND_ACTIVOS);
            ResultSet rs = motorSQL.executeQuery();
            while (rs.next()) lista.add(mapMUESTRAS_FORENSESCompleto(rs));
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
        return lista;
    }

    @Override
    public void addDetalle(int MUESTRAS_FORENSESId, DetalleSatelite d) {
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_ADD_DETALLE);
            motorSQL.getPs().setDouble(1, d.getVelocidadMaxima());
            motorSQL.getPs().setString(2, d.getCombustible());
            motorSQL.getPs().setInt   (3, d.getVidaUtil());
            motorSQL.getPs().setDouble(4, d.getTemperaturaMaxima());
            motorSQL.getPs().setInt   (5, MUESTRAS_FORENSESId);
            motorSQL.getPs().setString(6, AUTOR_EXAMEN);
            int rows = motorSQL.executeUpdate();
            System.out.println("[ADD DetalleSatelite] Insertadas: " + rows);
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
    }

    // ═══════════════════════════════════════════════════════════════════════
    //  MAPPING
    // ═══════════════════════════════════════════════════════════════════════

    private MUESTRAS_FORENSES mapMUESTRAS_FORENSESConAgencia(ResultSet rs) throws Exception {
        MUESTRAS_FORENSES s = new MUESTRAS_FORENSES();
        s.setId(rs.getInt("id"));
        s.setCodigo_caso(rs.getInt("CODIGO_CASO"));
        s.setTIPO_MUESTRA(rs.getString("TIPO_MUESTRA"));
        s.setFECHA_RECOGIDA(rs.getDouble("FECHA_RECOGIDA"));
        s.setCENTRO_ID(rs.getDouble("CENTRO_ID"));
        s.setActivo(rs.getBoolean("activo"));
        s.setFechaLanzamiento(rs.getDate("fecha_lanzamiento") != null
                ? rs.getDate("fecha_lanzamiento").toString() : null);

        // Objeto Agencia construido desde el INNER JOIN — NO se almacena un int
        Agencia a = new Agencia();
        a.setId(rs.getInt("agencia_id"));
        a.setCODIGO_CASO(rs.getString("agencia_nombre"));
        a.setPais(rs.getString("agencia_pais"));
        s.setAgencia(a);

        return s;
    }

    private MUESTRAS_FORENSES mapMUESTRAS_FORENSESCompleto(ResultSet rs) throws Exception {
        MUESTRAS_FORENSES s = mapMUESTRAS_FORENSESConAgencia(rs);

        DetalleSatelite d = new DetalleSatelite();
        d.setId(rs.getInt("detalle_id"));
        d.setVelocidadMaxima(rs.getDouble("velocidad_maxima"));
        d.setCombustible(rs.getString("combustible"));
        d.setVidaUtil(rs.getInt("vida_util"));
        d.setTemperaturaMaxima(rs.getDouble("temperatura_maxima"));
        s.setDetalle(d);

        return s;
    }
}

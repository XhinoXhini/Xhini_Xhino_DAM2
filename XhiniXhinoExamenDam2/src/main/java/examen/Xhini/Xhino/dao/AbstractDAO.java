package examen.Xhini.Xhino.dao;

import examen.Xhini.Xhino.motores.MotorSQL;

import java.sql.PreparedStatement;
import java.util.Map;

public abstract class AbstractDAO<T> implements DAO<T> {

    protected final MotorSQL motorSQL;
    protected final String   tableName;

    public AbstractDAO(MotorSQL motorSQL, String tableName) {
        this.motorSQL  = motorSQL;
        this.tableName = tableName;
    }

    protected void printError(Exception e) {
        System.out.println("[ERROR] " + e.getMessage());
    }

    public int dynamicUpdate(int id, Map<String, Object> campos) {

        if (campos == null || campos.isEmpty()) {
            System.out.println("[DYNAMIC_UPDATE] Mapa de campos vacío. No se actualiza nada.");
            return 0;
        }

        String[] columnas = campos.keySet().toArray(new String[0]);
        StringBuilder sql = new StringBuilder("UPDATE ")
                .append(tableName)
                .append(" SET ");

        for (int i = 0; i < columnas.length; i++) {
            sql.append(columnas[i]).append(" = ?");
            if (i < columnas.length - 1) sql.append(", ");
        }
        sql.append(" WHERE id = ?");

        System.out.println("[DYNAMIC_UPDATE SQL] " + sql);

        int rows = 0;
        try {
            motorSQL.connect();
            motorSQL.prepare(sql.toString());
            PreparedStatement ps = motorSQL.getPs();

            int index = 1;
            for (String col : columnas) {
                Object val = campos.get(col);
                if      (val instanceof String)  ps.setString (index, (String)  val);
                else if (val instanceof Integer) ps.setInt    (index, (Integer) val);
                else if (val instanceof Double)  ps.setDouble (index, (Double)  val);
                else if (val instanceof Boolean) ps.setBoolean(index, (Boolean) val);
                else if (val instanceof Long)    ps.setLong   (index, (Long)    val);
                else                             ps.setObject (index, val);
                index++;
            }
            ps.setInt(index, id);

            rows = motorSQL.executeUpdate();
            System.out.println("[DYNAMIC_UPDATE] Filas actualizadas: " + rows);

        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
        return rows;
    }
}
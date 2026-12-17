package cat.pratfp.gamevault.ressenyes;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalDouble;

/** El COM: el RessenyaDao fet amb JDBC i MariaDB. */
public class RessenyaDaoJdbc implements RessenyaDao {

    private static final String COLUMNES =
            "id, joc_id, jugador_id, nota, comentari, data";

    private final Connection con;

    /** El DAO rep la connexió: qui l'obre és qui la tanca. */
    public RessenyaDaoJdbc(Connection con) {
        this.con = con;
    }

    @Override
    public List<Ressenya> perJoc(int jocId) {
        // TODO FORAT 2: SELECT de les columnes de ressenya WHERE joc_id = ?
        //      ORDER BY data. Fes servir el mètode privat aRessenya(rs).
        throw new UnsupportedOperationException("TODO FORAT 2");
    }

    @Override
    public OptionalDouble notaMitjana(int jocId) {
        // TODO FORAT 3: SELECT AVG(nota) ... WHERE joc_id = ?.
        //      Si el joc no té ressenyes, AVG torna NULL: llavors retorna
        //      OptionalDouble.empty() (pista: rs.wasNull()).
        throw new UnsupportedOperationException("TODO FORAT 3");
    }

    @Override
    public List<RessenyaAmbTitol> ambTitol(int notaMinima) {
        // TODO FORAT 4: JOIN de ressenya i joc (r.joc_id = j.id) amb
        //      WHERE r.nota >= ? i ORDER BY r.nota DESC, j.titol.
        //      Cada fila es converteix en un RessenyaAmbTitol.
        throw new UnsupportedOperationException("TODO FORAT 4");
    }

    @Override
    public Ressenya insereix(Ressenya r) {
        // TODO FORAT 5: INSERT amb Statement.RETURN_GENERATED_KEYS.
        //      El comentari pot ser null. Retorna r.ambId(clau generada).
        throw new UnsupportedOperationException("TODO FORAT 5");
    }

    @Override
    public boolean canviaNota(int id, int novaNota) {
        // TODO FORAT 6: UPDATE ressenya SET nota = ? WHERE id = ?.
        //      Retorna true si s'ha canviat una fila.
        throw new UnsupportedOperationException("TODO FORAT 6");
    }

    @Override
    public boolean esborra(int id) {
        // TODO FORAT 7: DELETE FROM ressenya WHERE id = ?.
        //      Retorna true si s'ha esborrat una fila.
        throw new UnsupportedOperationException("TODO FORAT 7");
    }

    @Override
    public int compta() {
        String sql = "SELECT COUNT(*) FROM ressenya";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            rs.next();
            return rs.getInt(1);
        } catch (SQLException e) {
            throw new DaoException("No s'han pogut comptar les ressenyes",
                    e);
        }
    }

    /** Converteix la fila actual del ResultSet en una Ressenya. */
    private Ressenya aRessenya(ResultSet rs) throws SQLException {
        return new Ressenya(
                rs.getInt("id"),
                rs.getInt("joc_id"),
                rs.getInt("jugador_id"),
                rs.getInt("nota"),
                rs.getString("comentari"),
                rs.getObject("data", LocalDate.class));
    }
}

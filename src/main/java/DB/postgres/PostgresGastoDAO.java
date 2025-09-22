package DB.postgres;

import DAO.GastoDAO;
import tables.Gasto;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class PostgresGastoDAO implements GastoDAO {
    private Connection connection; //Conexion a la DB

    public PostgresGastoDAO(Connection connection) {
        this.connection = connection;
    }
    public void create(Gasto gasto) throws SQLException {
        String sql = "INSERT INTO gastos (dato_gastos, cantidad, tipo_gasto, forma_pago, fecha) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, gasto.getDato_gastos());
            ps.setBigDecimal(2, gasto.getCantidad());
            ps.setString(3, gasto.getTipo_gasto());
            ps.setString(4, gasto.getForma_pago());
            ps.setDate(5, Date.valueOf(gasto.getFecha()));
            ps.executeUpdate();

        }
    }

    @Override
    public Optional<Gasto> findById(Integer id) throws SQLException {
        String sql = "SELECT * FROM gastos WHERE id = ?";
        try(PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setObject(1, id);
            var rs = ps.executeQuery();
            if(rs.next()){
                Gasto gasto = new Gasto(
                        rs.getObject("id", Integer.class),
                        rs.getString("dato_gastos"),
                        rs.getBigDecimal("cantidad"),
                        rs.getString("tipo_gasto"),
                        rs.getString("forma_pago"),
                        rs.getDate("fecha").toLocalDate()
                );
                return Optional.of(gasto);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Gasto> read() {
        String sql = "SELECT * FROM gastos ORDER BY fecha DESC";
        try{
            PreparedStatement ps = connection.prepareStatement(sql);
            return obtainGastoObjectFromRead(ps);
        }catch(SQLException e){
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<Gasto> readByYearAndMonth(int year, int month) throws SQLException {
        String sql = "SELECT * FROM gastos WHERE EXTRACT(YEAR FROM fecha) = ? AND EXTRACT(MONTH FROM fecha) = ? ORDER BY fecha DESC";
        try (PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setInt(1, year);
            ps.setInt(2, month);
            return obtainGastoObjectFromRead(ps);
    }
        }

    @Override
    public List<Gasto> readFirst10() throws SQLException {
        String sql = "SELECT * FROM gastos ORDER BY fecha DESC LIMIT 10";
        try (PreparedStatement ps = connection.prepareStatement(sql)){
            return obtainGastoObjectFromRead(ps);
        }
    }

    private List<Gasto> obtainGastoObjectFromRead(PreparedStatement ps) throws SQLException {
        var rs = ps.executeQuery();
        List<Gasto> gastos = new java.util.ArrayList<>();
        while(rs.next()){
            Gasto gasto = new Gasto(
                    rs.getObject("id", Integer.class),
                    rs.getString("dato_gastos"),
                    rs.getBigDecimal("cantidad"),
                    rs.getString("tipo_gasto"),
                    rs.getString("forma_pago"),
                    rs.getDate("fecha").toLocalDate()
            );
            gastos.add(gasto);
        }
        return gastos;
    }

    public void update(Gasto gasto) throws SQLException {
        String sql = "UPDATE gastos SET dato_gastos = ?, cantidad = ?, tipo_gasto = ?, forma_pago = ?, fecha = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setString(1, gasto.getDato_gastos());
            ps.setBigDecimal(2, gasto.getCantidad());
            ps.setString(3, gasto.getTipo_gasto());
            ps.setString(4, gasto.getForma_pago());
            ps.setDate(5, Date.valueOf(gasto.getFecha()));
            ps.setObject(6, gasto.getId());
            ps.executeUpdate();
        }


    }

    public void delete(Integer id) throws SQLException {
        String sql = "DELETE FROM gastos WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setObject(1, id);
            ps.executeUpdate();
        }
    }
}

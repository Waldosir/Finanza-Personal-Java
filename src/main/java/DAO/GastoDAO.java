package DAO;

import tables.Gasto;

import javax.swing.text.html.Option;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface GastoDAO {
    void create(Gasto gasto) throws SQLException;
    Optional<Gasto> findById(Integer id) throws SQLException;
    List<Gasto> read();
    List<Gasto> readByYearAndMonth(int year, int month) throws SQLException;
    List<Gasto> readFirst10() throws SQLException;
    void update(Gasto gasto) throws SQLException;
    void delete(Integer id) throws SQLException;
}

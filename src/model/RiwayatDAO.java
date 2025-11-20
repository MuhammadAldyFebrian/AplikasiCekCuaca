package model;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RiwayatDAO {
     public void insert(RiwayatCuaca r) throws Exception {
        String sql = "INSERT INTO riwayat_cuaca (kota, suhu, kondisi, kelembapan, angin, icon) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";
        Connection c = DatabaseConnection.getConnection();
        PreparedStatement ps = c.prepareStatement(sql);
        ps.setString(1, r.kota);
        ps.setDouble(2, r.suhu);
        ps.setString(3, r.kondisi);
        ps.setInt(4, r.kelembapan);
        ps.setDouble(5, r.angin);
        ps.setString(6, r.icon);
        ps.executeUpdate();
    }

    public List<RiwayatCuaca> getAll() throws Exception {
        List<RiwayatCuaca> list = new ArrayList<>();
        String sql = "SELECT * FROM riwayat_cuaca ORDER BY id DESC";
        Connection c = DatabaseConnection.getConnection();
        ResultSet rs = c.createStatement().executeQuery(sql);

        while (rs.next()) {
            list.add(new RiwayatCuaca(
                    rs.getInt("id"),
                    rs.getString("kota"),
                    rs.getDouble("suhu"),
                    rs.getString("kondisi"),
                    rs.getInt("kelembapan"),
                    rs.getDouble("angin"),
                    rs.getString("icon"),
                    rs.getString("tanggal_cek")
            ));
        }
        return list;
    }
}

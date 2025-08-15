package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.TVSeries;

public class TVSeriesDAO {

    public List<TVSeries> getAllSeries() {
        List<TVSeries> seriesList = new ArrayList<>();
        String sql = "SELECT * FROM tv_series";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                TVSeries series = new TVSeries();
                series.setId(rs.getInt("id"));
                series.setTitle(rs.getString("title"));
                series.setDescription(rs.getString("description"));
                seriesList.add(series);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return seriesList;
    }
}

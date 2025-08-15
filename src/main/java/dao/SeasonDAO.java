package dao;

import model.Season;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SeasonDAO {

    public List<Season> getSeasonsBySeriesId(int seriesId) {
        List<Season> seasons = new ArrayList<>();
        String sql = "SELECT * FROM season WHERE series_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, seriesId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Season season = new Season();
                season.setId(rs.getInt("id"));
                season.setSeriesId(rs.getInt("series_id"));
                season.setSeasonNumber(rs.getInt("season_number"));
                seasons.add(season);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return seasons;
    }
}

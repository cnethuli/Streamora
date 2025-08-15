package dao;

import model.Episode;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EpisodeDAO {

    public List<Episode> getEpisodesBySeasonId(int seasonId) {
        List<Episode> episodes = new ArrayList<>();
        String sql = "SELECT * FROM episode WHERE season_id = ? ORDER BY episode_number";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, seasonId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Episode episode = new Episode();
                episode.setId(rs.getInt("id"));
                episode.setSeasonId(rs.getInt("season_id"));
                episode.setEpisodeNumber(rs.getInt("episode_number"));
                episode.setTitle(rs.getString("title"));
                episode.setVideoUrl(rs.getString("video_url"));
                episodes.add(episode);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return episodes;
    }
}

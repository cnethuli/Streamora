package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Movie;

public class MovieDAO {

    public List<Movie> getAllMovies() {
        List<Movie> movies = new ArrayList<>();
        String SELECT_ALL_MOVIES = "SELECT * FROM movies";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(SELECT_ALL_MOVIES);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Movie movie = new Movie();
                movie.setId(rs.getInt("id"));
                movie.setTitle(rs.getString("title"));
                movie.setGenre(rs.getString("genre"));
                movie.setDescription(rs.getString("description"));
                movie.setVideoUrl(rs.getString("video_url"));
                movies.add(movie);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return movies;
    }

    public Movie getMovieById(int id) {
        Movie movie = null;
        String SELECT_MOVIE_BY_ID = "SELECT * FROM movies WHERE id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(SELECT_MOVIE_BY_ID)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                movie = new Movie();
                movie.setId(rs.getInt("id"));
                movie.setTitle(rs.getString("title"));
                movie.setGenre(rs.getString("genre"));
                movie.setDescription(rs.getString("description"));
                movie.setVideoUrl(rs.getString("video_url"));
            }
            rs.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return movie;
    }

    public void addMovie(Movie movie) {
        String INSERT_MOVIE = "INSERT INTO movies (title, description, video_url, genre) VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(INSERT_MOVIE)) {

            ps.setString(1, movie.getTitle());
            ps.setString(2, movie.getDescription());
            ps.setString(3, movie.getVideoUrl());
            ps.setString(4, movie.getGenre());

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateMovie(Movie movie) {
        String UPDATE_MOVIE = "UPDATE movies SET title = ?, description = ?, video_url = ?, genre = ? WHERE id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(UPDATE_MOVIE)) {

            ps.setString(1, movie.getTitle());
            ps.setString(2, movie.getDescription());
            ps.setString(3, movie.getVideoUrl());
            ps.setString(4, movie.getGenre());
            ps.setInt(5, movie.getId());

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteMovie(int id) {
        String DELETE_MOVIE = "DELETE FROM movies WHERE id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(DELETE_MOVIE)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Movie> searchMovies(String keyword) {
        List<Movie> movies = new ArrayList<>();
        String SEARCH_MOVIES = "SELECT * FROM movies WHERE title LIKE ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(SEARCH_MOVIES)) {

            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Movie movie = new Movie();
                movie.setId(rs.getInt("id"));
                movie.setTitle(rs.getString("title"));
                movie.setGenre(rs.getString("genre"));
                movie.setDescription(rs.getString("description"));
                movie.setVideoUrl(rs.getString("video_url"));
                movies.add(movie);
            }

            rs.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return movies;
    }

    public List<Movie> getMoviesByGenre(String genre) {
        List<Movie> movies = new ArrayList<>();
        String MOVIE_GENRE = "SELECT * FROM movies WHERE genre = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(MOVIE_GENRE)) {

            ps.setString(1, genre);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Movie movie = new Movie();
                movie.setId(rs.getInt("id"));
                movie.setTitle(rs.getString("title"));
                movie.setDescription(rs.getString("description"));
                movie.setGenre(rs.getString("genre"));
                movie.setVideoUrl(rs.getString("video_url"));
                movies.add(movie);
            }

            rs.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return movies;
    }
}

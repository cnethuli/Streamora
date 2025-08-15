package model;

public class Season {
    private int id;
    private int seriesId;
    private int seasonNumber;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getSeriesId() { return seriesId; }
    public void setSeriesId(int seriesId) { this.seriesId = seriesId; }

    public int getSeasonNumber() { return seasonNumber; }
    public void setSeasonNumber(int seasonNumber) { this.seasonNumber = seasonNumber; }
}

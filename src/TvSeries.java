public class TvSeries extends Video {
    private final int episodes;

    public TvSeries (String title, int duration, int episodes){
        super (title, duration);
        this.episodes = episodes;
    }

    public int getEpisodes() {
        return episodes;
    }

    public String getInfo() {
        return "ID: " + getId() + " | " + "Title: " + getTitle() + " | " + "Duration: " + getDuration() + " | " + "Episodes: " + getEpisodes();
    }
}

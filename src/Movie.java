public class Movie extends Video {
    private final double rating;

    public Movie (String title, int duration, double rating) {
        super (title, duration);
        this.rating = rating;
    }

    public double getRating() {
        return rating;
    }

    public String getInfo() {
        return "ID: " + getId() + " | " + "Title: " + getTitle() + " | " + "Duration: " + getDuration() + " | " + "Rating: " + getRating();
    }
}

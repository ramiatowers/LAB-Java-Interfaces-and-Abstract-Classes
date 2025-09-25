abstract class Video {
    private static int nextId = 1;
    private final int id;
    private final String title;
    private final int duration;

    public Video (String title, int duration){
        this.id = nextId ++;
        this.title = title;
        this.duration = duration;
    }

    public int getId(){
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getDuration() {
        return duration;
    }

    public String getInfo(){
        return "ID: " + getId() + " | " + "Title: " + getTitle() + " | " + "Duration: " + getDuration();
    }
}

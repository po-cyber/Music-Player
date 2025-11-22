package com.project.model;

public class Song {

    String title;
    String singers;
    double duration;
    boolean favorite; 

    public Song(String title, String singers, double duration, boolean favorite) {
        this.title = title;
        this.singers = singers;
        this.duration = duration;
        this.favorite = favorite;
    }

    public Song(String title, String singers, double duration) {
        this(title, singers, duration, false);
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public String getSingers() {
        return singers;
    }
    public void setSingers(String singers) {
        this.singers = singers;
    }

    public double getDuration() {
        return duration;
    }
    public void setDuration(double duration) {
        this.duration = duration;
    }

    public boolean isFavorite() {   
        return favorite;
    }
    public void setFavorite(boolean favorite) {  
        this.favorite = favorite;
    }

    @Override
    public String toString() {
        return "Song [title=" + title + ", singers=" + singers +
               ", duration=" + duration + ", favorite=" + favorite + "]";
    }
}

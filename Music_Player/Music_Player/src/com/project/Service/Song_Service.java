package com.project.Service;

import java.util.ArrayList;
import java.util.List;
import com.project.model.Song;

public class Song_Service {

    private List<Song> songs = new ArrayList<>();


    public void addSong(Song s) {
        songs.add(s);
        System.out.println("Song Added Successfully!");
    }


    public void removeSong(String title) {
        songs.removeIf(s -> s.getTitle().equalsIgnoreCase(title));
    }


    public List<Song> getAllSongs() {
        return songs;
    }

    
    public Song searchSong(String title) {
        for (Song s : songs) {
            if (s.getTitle().equalsIgnoreCase(title)) {
                return s;
            }
        }
        return null;
    }


    public boolean toggleFavorite(String title) {
        Song s = searchSong(title);
        if (s != null) {
            s.setFavorite(!s.isFavorite());
            return true;
        }
        return false;
    }

    // Get only favorite songs
    public List<Song> getFavoriteSongs() {
        List<Song> fav = new ArrayList<>();
        for (Song s : songs) {
            if (s.isFavorite()) fav.add(s);
        }
        return fav;
    }
}

package com.project.Service;


import java.util.ArrayList;
import java.util.List;
import com.project.model.Playlist;
import com.project.model.Song;
public class PlayList_Service {
	    List<Playlist> playlists = new ArrayList<>();

	    public void createPlaylist(String name) {
	        playlists.add(new Playlist(name, new ArrayList<>()));
	        System.out.println("Playlist created: " + name);
	    }


	    public Playlist getPlaylist(String name) {
	        for (Playlist p : playlists) {
	            if (p.getSong_name().equalsIgnoreCase(name)) return p;
	        }
	        return null;
	    }


	    public void addSongToPlaylist(String playlistName, Song s) {
	        Playlist p = getPlaylist(playlistName);
	        if (p != null) {
	            p.getSong().add(s);
	            System.out.println("Added to playlist!");
	        }
	    }

	    public void removeSongFromPlaylist(String playlistName, String songTitle) {
	        Playlist p = getPlaylist(playlistName);
	        if (p != null) {
	            p.getSong().removeIf(song -> song.getTitle().equalsIgnoreCase(songTitle));
	        }
	    }

	    public List<Playlist> getAllPlaylists() {
	        return playlists;
	    }
	}


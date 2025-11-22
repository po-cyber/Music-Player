package com.project.Service;

import java.util.List;
import com.project.model.Song;

public class Player_Service {
	    int currentIndex = -1;
	    boolean isPlaying = false;

	    public void playSong(Song s) {
	        System.out.println("\n Now Playing: " + s.getTitle() + " - " + s.getSingers());
	        isPlaying = true;
	    }


	    public void playSongFromList(List<Song> songs, int index) {
	        if (songs == null || songs.isEmpty()) {
	        	return;
	        }
	        if (index < 0 || index >= songs.size()) {
	        	return;
	        }

	        currentIndex = index;
	        playSong(songs.get(index));
	    }


	    public void pause() {
	        if (isPlaying) {
	            System.out.println("Paused");
	            isPlaying = false;
	        } else {
	            System.out.println("Nothing is playing");
	        }
	    }

	    public void next(List<Song> songs) {
	        if (songs.isEmpty()) return;

	        currentIndex = (currentIndex + 1) % songs.size();
	        playSong(songs.get(currentIndex));
	    }


	    public void previous(List<Song> songs) {
	        if (songs.isEmpty()) return;

	        currentIndex = (currentIndex - 1 + songs.size()) % songs.size();
	        playSong(songs.get(currentIndex));
	    }
	}


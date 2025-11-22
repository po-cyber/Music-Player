package com.project.model;

import java.util.List;

public class Playlist {
	String playList_name;
	List<Song>songs;
	
	/**
	 * @return the song_name
	 */
	public String getSong_name() {
		return playList_name;
	}
	/**
	 * @param song_name the song_name to set
	 */
	public void setSong_name(String song_name) {
		this.playList_name = song_name;
	}
	/**
	 * @return the songs
	 */
	public List<Song> getSong() {
		return songs;
	}
	/**
	 * @param songs the songs to set
	 */
	public void setSong(List<Song> song) {
		this.songs = song;
	}
	@Override
	public String toString() {
		return "Playlist [song_name=" + playList_name + ", songs=" + songs + "]";
	}
	public Playlist(String song_name, List<Song> song) {
		super();
		this.playList_name = song_name;
		this.songs = song;
	}
	
}

package com.project.view;

import java.util.List;
import java.util.Scanner;

import com.project.model.Song;
import com.project.model.Playlist;
import com.project.Service.Song_Service;
import com.project.Service.Player_Service;
import com.project.Service.PlayList_Service;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Song_Service songService = new Song_Service();
        Player_Service playerService = new Player_Service();
        PlayList_Service playlistService = new PlayList_Service();

        while (true) {
            System.out.println("\n===== MUSIC PLAYER =====");
            System.out.println("1. Add Song");
            System.out.println("2. View All Songs");
            System.out.println("3. Play Song");
            System.out.println("4. Mark favorite");
            System.out.println("5. View Favorite Songs");
            System.out.println("6. Create Playlist");
            System.out.println("7. Add Song to Playlist");
            System.out.println("8. View Playlist Songs");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {

            case 1:
                System.out.print("Enter Song Title: ");
                String title = sc.nextLine();

                System.out.print("Enter Singer Name: ");
                String singer = sc.nextLine();

                System.out.print("Enter Duration: ");
                double dur = sc.nextDouble();
                sc.nextLine();

                songService.addSong(new Song(title, singer, dur, false));
                break;

            case 2:
                List<Song> allSongs = songService.getAllSongs();
                if (allSongs.isEmpty()) {
                    System.out.println("No songs available.");
                } else {
                    System.out.println("\n---- All Songs ----");
                    for (Song s : allSongs) {
                        System.out.println(s);
                    }
                }
                break;

            case 3:
                System.out.print("Enter Song Title to Play: ");
                String playTitle = sc.nextLine();
                Song s = songService.searchSong(playTitle);
                if (s != null) {
                    playerService.playSong(s);
                } else {
                    System.out.println("Song not found!");
                }
                break;

            case 4:
                System.out.print("Enter Title to Favorite: ");
                String favTitle = sc.nextLine();
                boolean updated = songService.toggleFavorite(favTitle);
                System.out.println(updated ? "Updated!" : "Song not found.");
                break;

            case 5:
                List<Song> favs = songService.getAllSongs();
                if (favs.isEmpty()) {
                    System.out.println("No favorites found.");
                } else {
                    System.out.println("\n---- Favorite Songs ----");
                    for (Song fs : favs) System.out.println(fs);
                }
                break;

            case 6:
                System.out.print("Enter Playlist Name: ");
                String pname = sc.nextLine();
                playlistService.createPlaylist(pname);
                break;

            case 7:
                System.out.print("Enter Playlist Name: ");
                String plName = sc.nextLine();

                System.out.print("Enter Song Title to Add: ");
                String addSongName = sc.nextLine();

                Song selectedSong = songService.searchSong(addSongName);
                if (selectedSong != null) {
                    playlistService.addSongToPlaylist(plName, selectedSong);
                } else {
                    System.out.println("Song does not exist!");
                }
                break;

            case 8:
                System.out.print("Enter Playlist Name: ");
                String vname = sc.nextLine();

                Playlist pl = playlistService.getPlaylist(vname);
                if (pl == null) {
                    System.out.println("Playlist not found!");
                } else {
                    System.out.println("\n--- Songs in Playlist " + vname + " ---");
                    for (Song ps : pl.getSong()) {
                        System.out.println(ps);
                    }
                }
                break;

            case 9:
                System.out.println("Exiting Music Player...");
                sc.close();
                return;

            default:
                System.out.println("Invalid choice!");
                break;
            }
        }
    }
}

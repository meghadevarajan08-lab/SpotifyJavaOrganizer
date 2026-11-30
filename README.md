#Spotify Playlist Organizer

This is a Java terminal app that reads song titles and artists from a local CSV file.

## The Problem
I wanted to create an easier way to find songs in long playlists without having to scroll through the whole list.

## How it Works
This program reads songs from songs.csv, stores them into an ArrayList, and then sorts them alphabetically by title. You are able to display this sorted list, search for part of the title, or add songs. The program saves these to songs.csv so these additoons will still be there when you restart.

![Playlist organizer flowchart](playlist-flowchart.png)

Originally, I planned to connect to the Spotify API, however I switched to using a local CSV because I wanted this program to run offline.

##Tech Stack
- Java and a Java JDK
- BufferedWriter and BufferedReader to read and save songs
- ArrayList for storing songs and Scanner for the menu user input
- Git and GitHub
- songs.csv for the local song storage

## Setup and Run

1. Install Git and a Java JDK if not already done. Run 'git --version' and 'javac -version' to confirm that both are available.
2. Clone my repo and open the project folder:
	bash commands - 
       "	git clone https://github.com/meghadevarajan08-lab/SpotifyJavaOrganizer.git "
       "	cd SpotifyJavaOrganizer "
3. Compile and run the program. The sample file 'songs.csv' has been provided.
	bash commands -
       "	javac PlaylistOrganizer.java " 

       "	java PlaylistOrganizer " 

## Menu Options
| Option | Its Function |
|-----|-----------------|
| '1' | Displays songs by title alphabetically|
| '2' | Exits from the program|
| '3' | Searches for part of a song title and ignores capitalization|
| '4' | Asks user for title and singer and saves that new song to 'songs.csv'|

## Sample Run
Choose '3' and type 'KING'. The program will print: 
	"Kingston - Faye Webster" 
Choose '4' and then enter 'After the Storm' for the title and 'Kali Uchis' for the singer. Choose '1' to view the new song in the sorted list. The song continues to appear even after exiting and restarting.

## Roadmap
- [x] Build the menu in terminal 
- [x] Read in songs from a local csv file
- [x] Sort and display songs by their title
- [x] Add title search that is case insensitive
- [x] Add and save new songs through the choice menu

## Demo 
Walkthrough video on the way



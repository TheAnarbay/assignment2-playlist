# Assignment 2: Playlist

This program models a simple music app with three classes: `Artist`, `Song`, and `Playlist`. An artist cannot be changed after creation, a song belongs to one artist and tracks plays and likes, and a playlist stores songs in an array. The same song object can be in multiple playlists, so playing it in one updates its plays everywhere.

![Class diagram](docs/classes.jpeg)

## Compile and Run

```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

`Why may getArtist() return the object itself, while getSongs() must return a new array?`

Artist is immutable (all fields are final and there are no setters), so returning it directly cannot change its data. An array can be modified from outside, so getSongs() must return a copy to protect the internal songs array of the playlist.

`Why is the link between Playlist and Song an aggregation?`
Because a song can exist without a playlist and can be shared between several playlists at the same time.


`One bug I met and how I fixed it:`
In Song, I wrote new Artist(null, null, 0); without assigning it to this.artist, so the final field stayed uninitialized and did not compile. I fixed it by changing the line to this.artist = new Artist(null, null, 0);


`AI USe`
I used Gemini to understand the assignment and OOP concepts and help write the UML diagram draft.

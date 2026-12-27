# Mixtapestry

A small Java app for building playlists in the terminal. Search the library, add songs, reorder them and see the running time update.

```text
Enter search term (empty to return): position

Search Results:
1. Good Position by Yin Yoga Academy (3:39)
2. Position (Live) by Hot Water Music (4:29)
Enter song number to add (0 to cancel): 1
Song added to playlist.
```

## What it does

- Finds songs from any part of the title, ignoring capitals.
- Creates, copies, renames and deletes playlists.
- Adds, removes and moves songs.
- Refuses wrong menu choices and playlists with no name.

## Run it

Needs Java 11 or newer and nothing else.

```bash
javac -d out src/*.java test/*.java
java -cp out Mixtapestry
```

## Test it

```bash
java -cp out MixtapestryTest
```

Eight checks cover searching, running time, reordering, and making sure that editing a copy leaves the original alone.

## Limits

It manages lists and does not play music. The library has 20 sample songs, and playlists disappear when you close the app.

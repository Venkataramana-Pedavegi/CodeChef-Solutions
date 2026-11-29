# HBCOLLAB02

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Collection Mapping - Lab 2

A music application manages playlists containing multiple songs. The order in which songs are added to a playlist must be preserved when the playlist is saved and retrieved from the database.

For example, consider a playlist containing the following songs:

```
Intro
Focus
Finish

```

After saving and retrieving the playlist, the songs must appear in the same order.

The application uses Hibernate ORM to manage playlist records. The provided `Playlist.java` contains a `List<String>` field named `songs`, but its collection mapping is incomplete.

Your task is to configure the `songs` field using JPA annotations so that Hibernate stores the songs in a separate table while preserving their insertion order.

 **Requirements** 

Open `src/main/java/com/hibernate/lab/Playlist.java` and complete the TODO section immediately above the `songs` field.

- Add the @ElementCollection annotation to map songs as a collection of string values.
- Add the @CollectionTable annotation with the table name playlist_songs.
- Configure @JoinColumn inside @CollectionTable to use playlist_id as the foreign key column referencing the playlist's primary key.
- Add the @Column annotation with the name song to specify where each song value is stored.
- Add the @OrderColumn annotation with the column name position to preserve the order of songs in the list.
- Add the required imports from jakarta.persistence.

The resulting database structure must use:

- playlists: Stores playlist records with their IDs and titles.
- playlist_songs: Stores song values using playlist_id to associate each song with its playlist, song to store the song name, and position to store its index in the list.

The `position` values must start from `0` for each playlist and increase by `1` for each subsequent song.

The order of songs must remain unchanged after the playlist is persisted and retrieved in a new Hibernate session.

Unlike a `Set`, a `List` allows duplicate song names. Duplicate entries must be retained at their respective positions.

 **Important Instructions** 

- Modify only the TODO section and add the necessary imports in Playlist.java.
- Do not change the existing List<String> declaration or its ArrayList initialization.
- Do not modify the constructors, getters, setters, ID mapping, or addSong() method.
- Do not modify Main.java or HibernateUtil.java.
- Do not create any additional entity classes or database tables manually.
- Use JPA annotations to configure the collection mapping and maintain the song order.

 **Expected Output** 

```
0: Intro
1: Focus
2: Finish

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:46:12.086Z  

```cpp

    public String getTitle() {
        return title;
    }

    public List<String> getSongs() {
        return songs;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setSongs(List<String> songs) {
        this.songs = songs;
    }

    public void addSong(String song) {
        songs.add(song);
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/HBCOLLAB02)
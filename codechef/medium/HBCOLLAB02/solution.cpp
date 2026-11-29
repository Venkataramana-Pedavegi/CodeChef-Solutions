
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
package com.demo.mixcanzonebackend.exceptions;

public class PlaylistNotFoundException extends Exception {
    private final Long id;
    private final String playlistName;
    private final String username;

    public static PlaylistNotFoundException createWithId(Long id) {
        return new PlaylistNotFoundException(id, "Playlist with ID '" + id + "' not found");
    }

    public static PlaylistNotFoundException createWithName(String playlistName) {
        return new PlaylistNotFoundException(null, "Playlist '" + playlistName + "' not found");
    }

    public static PlaylistNotFoundException createWithUsername(String username) {
        return new PlaylistNotFoundException(null, "User '" + username + "' has no playlists");
    }

    private PlaylistNotFoundException(Long id, String message) {
        super(message);
        this.id = id;
        this.playlistName = null;
        this.username = null;
    }
}

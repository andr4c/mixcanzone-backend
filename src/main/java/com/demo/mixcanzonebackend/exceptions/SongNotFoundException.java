package com.demo.mixcanzonebackend.exceptions;

import java.util.List;

public class SongNotFoundException extends Exception {
    private final Long id;
    private final List<Long> ids;

    public static SongNotFoundException createWithId(Long id) {
        return new SongNotFoundException(id, "Song with ID '" + id + "' not found");
    }

    public static SongNotFoundException createWithIds(List<Long> ids) {
        return new SongNotFoundException(ids, "Songs with IDs " + ids + " not found");
    }

    private SongNotFoundException(Long id, String message) {
        super(message);
        this.id = id;
        this.ids = null;
    }

    private SongNotFoundException(List<Long> ids, String message) {
        super(message);
        this.id = null;
        this.ids = ids;
    }
}

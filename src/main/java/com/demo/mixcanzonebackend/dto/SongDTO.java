package com.demo.mixcanzonebackend.dto;

import lombok.Data;

import java.util.List;

import com.demo.mixcanzonebackend.entity.PlaylistEntity;

@Data
public class SongDTO {
    private Long id;
    private String title;
    private String artist;
    private String genre;
    private List<PlaylistEntity> playlists;
}

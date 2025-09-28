package com.demo.mixcanzonebackend.dto;

import lombok.Data;

import java.util.List;

import com.demo.mixcanzonebackend.entity.SongEntity;

@Data
public class PlaylistDTO {
    private Long id;
    private String name;
    private List<SongEntity> songs;
    private List<Long> songIds;
    private String ownerUserName;
}

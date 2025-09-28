package com.demo.mixcanzonebackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.mixcanzonebackend.entity.PlaylistEntity;

import java.util.Optional;

@Repository
public interface PlaylistRepository extends JpaRepository<PlaylistEntity, Long> {
    Optional<PlaylistEntity> findPlaylistByName(String playlistName);
}

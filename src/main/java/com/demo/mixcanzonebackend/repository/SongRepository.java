package com.demo.mixcanzonebackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.mixcanzonebackend.entity.SongEntity;

import java.util.Collection;
import java.util.List;

@Repository
public interface SongRepository extends JpaRepository<SongEntity, Long> {
    List<SongEntity> findByGenre(String genre);
}

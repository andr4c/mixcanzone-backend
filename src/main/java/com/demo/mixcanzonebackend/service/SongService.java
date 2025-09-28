package com.demo.mixcanzonebackend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.demo.mixcanzonebackend.dto.PlaylistDTO;
import com.demo.mixcanzonebackend.dto.SongDTO;
import com.demo.mixcanzonebackend.entity.PlaylistEntity;
import com.demo.mixcanzonebackend.entity.SongEntity;
import com.demo.mixcanzonebackend.exceptions.PlaylistNotFoundException;
import com.demo.mixcanzonebackend.exceptions.SongNotFoundException;
import com.demo.mixcanzonebackend.mapper.SongMapper;
import com.demo.mixcanzonebackend.repository.PlaylistRepository;
import com.demo.mixcanzonebackend.repository.SongRepository;

import java.util.List;

@RequiredArgsConstructor
@Service
public class SongService {
    private final SongRepository songRepository;
    private final PlaylistRepository playlistRepository;
    private final SongMapper songMapper;

    public void addSong(SongEntity song) {
        songRepository.save(song);
    }

    public void removeSong(Long id) throws SongNotFoundException {
        if (!songRepository.existsById(id)) {
            throw SongNotFoundException.createWithId(id);
        }

        songRepository.deleteById(id);
    }

    public List<SongDTO> getAllSongs() {
        List<SongEntity> songs = songRepository.findAll();
        return songs.stream()
                .map(songMapper::entityToDTO)
                .toList();
    }

    public void generatePlaylist(PlaylistDTO playlistDTO) throws SongNotFoundException, PlaylistNotFoundException {
        List<Long> songIDs = playlistDTO.getSongIds();
        String playlistName = playlistDTO.getName();

        if (songIDs == null || songIDs.isEmpty()) {
            throw SongNotFoundException.createWithIds(songIDs);
        }

        if (playlistName == null) {
            throw PlaylistNotFoundException.createWithName(playlistName);
        }

        List<SongEntity> songs = songRepository.findAllById(songIDs);

        PlaylistEntity playlist = new PlaylistEntity();
        playlist.setName(playlistName);
        playlist.setSongs(songs);

        playlistRepository.save(playlist);
    }

    public List<SongDTO> getSongsByGenre(String genre) {
        return songRepository.findByGenre(genre).stream()
                .map(songMapper::entityToDTO)
                .toList();
    }

}

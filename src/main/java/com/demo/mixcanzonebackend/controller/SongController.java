package com.demo.mixcanzonebackend.controller;

import com.demo.mixcanzonebackend.dto.SongDTO;
import com.demo.mixcanzonebackend.repository.AnswerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.demo.mixcanzonebackend.entity.SongEntity;
import com.demo.mixcanzonebackend.exceptions.SongNotFoundException;
import com.demo.mixcanzonebackend.service.SongService;

import java.util.List;

@RequiredArgsConstructor
@RequestMapping("/api")
@RestController
public class SongController {
    private final SongService songService;

    private final AnswerRepository answerRepository;

    @PostMapping("/admin/songs")
    public void addSong(@RequestBody SongEntity song) {
        songService.addSong(song);
    }

    @DeleteMapping("/admin/songs/delete/{id}")
    public void deleteSong(@PathVariable Long id) throws SongNotFoundException {
        songService.removeSong(id);
    }

    @GetMapping("/admin/songs")
    public List<SongDTO> getAllSongs() {
        return songService.getAllSongs();
    }
}

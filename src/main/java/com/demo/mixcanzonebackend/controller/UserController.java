package com.demo.mixcanzonebackend.controller;

import com.demo.mixcanzonebackend.dto.PlaylistDTO;
import com.demo.mixcanzonebackend.dto.UserDTO;
import com.demo.mixcanzonebackend.dto.UserProfileDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.demo.mixcanzonebackend.exceptions.PlaylistNotFoundException;
import com.demo.mixcanzonebackend.exceptions.UserAlreadyExistsException;
import com.demo.mixcanzonebackend.exceptions.UserNotFoundException;
import com.demo.mixcanzonebackend.service.UserService;

import java.util.List;

@RequiredArgsConstructor
@RequestMapping("/api")
@RestController
public class UserController {
    private final UserService userService;

    @CrossOrigin(origins = { "http://localhost:8080", "http://localhost:3000" })
    @PostMapping("/register")
    public void registerUser(@Valid @RequestBody UserDTO user) throws UserAlreadyExistsException {
        userService.registerUser(user);
    }

    @GetMapping("/user/profile/{username}")
    public UserProfileDTO getUserProfile(@PathVariable String username) throws UserNotFoundException {
        return userService.getUserProfile(username);
    }

    @CrossOrigin(origins = { "http://localhost:8080", "http://localhost:3000" })
    @DeleteMapping("/user/{username}")
    public void deleteAccount(@PathVariable String username) throws UserNotFoundException {
        userService.deleteAccount(username);
    }

    @GetMapping("/user/{username}/playlists")
    List<PlaylistDTO> getUserPlaylists(@PathVariable String username) throws UserNotFoundException {
        return userService.getUserPlaylists(username);
    }

    @CrossOrigin(origins = { "http://localhost:8080", "http://localhost:3000" })
    @DeleteMapping("/user/{username}/playlists/{playlistId}")
    public void deleteUserPlaylist(@PathVariable String username, @PathVariable Long playlistId)
            throws UserNotFoundException, PlaylistNotFoundException {
        userService.deleteUserPlaylist(username, playlistId);
    }

    @GetMapping("/user/{username}/playlist-statistics")
    public String getUserPlaylistsStatistics(@PathVariable String username)
            throws UserNotFoundException, PlaylistNotFoundException {
        // Most common genre
        return userService.getUserPlaylistsStatistics(username);
    }

    @CrossOrigin(origins = { "http://localhost:8080", "http://localhost:3000" })
    @PostMapping("/user/{username}/playlist/{playlistName}")
    public void savePlaylist(@PathVariable String username, @PathVariable String playlistName)
            throws UserNotFoundException, PlaylistNotFoundException {
        userService.savePlaylist(username, playlistName);
    }
}

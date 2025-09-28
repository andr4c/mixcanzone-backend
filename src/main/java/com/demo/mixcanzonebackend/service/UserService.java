package com.demo.mixcanzonebackend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.demo.mixcanzonebackend.dto.PlaylistDTO;
import com.demo.mixcanzonebackend.dto.UserDTO;
import com.demo.mixcanzonebackend.dto.UserProfileDTO;
import com.demo.mixcanzonebackend.entity.PlaylistEntity;
import com.demo.mixcanzonebackend.entity.SongEntity;
import com.demo.mixcanzonebackend.entity.UserEntity;
import com.demo.mixcanzonebackend.exceptions.PlaylistNotFoundException;
import com.demo.mixcanzonebackend.exceptions.UserAlreadyExistsException;
import com.demo.mixcanzonebackend.exceptions.UserNotFoundException;
import com.demo.mixcanzonebackend.mapper.PlaylistMapper;
import com.demo.mixcanzonebackend.mapper.UserMapper;
import com.demo.mixcanzonebackend.repository.PlaylistRepository;
import com.demo.mixcanzonebackend.repository.UserRepository;

import java.util.*;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    private final PlaylistRepository playlistRepository;
    private final UserMapper userMapper;
    private final PlaylistMapper playlistMapper;

    @Autowired
    private final PasswordEncoder passwordEncoder;

    public void registerUser(UserDTO userDTO) throws UserAlreadyExistsException {
        String username = userDTO.getUserName();
        String email = userDTO.getEmail();

        if (userRepository.findByUserName(username).isPresent()) {
            throw UserAlreadyExistsException.createWithUsername(username);
        }

        if (userRepository.findByEmail(email).isPresent()) {
            throw UserAlreadyExistsException.createWithEmail(email);
        }

        UserEntity user = new UserEntity();
        user.setUserName(userDTO.getUserName());
        user.setFirstName(userDTO.getFirstName());
        user.setLastName(userDTO.getLastName());
        user.setEmail(userDTO.getEmail());
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        user.setRoles("ROLE_USER");

        userRepository.save(user);
    }

    public List<PlaylistDTO> getUserPlaylists(String username) throws UserNotFoundException {
        UserEntity user = userRepository.findByUserName(username)
                .orElseThrow(() -> UserNotFoundException.createWith(username));

        List<PlaylistEntity> playlists = user.getPlaylists();

        return playlists.stream()
                .map(playlistMapper::entityToDTO)
                .collect(Collectors.toList());
    }

    public UserProfileDTO getUserProfile(String username) throws UserNotFoundException {
        UserEntity user = userRepository.findByUserName(username)
                .orElseThrow(() -> UserNotFoundException.createWith(username));

        return userMapper.entityToUserProfileDTO(user);
    }

    public void deleteAccount(String username) throws UserNotFoundException {
        UserEntity user = userRepository.findByUserName(username)
                .orElseThrow(() -> UserNotFoundException.createWith(username));

        userRepository.delete(user);
    }

    public void deleteUserPlaylist(String username, Long playlistId)
            throws UserNotFoundException, PlaylistNotFoundException {
        UserEntity user = userRepository.findByUserName(username)
                .orElseThrow(() -> UserNotFoundException.createWith(username));

        if (user.getPlaylists().stream().noneMatch(playlist -> playlist.getId().equals(playlistId))) {
            throw PlaylistNotFoundException.createWithId(playlistId);
        }

        PlaylistEntity playlist = playlistRepository.getReferenceById(playlistId);
        playlist.setOwner(null);

        userRepository.save(user);
        playlistRepository.save(playlist);
    }

    public String getUserPlaylistsStatistics(String username) throws UserNotFoundException, PlaylistNotFoundException {
        UserEntity user = userRepository.findByUserName(username)
                .orElseThrow(() -> UserNotFoundException.createWith(username));

        List<PlaylistEntity> playlists = user.getPlaylists();

        if (playlists.isEmpty()) {
            throw PlaylistNotFoundException.createWithUsername(username);
        }

        List<String> allGenres = playlists.stream()
                .flatMap(playlist -> playlist.getSongs().stream())
                .map(SongEntity::getGenre)
                .toList();

        Map<String, Long> genreCounts = allGenres.stream()
                .collect(Collectors.groupingBy(String::toLowerCase, Collectors.counting()));

        Map.Entry<String, Long> entryWithMaxCount = Collections.max(genreCounts.entrySet(),
                Map.Entry.comparingByValue());

        String topGenre = entryWithMaxCount.getKey();

        user.setTopGenre(topGenre);

        return topGenre;
    }

    public void savePlaylist(String username, String playlistName)
            throws UserNotFoundException, PlaylistNotFoundException {
        PlaylistEntity playlist = playlistRepository.findPlaylistByName(playlistName)
                .orElseThrow(() -> PlaylistNotFoundException.createWithName(playlistName));

        UserEntity user = userRepository.findByUserName(username)
                .orElseThrow(() -> UserNotFoundException.createWith(username));

        playlist.setOwner(user);
        playlistRepository.save(playlist);

        List<PlaylistEntity> playlists = new ArrayList<>();

        playlists.add(playlist);

        user.setPlaylists(playlists);
        userRepository.save(user);
    }
}

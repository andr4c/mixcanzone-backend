package com.demo.mixcanzonebackend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.util.List;

import com.demo.mixcanzonebackend.entity.PlaylistEntity;

@Data
public class UserDTO {
    private Integer id;
    private String userName;
    private String firstName;
    private String lastName;

    @Email(regexp = "[a-z0-9._%+-]+@[a-z0-9.-]+\\.[a-z]{2,3}", flags = Pattern.Flag.CASE_INSENSITIVE, message = "Enter valid email")
    private String email;

    private String password;
    private List<PlaylistEntity> playlists;
    private String topGenre;
    private String roles;
}

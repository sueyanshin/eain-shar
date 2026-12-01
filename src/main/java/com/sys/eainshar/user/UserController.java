package com.sys.eainshar.user;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

//    @PostMapping
//    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody UserRequestDTO user){
//        return ResponseEntity.ok(userService.createUser(user));
//    }

}

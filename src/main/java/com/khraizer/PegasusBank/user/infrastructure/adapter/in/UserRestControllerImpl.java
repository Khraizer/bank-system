package com.khraizer.PegasusBank.user.infrastructure.adapter.in;

import com.khraizer.PegasusBank.user.application.dto.UserRequestDto;
import com.khraizer.PegasusBank.user.application.dto.UserResponseDto;
import com.khraizer.PegasusBank.user.application.handler.input.UserHandler;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@AllArgsConstructor
public class UserRestControllerImpl implements UserRestController{

    private final UserHandler handler;

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody UserRequestDto dto){
        handler.save(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<UserResponseDto> search(@RequestParam String userId){
        UserResponseDto dto = handler.get(userId).get();
        return ResponseEntity.status(HttpStatus.OK).body(dto);
    }
}

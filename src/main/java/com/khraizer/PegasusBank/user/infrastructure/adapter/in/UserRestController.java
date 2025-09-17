package com.khraizer.PegasusBank.user.infrastructure.adapter.in;

import com.khraizer.PegasusBank.user.application.dto.UserRequestDto;
import com.khraizer.PegasusBank.user.application.dto.UserResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

public interface UserRestController {
    ResponseEntity<Void> create(@RequestBody UserRequestDto dto);
    ResponseEntity<UserResponseDto> search(@RequestParam String userId);
}

package com.marcilio.authapi.config.advace;

import com.marcilio.authapi.config.exceptions.UnauthorizadException;
import com.marcilio.authapi.dto.reponse.ErrorDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ControlerAdvace {

    @ExceptionHandler(UnauthorizadException.class)
    public ResponseEntity<ErrorDto> unauthorizad(UnauthorizadException ex) {
        ErrorDto errorDto = new ErrorDto();
        errorDto.setMensage(ex.getMessage());
        return ResponseEntity.status(403).body(errorDto);
    }
}

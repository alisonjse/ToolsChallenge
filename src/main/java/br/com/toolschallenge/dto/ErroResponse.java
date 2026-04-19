package br.com.toolschallenge.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ErroResponse {
    private String error;
    private String timestamp;
    private int status;

    public ErroResponse(String error, int status) {
        this.error = error;
        this.timestamp = LocalDateTime.now().toString();
        this.status = status;
    }
}


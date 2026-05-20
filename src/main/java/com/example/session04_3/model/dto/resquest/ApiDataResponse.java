package com.example.session04_3.model.dto.resquest;

import lombok.*;
import org.springframework.http.HttpStatus;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Data@Builder
public class ApiDataResponse <T>{
    private  boolean success;
    private String message;
    private T data;
    private HttpStatus status;
}

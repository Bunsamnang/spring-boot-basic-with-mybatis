package com.example.mybatis.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.springframework.format.annotation.NumberFormat;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserRequest {

    @NotBlank(message = "Name should not be blank")
    private String fullName;

    @NotBlank(message = "Address should not be blank")
    private String address;

    @NumberFormat
    private Long salary;

    @NumberFormat
    private Integer age;
}

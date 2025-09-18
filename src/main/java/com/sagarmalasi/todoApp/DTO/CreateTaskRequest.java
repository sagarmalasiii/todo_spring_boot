package com.sagarmalasi.todoApp.DTO;


import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
public class CreateTaskRequest {

    @NotBlank(message = "The name of task must not be blank")
    private String name;

    @NotBlank(message = "Please enter description")
    private String description;

}

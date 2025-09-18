package com.sagarmalasi.todoApp.DTO;

import com.sagarmalasi.todoApp.entity.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EditTaskRequest {

    private String name;
    private String description;


}

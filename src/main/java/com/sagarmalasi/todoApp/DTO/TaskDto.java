package com.sagarmalasi.todoApp.DTO;

import com.sagarmalasi.todoApp.entity.Status;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import lombok.NoArgsConstructor;



@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor

public class TaskDto {
    private Long id;
    private String name;
    private String description;
    private Status status;
}

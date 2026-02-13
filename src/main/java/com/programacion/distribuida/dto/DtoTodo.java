package com.programacion.distribuida.dto;

import lombok.*;

@Getter
@Setter

@Builder

@AllArgsConstructor
@NoArgsConstructor
public class DtoTodo {

    private Integer id;

    private Integer userId;

    private String username;;

    private String title;

    private Boolean completed;
}

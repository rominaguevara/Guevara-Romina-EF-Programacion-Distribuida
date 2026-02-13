package com.programacion.distribuida.dto;

import lombok.*;

@Data
@Builder

@NoArgsConstructor
@AllArgsConstructor
public class DtoUser {

    Integer id;

    String name;

    String username;
}

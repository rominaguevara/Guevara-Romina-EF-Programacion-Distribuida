package com.programacion.distribuida.db;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "todos")

@Getter
@Setter
public class Todo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name="user_id")
    private Integer userId = 1;
    @Column(length = 128)
    private String title;
    private Boolean completed;
}

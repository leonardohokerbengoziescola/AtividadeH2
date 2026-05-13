package com.atividadeH2.Hoker.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "gamers")
@NoArgsConstructor
@AllArgsConstructor


public class Gamer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nickname;
    private String email;
    private String JogoFavorito;
    private Integer nivel;
}

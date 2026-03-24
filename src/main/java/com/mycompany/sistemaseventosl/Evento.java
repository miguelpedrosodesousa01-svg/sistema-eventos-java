/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaseventosl;

/**
 *
 * @author migue
 */
import java.time.LocalDateTime;
public class Evento {
    public String nome;
    String endereco;
    String categoria;
    LocalDateTime horario;
    String descricao;

    public Evento(String nome, String endereco, String categoria, LocalDateTime horario, String descricao) {
        this.nome = nome;
        this.endereco = endereco;
        this.categoria = categoria;
        this.horario = horario;
        this.descricao = descricao;
    }
    @Override
    public String toString() {
        return nome + " | " + categoria + " | " + horario + " | " + endereco;
    }
}
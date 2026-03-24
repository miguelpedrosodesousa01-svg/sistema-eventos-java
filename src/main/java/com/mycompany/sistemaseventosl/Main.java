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
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Sistemaseventosl sistema = new Sistemaseventosl();

        sistema.carregarEventos();

        System.out.println("Digite seu nome:");
        String nome = sc.nextLine();

        System.out.println("Digite seu email:");
        String email = sc.nextLine();

        System.out.println("Digite sua idade:");
        int idade = sc.nextInt();
        sc.nextLine();

        Usuario user = new Usuario(nome, email, idade);

        int opcao;

        do {
            System.out.println("\n1 - Cadastrar evento");
            System.out.println("2 - Listar eventos");
            System.out.println("3 - Participar de evento");
            System.out.println("4 - Ver eventos confirmados");
            System.out.println("0 - Sair");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> {
                    System.out.println("Nome:");
                    String n = sc.nextLine();

                    System.out.println("Endereço:");
                    String end = sc.nextLine();

                    System.out.println("Categoria:");
                    String cat = sc.nextLine();

                    System.out.println("Descrição:");
                    String desc = sc.nextLine();

                    LocalDateTime horario = LocalDateTime.now().plusDays(1);

                    Evento evento = new Evento(n, end, cat, horario, desc);
                    sistema.cadastrarEvento(evento);
                }

                case 2 -> sistema.listarEventos();

                case 3 -> {
                    sistema.listarEventos();
                    System.out.println("Escolha o índice:");
                    int i = sc.nextInt();
                    user.confirmarEvento(sistema.eventos.get(i));
                }

                case 4 -> {
                    for (Evento e : user.eventosConfirmados) {
                        System.out.println(e);
                    }
                }
            }

        } while (opcao != 0);
    }
}
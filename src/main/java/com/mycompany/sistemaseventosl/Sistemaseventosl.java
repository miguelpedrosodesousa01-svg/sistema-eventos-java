/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistemaseventosl;

/**
 *
 * @author migue
 */
import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class Sistemaseventosl {
   public ArrayList<Evento> eventos = new ArrayList<>();

    public void cadastrarEvento(Evento evento) {
        eventos.add(evento);
        salvarEventos();
    }

    public void listarEventos() {
        for (Evento e : eventos) {
            System.out.println(e);
        }
    }

    public void salvarEventos() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("events.data"))) {
            for (Evento e : eventos) {
                writer.write(e.nome + ";" + e.endereco + ";" + e.categoria + ";" + e.horario + ";" + e.descricao);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar.");
        }
    }

     void carregarEventos() {
        try (BufferedReader reader = new BufferedReader(new FileReader("events.data"))) {
            
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] dados = linha.split(";");
                Evento evento = new Evento(
                        dados[0],
                        dados[1],
                        dados[2],
                        LocalDateTime.parse(dados[3]),
                        dados[4]
                );
                eventos.add(evento);
            }
        } catch (IOException e) {
            System.out.println("Nenhum evento carregado.");
        }
    }
}

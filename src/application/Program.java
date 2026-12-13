package application;

import entities.Questao;

import java.util.ArrayList;
import java.util.List;

public class Program {
    public static void main(String[] args) {
        String materia = "Programação";
        String enunciado = "Qual destas é uma linguagem orientada a objetos?";

        List<String> alternativas = new ArrayList<>();

        alternativas.add("A) HTML");
        alternativas.add("B) Java");
        alternativas.add("C) CSS");
        alternativas.add("D) SQL");

        char respostaCorreta = 'B';

        Questao questao = new Questao(materia, enunciado, alternativas, respostaCorreta);

        System.out.println("[" + questao.getMateria() + "] " + questao.getEnunciado());
        for (String alternativa : questao.getAlternativas()) {
            System.out.println(alternativa);
        }
        System.out.println("Resposta B: " + questao.estaCorreta('B'));
        System.out.println("Resposta C: " + questao.estaCorreta('C'));
    }
}

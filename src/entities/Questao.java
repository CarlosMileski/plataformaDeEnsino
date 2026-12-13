package entities;

import java.util.List;

public class Questao {
    private String materia;
    private String enunciado;
    private char respostaCorreta;

    private List<String> alternativas;

    public Questao(String materia, String enunciado, List<String> alternativas, char respostaCorreta) {
        this.materia = materia;
        this.enunciado = enunciado;
        this.alternativas = alternativas;
        this.respostaCorreta = respostaCorreta;
    }

    public List<String> getAlternativas() {
        return alternativas;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public void setEnunciado(String enunciado) {
        this.enunciado = enunciado;
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    public char getRespostaCorreta() {
        return respostaCorreta;
    }

    public void setRespostaCorreta(char respostaCorreta) {
        this.respostaCorreta = respostaCorreta;
    }

    public boolean estaCorreta(char resposta) {
        return resposta == respostaCorreta;
    }
}

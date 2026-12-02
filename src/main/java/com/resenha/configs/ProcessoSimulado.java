package com.resenha.configs;

public class ProcessoSimulado {
    private Processo p;
    private int restante;
    private int inicio = -1;
    private int fim = -1;

    public ProcessoSimulado(Processo p) {
        this.p = p;
        this.restante = p.getTcpu();
    }

    public void setP(Processo p) {
        this.p = p;
    }

    public void setRestante(int restante) {
        this.restante = restante;
    }

    public void decrementarRestante() {
        this.restante--;
    }

    public void setInicio(int inicio) {
        this.inicio = inicio;
    }

    public void setFim(int fim) {
        this.fim = fim;
    }

    public Processo getP() {
        return p;
    }

    public int getRestante() {
        return restante;
    }

    public int getInicio() {
        return inicio;
    }

    public int getFim() {
        return fim;
    }
}
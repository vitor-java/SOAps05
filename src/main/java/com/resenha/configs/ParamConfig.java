package com.resenha.configs;

public class ParamConfig {
    private final int nProc;
    private final int quantum;
    private final int tTroca;

    public ParamConfig(int nProc, int quantum, int tTroca) {
        this.nProc = nProc;
        this.quantum = quantum;
        this.tTroca = tTroca;
    }

    public int getnProc() {
        return nProc;
    }

    public int getQuantum() {
        return quantum;
    }

    public int gettTroca() {
        return tTroca;
    }
}

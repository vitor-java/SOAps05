package com.resenha.configs;

import java.util.ArrayList;
import java.util.List;

public class OutputConfig {
    private int somaRetorno = 0;
    private int somaEspera = 0;
    private int somaResposta = 0;
    private int nProc = 0;
    private int numChaveamentos = 0;
    private int tempoChaveamentos = 0;
    private int tempoTotal = 0;

    private final List<String> timeLine = new ArrayList<>();

    public void addProcesso(int retorno, int espera, int resposta) {
        somaRetorno += retorno;
        somaEspera += espera;
        somaResposta += resposta;
        nProc++;
    }

    public double getTempoMedioRetorno() {
        return nProc == 0 ? 0 : (double) somaRetorno / nProc;
    }

    public double getTempoMedioEspera() {
        return nProc == 0 ? 0 : (double) somaEspera / nProc;
    }

    public double getTempoMedioResposta() {
        return nProc == 0 ? 0 : (double) somaResposta / nProc;
    }

    public int getNumChaveamentos() {
        return numChaveamentos;
    }
    public int getTempoChaveamentos() {
        return tempoChaveamentos;
    }

    public int getTempoTotal() {
        return tempoTotal;
    }

    public List<String> getTimeLine() {
        return timeLine;
    }

    public double getOverheadChavProc() {
        return tempoTotal == 0 ? 0 : (double) tempoChaveamentos / tempoTotal;
    }

    public void addNumChaveamentos(int i) {
        numChaveamentos += i;
    }

    public void addTempoChaveamentos(int i) {
        tempoChaveamentos += i;
    }

    public void setTempoTotal(int i) {
        tempoTotal = i;
    }

    public void addTimeline(String s) {
        timeLine.add(s);
    }

    // Linha do tempo compactada bonitinha
    public List<String> getIntervalos() {
        List<String> intervalos = new ArrayList<>();
        int ini = 0;  // tempo
        for (int i = 1; i <= timeLine.size(); i++) {
            if (i == timeLine.size() || !timeLine.get(i).equals(timeLine.get(ini))) {
                intervalos.add("[" + ini + "-" + i + "] " + timeLine.get(ini));
                ini = i;
            }
        }
        return intervalos;
    }
}
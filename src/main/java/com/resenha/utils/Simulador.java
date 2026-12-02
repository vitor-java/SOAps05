package com.resenha.utils;

import com.resenha.configs.OutputConfig;
import com.resenha.configs.ParamConfig;
import com.resenha.configs.Processo;
import com.resenha.configs.ProcessoSimulado;

import java.util.*;


// Simulação com "passos" de 1ms
public class Simulador {
    public enum Modo { ROUND_ROBIN, PRIORIDADE }

    private Comparator<ProcessoSimulado> porPrioridade() {
        return Comparator.<ProcessoSimulado>comparingInt(a -> a.getP().getPrio()).thenComparingInt(a -> a.getP().getID());
    }

    public OutputConfig simular(Collection<Processo> processos, ParamConfig config, Modo modo) {
        List<ProcessoSimulado> chegada = new ArrayList<>();

        for (Processo p : processos) {
            chegada.add(new ProcessoSimulado(p));
        }

        chegada.sort(Comparator.<ProcessoSimulado>comparingInt(a -> a.getP().getTch()).thenComparingInt(a -> a.getP().getID()));

        int n = chegada.size();
        int idx = 0;
        int tempoTotal = 0;
        int finalizados = 0;

        int quantum = config.getQuantum();
        int tTroca = config.gettTroca();

        List<ProcessoSimulado> prontos = new ArrayList<>(); // Fila FIFO. Prioridade -> os processos prontos pra rodar

        ProcessoSimulado atual = null;
        ProcessoSimulado pendente = null;

        int quantumRest = 0;
        int trocaRest = 0;
        int ultimo = -1; // ultimo = ID do último processo que usou a CPU. se for -1 significa CPU ociosa

        OutputConfig out = new OutputConfig();

        while (finalizados < n) {
            // chegadas. entram na fila antes de um processo preemptado voltar a ela
            while (idx < n && chegada.get(idx).getP().getTch() <= tempoTotal) prontos.add(chegada.get(idx++));

            // decisão de escalonamento. NÃO ocorre durante uma troca de contexto
            if (pendente == null) {
                if (modo == Modo.ROUND_ROBIN && atual != null && quantumRest == 0) {
                    if (!prontos.isEmpty()) { prontos.add(atual); atual = null; }
                    else quantumRest = quantum; // se não tiver ninguem: não faz troca nenhuma
                }
                if (modo == Modo.PRIORIDADE && atual != null && !prontos.isEmpty()) {
                    ProcessoSimulado melhor = Collections.min(prontos, porPrioridade());
                    if (melhor.getP().getPrio() < atual.getP().getPrio()) { // preempção só por prioridade estritamente maior
                        prontos.add(atual);
                        atual = null;
                    }
                }
                if (atual == null && !prontos.isEmpty()) {
                    ProcessoSimulado prox = (modo == Modo.ROUND_ROBIN) ? prontos.getFirst() : Collections.min(prontos, porPrioridade());
                    prontos.remove(prox);

                    if (ultimo != -1 && ultimo != prox.getP().getID()) { // troca de contexto
                        out.addNumChaveamentos(1);
                        out.addTempoChaveamentos(tTroca);

                        if (tTroca > 0) {
                            pendente = prox;
                            trocaRest = tTroca;
                        } else {
                            atual = prox;
                            quantumRest = quantum;
                        }
                    } else {
                        atual = prox;
                        quantumRest = quantum;
                    }
                }
            }

            if (pendente != null) {
                out.addTimeline("Escalonador");
                tempoTotal++;
                if (--trocaRest == 0) {
                    atual = pendente;
                    pendente = null;
                    quantumRest = quantum;
                }
            } else if (atual != null) {
                out.addTimeline("P" + atual.getP().getID());

                if (atual.getInicio() < 0) atual.setInicio(tempoTotal);

                ultimo = atual.getP().getID();
                atual.decrementarRestante();
                quantumRest--;
                tempoTotal++;

                if (atual.getRestante() == 0) { // acabou, trocou
                    atual.setFim(tempoTotal);
                    finalizados++;
                    atual = null;
                }

            } else {
                out.addTimeline("Ociosa");
                ultimo = -1;
                tempoTotal++;
            }
        }

        out.setTempoTotal(tempoTotal);

        for (ProcessoSimulado c : chegada) {
            int retorno = c.getFim() - c.getP().getTch();
            out.addProcesso(retorno, retorno - c.getP().getTcpu(), c.getInicio() - c.getP().getTch());
        }

        return out;
    }
}
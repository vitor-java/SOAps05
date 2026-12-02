package com.resenha.managers;

import com.resenha.configs.Processo;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class ProcessManager {
    private final Map<Integer, Processo> processos;

    public ProcessManager() {
        processos = new HashMap<>();
    }

    public void add(Processo processo) {
        processos.put(processo.getID(), processo);
    }

    public Processo get(int ID) {
        return processos.get(ID);
    }

    public Collection<Processo> getAll() {
        return processos.values();
    }

}

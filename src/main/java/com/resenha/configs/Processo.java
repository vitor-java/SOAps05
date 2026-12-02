package com.resenha.configs;

public class Processo {
    private final int ID, Tch, Prio, Tcpu;

    public Processo(int ID, int Tch, int Prio, int Tcpu) {
        this.ID = ID;
        this.Tch = Tch;
        this.Prio = Prio;
        this.Tcpu = Tcpu;
    }

    public int getID() {
        return ID;
    }

    public int getTch() {
        return Tch;
    }

    public int getPrio() {
        return Prio;
    }

    public int getTcpu() {
        return Tcpu;
    }
}

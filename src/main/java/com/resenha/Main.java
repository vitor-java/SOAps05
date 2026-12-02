package com.resenha;

import com.resenha.configs.OutputConfig;
import com.resenha.configs.ParamConfig;
import com.resenha.configs.Processo;
import com.resenha.managers.ProcessManager;
import com.resenha.utils.Simulador;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Locale;

public class Main {
    private static ProcessManager processManager;
    private static ParamConfig paramConfig;
    private static List<String> linhas;

    private static ParamConfig readParamConfig() {
        // le a primeira linha do arquivo

        String[] p = linhas.getFirst().trim().split("\\s*,\\s*");

        return new ParamConfig(Integer.parseInt(p[0]), Integer.parseInt(p[1]), Integer.parseInt(p[2]));

        // retorna a configuracao
    }

    private static Processo readProcesso(int i) {
        // le a linha especificada do arquivo

        String[] p = linhas.get(i).trim().split("\\s*,\\s*");

        return new Processo(Integer.parseInt(p[0]), Integer.parseInt(p[1]),
                Integer.parseInt(p[2]), Integer.parseInt(p[3]));
        // retorna o processo
    }

    private static void saveOutput(PrintWriter w, OutputConfig c, String name) {
        w.println("==== " + name + " ====");

        w.printf(Locale.US, "Tempo médio de retorno: %.2f%n", c.getTempoMedioRetorno());

        w.printf(Locale.US, "Tempo médio de espera na fila de prontos: %.2f%n", c.getTempoMedioEspera());

        w.printf(Locale.US, "Tempo médio até o primeiro acesso à CPU: %.2f%n", c.getTempoMedioResposta());

        w.println("Número de chaveamentos: " + c.getNumChaveamentos());

        w.printf(Locale.US, "Overhead de chaveamento: %.4f (%.2f%%) [%d / %d]%n",
                c.getOverheadChavProc(), c.getOverheadChavProc() * 100, c.getTempoChaveamentos(), c.getTempoTotal());

        w.println("Tempo total de execução: " + c.getTempoTotal());

        w.println("Linha do tempo da CPU:");

        for (String s : c.getIntervalos()) {
            w.println("  " + s);
        }

        w.println();
    }

    public static void main(String[] args) throws IOException {
        String entrada = args.length > 0 ? args[0] : "EntradaProcessos.txt"; // se tiver nos argumentos le. Se nao, pega um por padrao
        String saida = args.length > 1 ? args[1] : "SaidaProcessos.txt"; // mesma coisa ^

        linhas = Files.readAllLines(Paths.get(entrada));

        processManager = new ProcessManager();

        paramConfig = readParamConfig(); // le a configuracao

        for (int i = 1; i <= paramConfig.getnProc(); i++) {
            processManager.add(readProcesso(i)); // le os processos das linhas 2 até (nProc + 1). As legendas finais são ignoradas;
        }

        Simulador simulador = new Simulador();

        OutputConfig roundrobin = simulador.simular(processManager.getAll(), paramConfig, Simulador.Modo.ROUND_ROBIN);

        OutputConfig prio = simulador.simular(processManager.getAll(), paramConfig, Simulador.Modo.PRIORIDADE);

        try (PrintWriter w = new PrintWriter(saida, "UTF-8")) { // salva os outputs
            saveOutput(w, roundrobin, "Round Robin | c/ quantum : " + paramConfig.getQuantum());
            saveOutput(w, prio, "Prioridade Preemptiva");
        }

        System.out.println("Saída gerada em " + saida);
    }
}
package service;

import model.*;
import java.io.*;
import java.util.*;

public class ModuloBonus {

    public static int executar(String caminhoArquivo) {
        Map<String, Departamento> departamentos = new HashMap<>();
        String departamentoAtual = null;

        try (BufferedReader br = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linha;
            String nome = null, cargo = null;
            double venda = 0, salario = 0;

            while ((linha = br.readLine()) != null) {
                String[] partes = linha.split(" ", 2);
                if (partes.length < 2) continue;

                String chave = partes[0];
                String valor = partes[1].trim();

                switch (chave) {
                    case "Departamento":
                        departamentoAtual = valor;
                        break;

                    case "Codigo":
                        if (departamentoAtual != null && !departamentos.containsKey(departamentoAtual)) {
                            departamentos.put(departamentoAtual, new Departamento(departamentoAtual, valor));
                        }
                        break;

                    case "Nome":
                        nome = valor;
                        break;

                    case "Cargo":
                        cargo = valor;
                        break;

                    case "Venda":
                        venda = Double.parseDouble(valor);
                        break;

                    case "Salario":
                        salario = Double.parseDouble(valor);

                        if (departamentoAtual == null || nome == null || cargo == null) break;

                        Funcionario f;
                        if (cargo.equalsIgnoreCase("Vendedor")) {
                            f = new Vendedor(nome, departamentoAtual, salario, venda);
                        } else {
                            f = new Gerente(nome, departamentoAtual, salario);
                        }

                        Departamento dep = departamentos.get(departamentoAtual);
                        if (dep != null) dep.adicionarFuncionario(f);

                        nome = cargo = null;
                        venda = salario = 0;
                        break;
                }
            }

            if (departamentos.isEmpty()) return 1;

            boolean temFuncionario = departamentos.values().stream()
                    .anyMatch(d -> !d.getFuncionarios().isEmpty());
            if (!temFuncionario) return 1;

            Departamento maior = Collections.max(
                    departamentos.values(),
                    Comparator.comparingDouble(Departamento::getTotalVendas)
            );

            maior.aplicarBonus();

            System.out.println("Departamento com maior venda: " + maior.getNome());
            for (Funcionario f : maior.getFuncionarios()) {
                System.out.println(f.getCargo() + " " + f.getNome() + " - Salário final: R$ " + f.getSalario());
            }

            return 0;

        } catch (Exception e) {
            e.printStackTrace();
            return 1;
        }
    }
}

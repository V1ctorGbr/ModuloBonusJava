package model;

import java.util.ArrayList;
import java.util.List;

public class Departamento {
    private String nome;
    private String codigo;
    private List<Funcionario> funcionarios = new ArrayList<>();

    public Departamento(String nome, String codigo) {
        this.nome = nome;
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public void adicionarFuncionario(Funcionario f) {
        funcionarios.add(f);
    }

    public List<Funcionario> getFuncionarios() {
        return funcionarios;
    }

    public double getTotalVendas() {
        double total = 0;
        for (Funcionario f : funcionarios) {
            total += f.getVendaTotal();
        }
        return total;
    }

public void aplicarBonus() {
    for (Funcionario f : funcionarios) {
        if (f instanceof Vendedor && f.getSalario() <= 15000) {
            f.setSalario(f.getSalario() + 2000);
        }
    }
}


}

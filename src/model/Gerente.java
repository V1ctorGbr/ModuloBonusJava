package model;

public class Gerente extends Funcionario {
    public Gerente(String nome, String departamento, double salario) {
        super(nome, departamento, "Gerente", salario);
    }

    @Override
    public double getVendaTotal() {
        return 0;
    }
}

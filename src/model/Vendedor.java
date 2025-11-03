package model;

public class Vendedor extends Funcionario {
    private double venda;

    public Vendedor(String nome, String departamento, double salario, double venda) {
        super(nome, departamento, "Vendedor", salario);
        this.venda = venda;
    }

    @Override
    public double getVendaTotal() {
        return venda;
    }
}

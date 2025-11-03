package model;

public abstract class Funcionario {
    protected String nome;
    protected String departamento;
    protected String cargo;
    protected double salario;

    public Funcionario(String nome, String departamento, String cargo, double salario) {
        this.nome = nome;
        this.departamento = departamento;
        this.cargo = cargo;
        this.salario = salario;
    }

    public abstract double getVendaTotal();

    public String getNome() {
        return nome;
    }

    public String getDepartamento() {
        return departamento;
    }

    public String getCargo() {
        return cargo;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
    
}

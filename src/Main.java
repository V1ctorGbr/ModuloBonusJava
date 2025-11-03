import service.ModuloBonus;

public class Main {
    public static void main(String[] args) {
        int resultado = ModuloBonus.executar("entrada.txt");
        System.out.println("Código de retorno: " + resultado);
    }
}

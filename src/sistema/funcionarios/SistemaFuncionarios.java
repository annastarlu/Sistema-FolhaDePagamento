/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistema.funcionarios;

/**
 *
 * @author annal
 */
public class SistemaFuncionarios {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Funcionario f1 = new Funcionario("111.111.111-11", "João", 3000.0);
        Gerente g1 = new Gerente("222.222.222-22", "Maria", 8000.0, "Vendas");
        Vendedor v1 = new Vendedor("333.333.333-33", "Carlos", 2500.0, 1000.0);

        System.out.println(f1.imprimir());
        System.out.println("---------------------------");
        System.out.println(g1.imprimir());
        System.out.println("---------------------------");
        System.out.println(v1.imprimir());
    }
    
}

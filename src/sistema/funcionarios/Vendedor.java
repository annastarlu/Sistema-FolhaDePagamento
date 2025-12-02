/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema.funcionarios;

/**
 *
 * @author annal
 */
public class Vendedor extends Funcionario {
    private double comissao;
    
    public Vendedor(String  cpf, String nome, double salario, double comissao){
        super(cpf,nome,salario);
        this.comissao=comissao;
    }
    
 //get set - COMISSAO
    public double getComissao(){
        return comissao;
    }
    
    public void setComissao(double comissao){
        this.comissao=comissao;
    }
     @Override
    public double calcularSalLiq(double imposto) {
        // salário líquido = salário + comissão - imposto
        return getSalario() + comissao - imposto;
    }

    @Override
    public String imprimir() {
        double imposto = calcularImposto();
        double salarioLiquido = calcularSalLiq(imposto);

        return "VENDEDOR\n" +
               "CPF: " + getCpf() + "\n" +
               "Nome: " + getNome() + "\n" +
               String.format("Salário base: %.2f\n", getSalario()) +
               String.format("Comissão: %.2f\n", comissao) +
               String.format("Imposto: %.2f\n", imposto) +
               String.format("Salário líquido: %.2f\n", salarioLiquido);
    }
}

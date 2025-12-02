/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema.funcionarios;

/**
 *
 * @author annal
 */
public class Gerente extends Funcionario {
    private String area; //area do funcionario

    // chama o construtor da classe mãe e completa com o da area
    public Gerente(String cpf, String nome, double salario, String area) {
        super(cpf, nome, salario); 
        this.area = area;
    } 

//get set - AREA 
    public String getArea() {
    return area;
}

    public void setArea(String area) {
    this.area = area;
}
    
    // Imposto de 20% para gerente
    @Override
    public double calcularImposto() {
        return getSalario() * 0.20;
    }

    @Override
    public String imprimir() {
        double imposto = calcularImposto();
        double salarioLiquido = calcularSalLiq(imposto);

        return "GERENTE\n" +
               "Área: " + area + "\n" +
               "CPF: " + getCpf() + "\n" +
               "Nome: " + getNome() + "\n" +
               String.format("Salário bruto: %.2f\n", getSalario()) +
               String.format("Imposto: %.2f\n", imposto) +
               String.format("Salário líquido: %.2f\n", salarioLiquido);
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema.funcionarios;

/**
 *
 * @author annal
 */
public class Funcionario {
    private String cpf;
    private String nome;
    private double salario;
    
    //construtor
   public Funcionario(String cpf, String nome, double salario){
    this.cpf=cpf;
    this.nome=nome;
    this.salario=salario;
}
   //get set - CPF
   public String getCpf(){
       return cpf;
   }
   public void setCpf(String nome){
       this.cpf=cpf;
   }
   
   //get set - NOME
   public String getNome(){
       return nome;
   }
   public void setNome(String nome){
       this.nome=nome;
   }
   
   //get set - SALARIO
   public double getSalario(){
       return salario;
   }
   public void setSalario(double salario){
       this.salario=salario;
   }
   
       // 10% para qualquer funcionário "normal" (inclui Vendedor)
    public double calcularImposto() {
        return salario * 0.10;
    }

    public double calcularSalLiq(double imposto) {
        return salario - imposto;
    }

    // imprimir() retorna uma String com os dados
    public String imprimir() {
        double imposto = calcularImposto();
        double salarioLiquido = calcularSalLiq(imposto);

        return "FUNCIONÁRIO\n" +
               "CPF: " + cpf + "\n" +
               "Nome: " + nome + "\n" +
               String.format("Salário bruto: %.2f\n", salario) +
               String.format("Imposto: %.2f\n", imposto) +
               String.format("Salário líquido: %.2f\n", salarioLiquido);
    }
}

package Exercicios.testeFuncionario;

public class Funcionario {

    // DECLARAÇÃO DE ATRIBUTOS DA CLASSE
    public String nome;
    public double salarioBase;

    // MÉTODOS ACESSORES - GET E SET
    // Como nossos atributos são de visibilidade pública, não temos métodos acessores.

    // DEFINIÇÃO DOS MÉTODOS DA CLASSE

    // Método sem retorno e sem argumento
    public void dobrarSalario() {
        this.salarioBase = this.salarioBase * 2;
    } // Fecha o método dobrarSalario

    // Método com retorno, mas sem argumento
    public double calcularFerias() {
        // Salário acrescido de um terço do salário
        return this.salarioBase * 1.33;
    } // Fecha o método calcularFerias

    // Método sem retorno, mas com argumento
    public void descontarAdiantamento(valor:double) {
        this.salarioBase = this.salarioBase - valor;
    } // Fecha o método descontarAdiantamento

    // Método com retorno e com argumento
    public double calcularHorasExtras(double totaldeHoras) {
        // Horas extras de 100% apenas, que valem o dobro da hora normal.
        return this.salarioBase / 220 * 2 * totalDeHoras;
    } // Fecha o método calcularHorasExtras

} // Fecha a classe Funcionario

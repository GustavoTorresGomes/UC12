package Exercicios.testeFuncionario;

public class Main {
    
    public static void main(String[] args) {

        // Instanciando o objeto
        Funcionario f1 = new Funcionario();

        // Definindo os atributos
        f1.nome = "Carla";
        f1.salarioBase = 2500.00;

        // Invocando o método sem retorno e sem argumento
        f1.dobrarSalario();

        // Invocando o método sem retorno, mas com argumento
        f1.descontarAdiantamento(350);

        // Invocando o método com retorno, mas sem argumento
        // Criamos a variável "ferias" para receber o retorno do método.
        double ferias = f1.calcularFerias();

        // Invocando o método com retorno e com argumento
        double horasExtras = f1.calcularHorasExtras(15);


    }
    
}

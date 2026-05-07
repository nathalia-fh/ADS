package Exemplo1;
import java.util.*;
public class Programa {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        // --- Testando classes, atributos e metodos
        // --- Primeira conta
        Conta c1 = new Conta();
        c1.cliente = "Jão";
        c1.numero = 12345;
        c1.saldo = 1000.0;
        c1.limite = 500.0;
        c1.cpf = 12345678;
        c1.tipoConta = "Gold";

        System.out.println("Seu saldo atual é: "+ c1.saldo +"\nDigite a quantidade para sacar: ");
        Double quantidadeSacar = entrada.nextDouble();
        Boolean checarSaque = c1.sacar(quantidadeSacar);
        if(checarSaque){
            System.out.println("Saque feito com sucesso!\n");
        }else{
            System.out.println("Saldo insuficiente para o saque!\n");
        }

        System.out.println("Conta 1:\nCliente: " + c1.cliente);
        System.out.println("Número: " + c1.numero);
        System.out.println("Saldo: " + c1.saldo);
        System.out.println("Limite: " + c1.limite);
        System.out.println("CPF: " + c1.cpf);
        System.out.println("Tipo da conta: " + c1.tipoConta);

        System.out.println("");
        
        // --- Segunda conta
        Conta c2 = new Conta();
        c2.cliente = "Maria"; 
        c2.numero = 54321;
        c2.saldo = 2000.0;
        c2.limite = 1000.0;
        c2.cpf = 87654321;
        c2.tipoConta = "Black";

        System.out.println("Seu saldo atual é: "+ c2.saldo +"\nDigite a quantidade para depositar: ");
        Double quantidadeDepositar = entrada.nextDouble();
        Boolean checarDeposito = c2.depositar(quantidadeDepositar);

        if(checarDeposito){
            System.out.println("Deposito feito com sucesso!\n");
        }else{
            System.out.println("Nâo é possivel depositar quantia negativa!\n");
        }

        System.out.println("Conta 2:\nCliente: " + c2.cliente);
        System.out.println("Número: " + c2.numero);
        System.out.println("Saldo: " + c2.saldo);
        System.out.println("Limite: " + c2.limite);
        System.out.println("CPF: " + c2.cpf);
        System.out.println("Tipo da conta: " + c2.tipoConta);

        // --- Testando se as contas são iguais quando comparo elas
        Conta c3 = new Conta();
        c3.cliente = "Duke";
        c3.saldo = 227.0;

        Conta c4 = new Conta();
        c4.cliente = "Duke";
        c4.saldo = 227.0;

        if(c3 == c4){
            System.out.println("Contas iguais");
        }

        // --- Testando o metodo transfere
        System.out.println("Saldo 1: " + c1.saldo);
        System.out.println("Saldo 2: " + c2.saldo);
        c1.transfere(c2,500.0);
        System.out.println("Saldo 1: " + c1.saldo);
        System.out.println("Saldo 2: " + c2.saldo);

        // --- Testando o metodo transfereMetodo
        System.out.println("Saldo 1: " + c1.saldo);
        System.out.println("Saldo 2: " + c2.saldo);
        c1.transfereMetodo(c2,500.0);
        System.out.println("Saldo 1: " + c1.saldo);
        System.out.println("Saldo 2: " + c2.saldo);

        entrada.close();
    }
}


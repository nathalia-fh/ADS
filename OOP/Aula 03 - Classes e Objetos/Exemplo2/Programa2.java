package Exemplo2;

public class Programa2 {
    public static void main(String[] args){
        // --- Testando classes dentro de outras classes
        Conta c1 = new Conta();
        Conta c2 = new Conta();
        Cliente t1 = new Cliente();
        Cliente t2 = new Cliente();

        c1.titular = t1;
        c1.titular.nome = "Chewbacca";
        c1.titular.sobrenome = "Wookie";
        c1.titular.cpf = "123.456.789-00";
        c1.numero = 1234;
        c1.saldo = 1000.00;

        c2.titular = t2;
        c2.titular.nome = "Han";
        c2.titular.sobrenome = "Solo";
        c2.titular.cpf = "987.654.321-00";
        c2.numero = 5678;
        c2.saldo = 2000.00;

        System.out.println("Nome do cliente: " + c1.titular.nome);
        System.out.println("Sobrenome do cliente: " + c1.titular.sobrenome);
        System.out.println("CPF do cliente: " + c1.titular.cpf);
        System.out.println("Número da conta: " + c1.numero);
        System.out.println("Saldo da conta: " + c1.saldo);

        System.out.println("Nome do cliente: " + c2.titular.nome);
        System.out.println("Sobrenome do cliente: " + c2.titular.sobrenome);
        System.out.println("CPF do cliente: " + c2.titular.cpf);
        System.out.println("Número da conta: " + c2.numero);
        System.out.println("Saldo da conta: " + c2.saldo);

        // --- Teste de transferencia
        // c1.transfereMetodo(c2, 500.00);
        // System.out.println("Saldo da conta c1: " + c1.saldo);
        // System.out.println("Saldo da conta c2: " + c2.saldo);
    }
}

package Exemplo2;

public class Conta {
    int numero;
    double saldo;
    Cliente titular;

    boolean sacar(Double quantidade){
        if(this.saldo >= quantidade){
            this.saldo -= quantidade;
            return true;
        }else{
            return false;
        }
    }

    boolean depositar(Double quantidade){
        if(quantidade>0){
            this.saldo += quantidade;
            return true;
        }else{
            return false;
        }
    }
    boolean transfereMetodo(Conta destino, double valor){
        boolean retirou = this.sacar(valor);
        if(retirou){
            destino.depositar(valor);
            return true;
        }else{
            return false;
        }
    }
}

package Exemplo1;
public class Conta {
        int numero;
        String cliente;
        Double saldo;
        Double limite;
        int cpf;
        String tipoConta;
        
        // void sacar(Double quantidade){
        //     this.saldo -= quantidade;
        // }
        
        boolean sacar(Double quantidade){
            if(this.saldo >= quantidade){
                this.saldo -= quantidade;
                return true;
            }else{
                return false;
            }
        }
        
        // void depositar(Double quantidade){
        //     this.saldo += quantidade;
        // }
        
        boolean depositar(Double quantidade){
            if(quantidade>0){
                this.saldo += quantidade;
                return true;
            }else{
                return false;
            }
        }

        void transfere (Conta destino, double valor){
            if (valor > this.saldo){
                System.out.println("ERRO: Você não tem saldo disponivel!");
            }else{
            this.saldo = this.saldo - valor;
            destino.saldo = destino.saldo + valor;               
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
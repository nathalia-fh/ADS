public class Exercicio4 {
    public static void main(String[] args){
        System.out.println("Exercicio 4: ");
        int capacidade = 0;
        while(capacidade <= 100){
            System.out.print("Carregando: " + capacidade+"\n");
            capacidade += 5;
        };
        System.out.println("Caminhão carregado!");
    };
};
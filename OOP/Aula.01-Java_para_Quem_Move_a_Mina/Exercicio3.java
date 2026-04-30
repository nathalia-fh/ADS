public class Exercicio3 {
    public static void main(String[] args){
        System.out.println("Exercicio 3: ");
        int status = 2;
        switch(status){
            case 1:
                System.out.println("O equipamento esta desligado");
                break;
            case 2:
                System.out.println("O equipamento esta operando");
                break;
            case 3:
                System.out.println("O equipamento esta em manutenção");
                break;
            default:
                System.out.println("Status desconhecido");
        };
    };
};

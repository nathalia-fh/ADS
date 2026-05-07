import java.util.*;
public class Exercicio6 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        int anoAtual = 2026;
        int somaIdade = 0;

        for (int i = 0; i < 15;  ++i){
            System.out.println("Digite a identificação do caminhão " + (i + 1) + " (MOP-XXX): ");
            String identificacao = entrada.nextLine();

            System.out.println("Digite a marca do caminhão (Komatsu, Caterpillar ou XCMG)): ");
            String marca = entrada.nextLine();

            System.out.println("Digite o modelo do caminhão: ");
            String modelo = entrada.nextLine();

            System.out.println("Digite os kilometros rodados do caminhão: ");
            double kilometros = entrada.nextDouble();
            entrada.nextLine();

            System.out.println("Digite a capacidade de carga do caminhão: ");
            double capacidadeCarga = entrada.nextDouble();
            entrada.nextLine();

            System.out.println("Digite o ano de fabricação: ");
            int ano = entrada.nextInt();
            entrada.nextLine();

            int idade = (anoAtual - ano);
            somaIdade += idade;
            System.out.println("\nInformações do caminhão "+identificacao+":");
            System.out.println("Marca: "+marca);
            System.out.println("Modelo: "+modelo);
            System.out.println("Kilometros rodados: "+kilometros);
            System.out.println("Capacidade de carga: "+capacidadeCarga);
            System.out.println("Ano de fabricação: "+ano);

            if(idade < 5){
                System.out.println("O caminhão "+identificacao+" esta ativo e sem manutenção programada.\n");
            } else if ( idade <= 7){
                System.out.println("O caminhão "+identificacao+" esta ativo e com manutençao programada.\n");
            } else {
                System.out.println("O caminhão "+identificacao+" esta em manutenção.\n");
            }
        };
        
        double idadeMedia = (double) somaIdade / 15;
        System.out.printf("A idade média do parque de caminhões é: %.1f anos%n", idadeMedia);
        entrada.close();
    }
}

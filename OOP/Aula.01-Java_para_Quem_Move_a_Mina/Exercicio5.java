import java.util.Scanner;
public class Exercicio5 {
 public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        int carga1, carga2, carga3, totalCarga, media;
        System.out.println("Digite o valor da carga 1: ");
        carga1 = entrada.nextInt();
        System.out.println("Digite o valor da carga 2: ");
        carga2 = entrada.nextInt();
        System.out.println("Digite o valor da carga 3: ");
        carga3 = entrada.nextInt();

        totalCarga = carga1+carga2+carga3;
        media = totalCarga/3;
        System.out.println("Total da carga transportada: "+totalCarga);
        System.out.println("Media de carga por viagem: "+media);
        if(media > 60){
            System.out.println("Meta cumprida.");
        };

        entrada.close();
    };
}

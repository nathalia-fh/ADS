public class Exercicio2 {
    public static void main(String[] args){
        System.out.println("Exercicio 2: ");
        int viagem[] = {50,70,80}, soma=0, media;
        for (int i = 0;i < viagem.length; ++i){
            soma += viagem[i];
        }
        media = soma/viagem.length;
        System.out.println("Total de carga transportada: "+soma+"\n"+"Media de carga por viagem: "+media);
        if(media > 60){
            System.out.println("Meta cumprida.");
        }
    };
};
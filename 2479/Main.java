import java.io.IOException;
import java.util.*; 

public class Main {

    public static class Kids{
        boolean comportou;
        String nome;

        Kids(boolean comportou, String nome){
            this.comportou = comportou;
            this.nome = nome;
        }
    }

    public static int getComportaram(Kids arr[]){
        int x = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i].comportou) x++;
        }

        return x;
    }

    public static boolean troca(Kids k1, Kids k2){
        boolean ehtroca = false;
        boolean verifica = true;
        int i = 0;
        while(verifica){
            if(k1.nome.charAt(i) > k2.nome.charAt(i)){
                ehtroca = true;
                verifica = false;
            }
            else if(k1.nome.charAt(i) < k2.nome.charAt(i)){
                verifica = false;
            }
            else{
                i++;
            }
        }
        return ehtroca;
    }

    public static void sort(Kids kids[]){    
        for(int i = 0; i < kids.length ; i++){
            for(int j = 0; j < kids.length - 1 - i; j++){
                if(troca(kids[j], kids[j+1])){
                    Kids temp = kids[j];
                    kids[j] = kids[j+1];
                    kids[j+1] = temp;
                }
            }
        }
    }


 
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int max = sc.nextInt();
        Kids kids[] = new Kids[max];

        for(int i = 0; i < max; i++){
            String temp = sc.next();
            boolean comportou;
            if(temp.charAt(0) == '+') comportou = true;
            else comportou = false;

            String nome = sc.next().trim();
            kids[i] = new Kids(comportou, nome);
        }

        sort(kids);

        for(int i = 0; i < max; i++){
            System.out.println(kids[i].nome);
        }
        int comportaram = getComportaram(kids);
        System.out.println("Se comportaram: " + comportaram + " | Nao se comportaram: " + (max - comportaram));


        sc.close();
    }
}
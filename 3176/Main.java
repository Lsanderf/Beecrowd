import java.util.*;

public class Main{
    public static class Duendes{
        String nome;
        int idade;

        Duendes(String s, int x){
            nome = s;
            idade = x;
        }
    }

    public static boolean troca(Duendes d1, Duendes d2){
        boolean resp = false;
        if(d2.idade > d1.idade){
            resp = true;
        }
        else if(d2.idade == d1.idade){
            if(d1.nome.compareTo(d2.nome) > 0) resp = true;
        }
        return resp;
    }

    public static void sort(Duendes arr[]){
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr.length - i - 1; j++){
                if(troca(arr[j], arr[j+1])){
                    Duendes temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Duendes duendes[] = new Duendes[n];

        for(int i = 0; i < duendes.length; i++){
            String nome = sc.next();
            int idade = sc.nextInt();
            duendes[i] = new Duendes(nome, idade); 
        }

        sort(duendes);

        int times = n / 3;
        int time = 1;
        int index = 0;

        for(int t = 0; t < times; t++){
            System.out.println("Time " + time);
            index = time - 1;
            for(int i = 0; i < 3; i++){
                System.out.println(duendes[index].nome + " " + duendes[index].idade);
                index+=times;
            }
            time++;
            System.out.println();
            
        }
            
    sc.close();
    }
}
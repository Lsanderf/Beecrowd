import java.util.*;

public class Main{
    public static class Frase{
        String lingua;
        String saudacao;

        Frase(String s1, String s2){
            lingua = s1;
            saudacao = s2;
        }
    }

    public static class Kids{
        String nome;
        String lingua;

        Kids(String s1, String s2){
            nome = s1;
            lingua = s2;
        }
    }

    public static String getSaudacao(String lingua, Frase frase[]){
        int i = 0;
        while(!frase[i].lingua.equals(lingua)){
            i++;
        }
        return frase[i].saudacao;
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        Frase frase[] = new Frase[n];

        for(int i = 0; i < n; i++){
            String s1 = sc.nextLine();
            String s2 = sc.nextLine();
            frase[i] = new Frase(s1, s2);
        }

        int m = sc.nextInt();
        sc.nextLine();
        Kids kids[] = new Kids[m];

        for(int i = 0; i < m; i++){
            String s1 = sc.nextLine();
            String s2 = sc.nextLine();
            kids[i] = new Kids(s1, s2);
        }

        for(int i = 0; i < m; i++){
            System.out.println(kids[i].nome);
            System.out.println(getSaudacao(kids[i].lingua, frase));
            System.out.println();
        }
        sc.close();  
    }
   
}
import java.util.*;
public class Main{

    static void contavogais(String vogais, String palavra){
        int total = 0;
        for(int i = 0; i < palavra.length(); i++){
            for(int j = 0; j < vogais.length(); j++){
                if(palavra.charAt(i) == vogais.charAt(j)){
                    total++;
                }
            }
        }
        System.out.println(total);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String vogais = sc.nextLine();
        String palavra;
        while(sc.hasNext()){
            palavra = sc.nextLine();
            contavogais(vogais, palavra);
            if(sc.hasNext()) vogais = sc.nextLine();
        }
    sc.close();
    }
}

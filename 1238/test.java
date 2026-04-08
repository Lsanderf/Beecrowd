import java.util.*;

public class test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i = 0; i < n; i++){
            String str1 = sc.next();
            String str2 = sc.next();
            String resp = "";
            int menor = Math.min(str1.length(), str2.length());

            for(int j = 0; j < menor; j++){
                resp += str1.charAt(j);
                resp += str2.charAt(j);
            }

            if(str1.length() > str2.length()){
                resp += str1.substring(menor);
            }else{
                resp += str2.substring(menor);
            }
            System.out.println(resp);
        }
        sc.close();
    }
}
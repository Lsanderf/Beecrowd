import java.util.*;

public class Main{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for(int i = 0; i < n; i++){
            String str1 = sc.next();
            String str2 = sc.next();
            System.out.println(str1 + " " + str2);
            String resp = "";
            int menor = Math.min(str1.length(), str2.length());

            for(int l = 0; l < menor; l++){
                resp+= str1.charAt(l);
                resp+= str2.charAt(l);
            }

         
                if(str1.length() > str2.length()){
                    resp+= str1.substring(menor);    
                }else resp += str2.substring(menor);
                
            System.out.println(resp);
            }
        sc.close();
    }
}
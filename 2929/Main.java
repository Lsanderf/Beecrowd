import java.util.*;
public class Main {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int pilha[] = new int[n];
        int pilhaMin[] = new int[n];
        int tam = 0;
        String input;
        for(int i = 0; i < n; i++){
            input = sc.next();
            if(input.equals("PUSH")){
                int temp = sc.nextInt();
                pilha[tam] = temp;
                if (tam == 0) {
                    pilhaMin[tam] = temp;
                } else {
                    pilhaMin[tam] = Math.min(temp, pilhaMin[tam - 1]);
                }
                tam++;
            }
            else if(input.equals("POP")){
                if(tam == 0){
                    System.out.println("EMPTY");
                }else{
                    tam--;
                }
            }
            else{
                if(tam == 0){
                    System.out.println("EMPTY");
                }else{
                   System.out.println(pilhaMin[tam - 1]);                   
                }

            }
        }
        
        sc.close();
    }
}

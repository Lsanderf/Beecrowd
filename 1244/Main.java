import java.util.*;

public class Main{

    public static void sort(String[] partes){
        for(int i = 0; i < partes.length; i++){
            for(int j = 0; j < partes.length - i - 1; j++){
                if(partes[j].length() < partes[j+1].length()){
                    String temp = partes[j];
                    partes[j] = partes[j+1];
                    partes[j+1] = temp;
                }
            }
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        String str;
        for(int i = 0; i < n; i++){
            str = sc.nextLine();
            String[] partes = str.split(" ");
            sort(partes);

            for(int j = 0; j < partes.length; j++){
                
                if(j == partes.length - 1) {
                    System.out.print(partes[j]);
                    System.out.println();
                }
                else System.out.print(partes[j] + " ");
            }
                
        }

       sc.close(); 
    }
}
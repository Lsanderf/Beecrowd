import java.util.*;

public class Main{


    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[5];
        int n = sc.nextInt();
        int total = 0;
        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
            if(arr[i] == n) total++;
        }

        System.out.println(total);

        sc.close();
    }
}
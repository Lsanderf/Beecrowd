import java.util.*;

public class Main{

    public static void sort(int arr[]){
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr.length - i - 1; j++){
                if(arr[j] < arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int N, M;
        N = sc.nextInt();
        M = sc.nextInt();
        while(N != 0 && M != 0){
            int arr[] = new int[10000];
            int segundos[] = new int[10000];
            for(int i = 0; i < M; i++){
                for(int j = 0; j < N; j++){
                    int temp = sc.nextInt();
                    arr[temp]++;
                    segundos[temp]++;
                }
            }
            sort(segundos);
            int segMaior = segundos[1];
            for(int i = 0; i < arr.length; i++){
                if(arr[i] == segMaior){
                    System.out.print(i + " ");
                }
            }
            System.out.println();
            N = sc.nextInt();
            M = sc.nextInt();
        }
        sc.close();
    }
}
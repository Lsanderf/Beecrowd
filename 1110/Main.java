import java.util.*;
import java.io.*;

public class Main{
    public static void main(String args[]) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        while(n != 0){
            Deque<Integer> fila = new ArrayDeque<>();
            int arr[] = new int[Math.max(0, n-1)];
            int k = 0;

            for(int i = 1; i <= n; i++){
                fila.addLast(i);
            }

            while(fila.size() >= 2){
                arr[k++] = fila.pollFirst();
                fila.addLast(fila.pollFirst());
            }

            System.out.print("Discarded cards:");
            if (k > 0) {
                System.out.print(" ");
                for(int j = 0; j < k; j++){
                    System.out.print(arr[j]);
                    if(j < k-1) System.out.print(", ");
                }
            }
            System.out.println();

            System.out.println("Remaining card: " + fila.pollFirst());

            n = Integer.parseInt(br.readLine());
        }
    }
}
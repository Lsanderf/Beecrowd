import java.util.*;
public class Main {
   public static class Fila{
    Celula primeiro;
    Celula ultimo;
    int tam;

    void inserir(int x){
        ultimo.prox = new Celula(x);
        ultimo = ultimo.prox;
        tam++;
    }

    int remover(){
        int elemento = 0;
        Celula i = primeiro.prox;
        primeiro.prox = i.prox;
        elemento = i.elemento;
        i = null;
        tam--;
        return elemento;
    }

    void vaiProFinal(){
        Celula i = primeiro.prox;
        primeiro = i.prox;
        ultimo.prox = i;
        ultimo = i;
        i.prox = null;
    }
    Fila(){
        primeiro = ultimo = new Celula(-1);
        tam = 0;
    }

    public class Celula{
        int elemento;
        Celula prox;

        Celula(int x){
            elemento = x;
        }
    }
   }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while(n != 0){
            Fila fila = new Fila();
            for(int i = 0; i <= n; i++){
                fila.inserir(i);
            }
            int removidos[] = new int[n-1];
            int sobrou;
            int i = 0;
            while(fila.tam >= 2){
                removidos[i] = fila.remover();
                fila.vaiProFinal();
                i++;
            }
            sobrou = fila.remover();
            System.out.print("Discarded cards: ");
            int tam = removidos.length;
            for(int j = 0; i < tam; j++){
                System.out.print(removidos[j]);
                if(j < tam -1){
                    System.out.print(", ");
                }
            }
            System.out.println();
            System.out.println("Remaining card: " + sobrou);
            n = sc.nextInt();
        }
        sc.close();
    }
}

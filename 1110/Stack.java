import java.util.*;

public class Stack{

    public static class Pilha{
        Celula topo;
        Celula base;
        int tam;

        void add(int x){
            Celula i = new Celula(x);
            if(base == null){
                base = i;
            }
            i.prox = topo;
            topo = i;
            tam++;
        }

        int remover(){
            int elemento = topo.elemento;
            topo = topo.prox;
            tam--;
            return elemento;
        }
        
        void addBase(){
            Celula i = topo;
            base.prox = i;
            topo = i.prox;
            i.prox = null;
            base = i;
        }
        Pilha(){
            topo = base = null;
            tam = 0;
        }

    }

    public static class Celula{
        int elemento;
        Celula prox;

        Celula(int x){
            elemento = x;
            prox = null;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        n = sc.nextInt();
        while(n != 0){
            Pilha p = new Pilha();
            int descartadas[] = new int[n - 1];
            int sobrou;
            for(int i = n; i > 0; i--){
                p.add(i);
            }
            int i = 0;
            while(p.tam >= 2){
                descartadas[i] = p.remover();
                i++;
                p.addBase();
            }
            sobrou = p.remover();
            System.out.print("Discarded cards: ");
            for(int j = 0; j < descartadas.length; j++){
                System.out.print(descartadas[j]);
                if(j < descartadas.length - 1) System.out.print(", ");
            }
            System.out.println();
            System.out.println("Remaining card: " + sobrou);

            n = sc.nextInt();
        }
        sc.close();
    }
}

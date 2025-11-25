import java.util.*;

public class Main{

    public static class Lista{
        Celula primeiro, ultimo;

        Lista(){
            primeiro = ultimo = new Celula(" ");
        }

        void inserir(String x){
            ultimo.prox = new Celula(x);
            ultimo = ultimo.prox;
        }

        String remover(){
            primeiro = primeiro.prox;
            if (primeiro.prox == null) {
            ultimo = primeiro;
            }
            return primeiro.id;
        }

        boolean isEmpty(){
            return (primeiro == ultimo);
        }
    }


    public static class Celula{
        String id;
        Celula prox;

        Celula(String x){
            id = x;
            prox = null;
        }
    }
        //oeste -1
        //norte -3
        //sul - 2
        //leste -4
        
        
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String input;
        int cardeal;
        Lista oeste = new Lista();
        Lista norte = new Lista();
        Lista sul = new Lista();
        Lista leste = new Lista();
        input = sc.nextLine();

        while(!input.equals("0")){
            cardeal = Integer.parseInt(input);
            String temp = sc.nextLine();
            Lista atual;
            if(cardeal == -1) atual = oeste;
            else if(cardeal == -3) atual = norte;
            else if(cardeal == -2) atual = sul;
            else atual = leste;
            while(temp.charAt(0) == 'A'){
                atual.inserir(temp);
                temp = sc.nextLine();
            }
            input = temp;
        }

        boolean temAlgo = true;
        boolean first = true;

        while (temAlgo) {
            temAlgo = false;

            if (!oeste.isEmpty()) {
                if (!first) System.out.print(" ");
                System.out.print(oeste.remover());
                first = false;
                temAlgo = true;
            }

            if (!norte.isEmpty()) {
                if (!first) System.out.print(" ");
                System.out.print(norte.remover());
                first = false;
                temAlgo = true;
            }

            if (!sul.isEmpty()) {
                if (!first) System.out.print(" ");
                System.out.print(sul.remover());
                first = false;
                temAlgo = true;
            }

            if (!leste.isEmpty()) {
                if (!first) System.out.print(" ");
                System.out.print(leste.remover());
                first = false;
                temAlgo = true;
            }
        }
        System.out.println();


    sc.close();
    }
}
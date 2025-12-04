#include <stdio.h>
#include <stdbool.h>

int min_swaps(int arr[], int n){
    bool visitado[10010];
    int i = 0;
    int trocas = 0;

    while (i < n){
        visitado[i] = false;
        i++;
    }

    i = 0;
    while (i < n){
        if (!visitado[i]){
            int tamanho_ciclo = 0;
            int j = i;

            while (!visitado[j]){
                visitado[j] = true;
                j = arr[j] - 1;   // para onde esse número deveria ir
                tamanho_ciclo++;
            }

            if (tamanho_ciclo > 1){
                trocas = trocas + (tamanho_ciclo - 1);
            }
        }
        i++;
    }

    return trocas;
}

int main(){
    int t;
    scanf("%d", &t);

    int instancia = 0;
    while (instancia < t){
        int n;
        scanf("%d", &n);

        int arr[10010];

        int i = 0;
        while (i < n){
            scanf("%d", &arr[i]);
            i++;
        }

        int resposta = min_swaps(arr, n);
        printf("%d\n", resposta);

        instancia++;
    }

    return 0;
}
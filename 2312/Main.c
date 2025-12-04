#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdbool.h>

typedef struct Paises{
    char nome[20];
    int ouro, prata, bronze;
}Paises;

Paises* novopais(){
    Paises* i = (Paises*) malloc(sizeof(Paises));
    scanf("%s %d %d %d", i->nome, &i->ouro, &i->prata, &i->bronze);
    return i;
}

bool troca(Paises* p1, Paises* p2){
        bool troca = false;
        if(p2->ouro > p1->ouro) troca = true;
        else if(p2->ouro == p1->ouro){
            if(p2->prata > p1->prata)troca = true;
            else if(p2->prata == p1->prata){
                if(p2->bronze > p1->bronze) troca = true;
                else if(p2->bronze == p1->bronze){
                    if(strcmp(p2->nome, p1->nome) < 0) troca = true;
                }
            }
        }
        return troca;
}

void sort(Paises* paises[], int tam){
    for(int i = 0; i < tam; i++){
        for(int j = 0; j < tam - i - 1; j++){
            if(troca(paises[j], paises[j+1])){
                Paises* temp = paises[j];
                paises[j] = paises[j+1];
                paises[j+1] = temp;
            }
        }
    }
}
int main(){
    int n;
    scanf("%d", &n);
    Paises* paises[n];
    for(int i = 0; i < n; i++){
        paises[i] = novopais();
    }

    sort(paises, n);

    for(int i = 0; i < n; i++){
        printf("%s %d %d %d\n", paises[i]->nome, paises[i]-> ouro, paises[i]->prata, paises[i]->bronze);
    }

    return 0;
}
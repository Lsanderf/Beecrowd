#include <stdio.h>
#include <string.h>
#include <stdbool.h>

int main(){
    int h1, m1, h2, m2;
    scanf("%d %d %d %d", &h1, &m1, &h2, &m2);

    while(!(h1 == 0 && m1 == 0 && h2 == 0 && m2 == 0)){
        int atual = 60 * h1 + m1;
        int futuro = 60 * h2 + m2;
        int tempo;
        if(futuro < atual){
            tempo = 1440 - atual + futuro;
        }else{
            tempo = futuro - atual;
        }
        printf("%d\n", tempo);
        scanf("%d %d %d %d", &h1, &m1, &h2, &m2);
    }
return 0;
}
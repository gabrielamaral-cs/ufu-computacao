#include <stdio.h>
#include "FilaEstatica.h"

void criarFila(Fila *f){
    f->inicio = 0;
    f->fim = 0;
    f->tamanho = 0;
}

int enqueue(Fila *f, int elem){
    if(f->tamanho == MAX){
        return 0;
    }
    f->capacidade[f->fim] = elem;
    f->fim = (f->fim+1)% MAX;
    f->tamanho++;
    return 1;
}

int dequeue(Fila *f, int *elem){
    if(f->tamanho == 0){
        return 0;
    }
    *elem = f->capacidade[f->inicio];
    f->inicio = (f->inicio+1)%MAX;
    f->tamanho--;
    return 1;
}
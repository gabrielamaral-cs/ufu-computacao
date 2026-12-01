#include <stdio.h>
#include "Fila.h"

int criarFila(Fila *f){
    f->inicio = NULL;
    f->fim = NULL;
    return 1;
}

int enqueue(Fila *f, int elem){
    No *novo = malloc(sizeof(No));
    if(novo==NULL){
        return 0;
    }
    novo->valor = elem;
    if(f->inicio == NULL){
        f->inicio = novo;
        f->fim = novo;
        novo->prox = NULL;
        return 1;
    }
    if(novo->valor > f->inicio->valor){
        novo->prox = f->inicio;
        f->inicio = novo;
        return 1;
    }
    No *aux = f->inicio;
    while(aux->prox != NULL && aux->prox->valor >= novo->valor){
        aux = aux->prox;
    }
    if(aux->prox == NULL){
        novo->prox = NULL;
        aux->prox = novo;
        f->fim = novo;
        return 1;
    }
    novo->prox = aux->prox;
    aux->prox = novo;
    return 1;
}
int dequeue(Fila *f, int *elem){
    if(f->inicio == NULL){
        return 0;
    }
    No *aux = f->inicio;
    if(f->inicio->prox == NULL){
        *elem = f->inicio->valor;
        free(aux);
        f->inicio = NULL;
        f->fim = NULL;
        return 1;
    }
    *elem = f->inicio->valor;
    f->inicio = aux->prox;
    free(aux);
    return 1;
}
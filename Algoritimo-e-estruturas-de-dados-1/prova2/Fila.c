#include <stdio.h>
#include <stdlib.h>
#include "Fila.h"

void criarLista(Fila *f){
    f->inicio = NULL;
    f->fim = NULL;
}

int enqueue(Fila *f, int elem){
    No *novo = (No*)malloc(sizeof(No));
    if (novo == NULL){
        return 0;
    }
    novo->valor = elem;
    if(f->inicio == NULL){
        f->fim = novo;
        f->inicio = novo;
        novo->prox = NULL;
        return 1;
    }
    f->fim->prox = novo;
    novo->prox = NULL;
    f->fim = novo;
    return 1;
}

int dequeue(Fila *f, int *elem){
    if(f->inicio == NULL){
        return 0;
    }
    No *aux = f->inicio;
    if(f->inicio == f->fim){
        *elem = f->inicio->valor;
        free(aux);
        f->fim = NULL;
        f->inicio = NULL;
        return 1;
    }
    *elem = f->inicio->valor;
    f->inicio = f->inicio->prox;
    free(aux);
    return 1;
}

int peek(Fila *f, int *elem){
    if(f->inicio == NULL){
        return 0;
    }
    *elem = f->inicio->valor;
    return 1;
}

void destruir(Fila *f){
    if(f->inicio == NULL){
        return;
    }
    No *aux = f->inicio->prox;
    No *ant = f->inicio;
    while(aux != NULL){
        free(ant);
        ant = aux;
        aux = aux->prox;
    }
    free(ant);
    f->inicio = NULL;
    f->fim = NULL;
}
#include <stdio.h>
#include <stdlib.h>
#include "resumo.h"

Lista *criar(){
    Lista *l = (Lista*)malloc(sizeof(Lista));
    if(l == NULL){
        return NULL;
    }
    l->inicio = NULL;
    return l;
}

int inserirInicio(Lista *l, int valor){
    No *novo = (No*)malloc(sizeof(No));
    if (novo == NULL){
        return 0;
    }
    novo->valor = valor;
    if(l->inicio == NULL){
        l->inicio = novo;
        novo->prox = novo;
        return 1;
    }
    No *aux = l->inicio;
    while(aux->prox != l->inicio){
        aux = aux->prox;
    }
    aux->prox = novo;
    novo->prox = l->inicio;
    l->inicio = novo;
    return 1;
}

int inserirFim(Lista *l, int valor){
    No *novo = (No*)malloc(sizeof(No));
    if(novo == NULL){
        return 0;
    }
    novo->valor = valor;
    if(l->inicio == NULL){
        l->inicio = novo;
        novo->prox = novo;
        return 1;
    }
    No *aux = l->inicio;
    while(aux->prox != l->inicio){
        aux = aux->prox;
    }
    aux->prox = novo;
    novo->prox = l->inicio;
    return 1;
}
int removerInicio(Lista *l){
    if(l->inicio == NULL){
        return 0;
    }
    if(l->inicio->prox == l->inicio){
        free(l->inicio);
        l->inicio = NULL;
        return 1;
    }
    No *aux = l->inicio;
    while(aux->prox != l->inicio){
        aux = aux->prox;
    }
    aux->prox = l->inicio->prox;
    free(l->inicio);
    l->inicio = aux->prox;
    return 1;
}
int removerFim(Lista *l){
    if(l->inicio == NULL){
        return 0;
    }
    if(l->inicio->prox == l->inicio){
        free(l->inicio);
        l->inicio = NULL;
        return 1;
    }
    No *aux = l->inicio;
    No *auxAnt = l->inicio;
    while(aux->prox != l->inicio){
        auxAnt = aux;
        aux = aux->prox;
    }
    auxAnt->prox = l->inicio;
    free(aux);
    return 1;
}

Fila *criar(void) {
    Fila *f = (Fila*)malloc(sizeof(Fila));
    if(f == NULL){
        return NULL;
    }
    f->inicio = NULL;
    return f;

}

int enqueue(Fila *f, int valor) {
    No *novo = (No*)malloc(sizeof(No));
    if(novo == NULL){
        return 0;
    }
    novo->valor = valor;
    if(f->inicio == NULL){
        f->inicio = novo;
        f->fim = novo;
        novo->prox = NULL;
        return 1;
    }
    f->fim->prox = novo;
    novo->prox = NULL;
    f->fim = novo;
    return 1;
}

int dequeue(Fila *f, int *valor) {
    if(f->inicio == NULL){
        return 0;
    }
    *valor = f->inicio->valor;
    No *aux = f->inicio;
    f->inicio = f->inicio->prox;
    free(aux);
    if(f->inicio == NULL){
        f->fim = NULL;
        return 1;
    }
    return 1;

}

void destruir(Fila *f) {
    if(f->inicio == NULL){
        free(f);
        return;
    }
    No *aux = f->inicio->prox;
    No *auxAnt = f->inicio;
    while(aux != NULL){
        free(auxAnt);
        auxAnt = aux;
        aux = aux->prox;
    }
    free(auxAnt);
    free(f);

}
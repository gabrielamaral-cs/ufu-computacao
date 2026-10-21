#include <stdio.h>

typedef struct No{
    int dado;
    No *prox;
}No;

typedef struct Lista{
    No *inicio;
}Lista;

void criarListaVazia(Lista *l){
    l->inicio = NULL;
}

int inserirNoInicio(Lista *l, int dado){
    No *novo = (No*)malloc(sizeof(No));
    if(novo==NULL){
        return 1;
    }
    novo->dado = dado;
    if(l->inicio == NULL){
        l->inicio = novo;
        novo->prox = novo;
    }
    No *aux = novo;
    while(aux->prox != l->inicio){
        aux = aux->prox;
    }
    novo->prox = l->inicio;
    aux->prox = novo;
    novo = l->inicio;
}

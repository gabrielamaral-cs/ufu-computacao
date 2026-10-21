#include <stdio.h>
#include "ex20.h"

void iniciarLista(Lista *l){
    l->inicio = NULL;
}

int inserirInicio(Lista *l, int valor){
    No *novo = (No*)malloc(sizeof(No));
    if(novo==NULL){
        printf("Erro ao iniciar Nó");
        return 1;
    }
    novo->dado = valor;
    if(l->inicio == NULL){
        l->inicio = novo;
        novo->prox = l->inicio;
        return 0;
    }
    No *aux = l->inicio;
    while(aux->prox != l->inicio){
        aux = aux->prox;
    }
    novo->prox = l->inicio->prox;
    l->inicio = novo;
    aux->prox = novo;
    return 0;
}

int inserirFim(Lista *l, int valor){
    No *novo = (No*)malloc(sizeof(No));
    if(novo==NULL){
        printf("Erro ao iniciar o Nó");
        return 1;
    }
    novo->dado = valor;
    if(l->inicio == NULL){
        l->inicio = novo;
        novo->prox = novo;
        return 0;
    }
    No *aux = l->inicio;
    while (aux->prox != l->inicio){
        aux = aux->prox;
    }
    aux->prox = novo;
    novo->prox = l->inicio;
    return 0;
}

void imprimir(Lista *l){
    
}
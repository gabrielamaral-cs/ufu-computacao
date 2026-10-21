#include <stdio.h>
#include "ex13.h"

void criarLista(Lista *l){
    l->inicio = NULL;
}

int destruirLista(Lista *l){
    if(l->inicio == NULL){
        free(l);
        return 0;
    }
    No *ant = l->inicio;
    No *rec = l->inicio;
    while (rec != NULL){
        ant = rec;
        rec = rec->prox;
        free(ant);
    }


}

int inserirInicio(Lista *l, int valor){
    No *novo = (No*)malloc(sizeof(No));
    if(novo == NULL){
        printf("Erro ao iniciar o Nó");
        return 1;
    }
    novo->dado = valor;
    if(l->inicio == NULL){
        l->inicio = novo;
        novo->prox = NULL;
        return 0;
    }
    novo->prox = l->inicio->prox;
    l->inicio = novo;
    return 0;
}

int inserirFim(Lista *l, int valor){
    No *novo = (No*)malloc(sizeof(No));
    if(novo == NULL){
        printf("Erro ao inciar Nó");
        return 1;
    }
    novo->dado = valor;
    if(l->inicio == NULL){
        novo->prox = NULL;
        l->inicio = novo;
        return 0;
    }
    No *aux = l->inicio;
    while(aux->prox != NULL){
        aux = aux->prox;
    }
    aux->prox = novo;
    novo->prox = NULL;
    return 0;
}
int inserirPosicao(Lista *l, int valor, int pos){
    No *novo = (No*)malloc(sizeof(No));
    if(novo == NULL){
        printf("Erro ao iniciar No");
        return 1;
    }
    novo->dado = valor;
    if(l->inicio == NULL){
        printf("A lista está vazia, portanto o Nó foi adicionado no inicio");
        l->inicio = novo;
        novo->prox = NULL;
        return 0;
    }
    No *aux = l->inicio;
    for(int i = 0; i<pos - 1; i++){
        aux = aux->prox;
    }
    novo->prox = aux->prox;
    aux->prox = novo;
    return 0;
}


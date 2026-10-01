#include <stdio.h>

typedef struct No{
    int dado;
    No *prox;
    No *ant;
}No;

typedef struct Lista{
    No *inicio;
    No *fim;
}Lista;

void criarListaVazia(Lista *l){
    l->inicio = NULL;
    l->fim = NULL;
}

void destruirLista(Lista *l){
    if(l->inicio == NULL){
    free(l->inicio);
    free(l->fim);
    }

    No *aux = l->inicio;
    No *aux2 = l->inicio;
    while(aux != NULL){
        aux2 = aux;
        aux = aux->prox;
        free(aux);
    }
}

int inserirNoInicio(Lista *l, int valor){
    No *novo = (No *)malloc(sizeof(No));
    if(novo == NULL){
        return 1;
    }
    novo->dado = valor;
    novo->ant = NULL;
    novo->prox = l->inicio;
    l->inicio->ant = novo;
    l->inicio = novo;
}

int insirirNofim()

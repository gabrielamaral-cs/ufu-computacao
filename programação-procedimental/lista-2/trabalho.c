#include <stdio.h>
#include <stdlib.h>
#include "pilhaDinamica.h"

Pilha *criar(void){
    Pilha *p = (Pilha *)malloc(sizeof(Pilha));

    if(p == NULL){
        return NULL;
    }

    p->topo = NULL;
    p->tam = 0;
    return p;
}

void destruir(Pilha *p){
    No *atual = p->topo;
    No *prox;

    while(atual != NULL){
        prox = atual->next;
        free(atual);
        atual = prox;
    }

    free(p);
}

int push(Pilha *p, Dado d){
    No *novo = (No *)malloc(sizeof(No));

    if(novo == NULL){
        return 0;
    }

    novo->dado = d;
    novo->next = p->topo;
    p->topo = novo;
    p->tam++;
    return 1;
}

int pop(Pilha *p, Dado *d){
    if(vazia(p)){
        return 0;
    }

    No *alvo = p->topo;
    *d = alvo->dado;
    p->topo = alvo->next;
    free(alvo);
    p->tam--;
    return 1;
}

int consultarTopo(const Pilha *p, Dado *d){
    if(vazia(p)){
        return 0;
    }

    *d = p->topo->dado;
    return 1;
}

int vazia(const Pilha *p){
    return p->tam == 0;
}

int tamanho(const Pilha *p){
    return p->tam;
}

void depurar(const Pilha *p){
    printf("  topo -> ");

    for(No *n = p->topo; n != NULL; n = n->next){
        printf("[%d] -> ", n->dado);
    }

    printf("NULL   tam = %d\n", p->tam);
}

Pilha *copiar(const Pilha *orig){
    Pilha *c = criar();
    No *atual = orig->topo;
    No *ultimo = NULL;

    if(c == NULL){
        return NULL;
    }

    while(atual != NULL){
        No *novo = (No *)malloc(sizeof(No));

        if(novo == NULL){
            destruir(c);
            return NULL;
        }

        novo->dado = atual->dado;
        novo->next = NULL;

        if(c->topo == NULL){
            c->topo = novo;
        }else{
            ultimo->next = novo;
        }

        ultimo = novo;
        c->tam++;
        atual = atual->next;
    }

    return c;
}
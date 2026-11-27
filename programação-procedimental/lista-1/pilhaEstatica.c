#include <stdio.h>
#include "pilhaEstatica.h"

void criar(Pilha *p){
    p->topo = -1;
}

void destruir(Pilha *p){
    p->topo = -1;
}

int push(Pilha *p, Dado d){
    if(cheia(p)) return 0;

    p->topo++;
    p->dados[p->topo] = d;
    return 1;
}

int pop(Pilha *p, Dado *d){
    if(vazia(p)) return 0;

    *d = p->dados[p->topo];
    p->topo--;
    return 1;
}

int consultarTopo(const Pilha *p, Dado *d){
    if(vazia(p)) return 0;

    *d = p->dados[p->topo];
    return 1;
}

int vazia(const Pilha *p){
    return p->topo == -1;
}

int cheia(const Pilha *p){
    return p->topo == MAX - 1;
}

int tamanho(const Pilha *p){
    return p->topo + 1;
}

void depurar(const Pilha *p){
    printf("  base -> [");

    for(int i = 0; i <= p->topo; i++){
        printf(" %d", p->dados[i]);
    }

    printf(" ] <- topo   topo=%d tamanho=%d\n", p->topo, tamanho(p));
}
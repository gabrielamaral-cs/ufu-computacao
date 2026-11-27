#ifndef PILHA_ESTATICA_H
#define PILHA_ESTATICA_H

#ifndef MAX
#define MAX 5
#endif

typedef int Dado;

typedef struct {
    Dado dados[MAX];
    int topo;
} Pilha;

void criar(Pilha *p);
void destruir(Pilha *p);
int push(Pilha *p, Dado d);
int pop(Pilha *p, Dado *d);
int consultarTopo(const Pilha *p, Dado *d);
int vazia(const Pilha *p);
int cheia(const Pilha *p);
int tamanho(const Pilha *p);
void depurar(const Pilha *p);

#endif
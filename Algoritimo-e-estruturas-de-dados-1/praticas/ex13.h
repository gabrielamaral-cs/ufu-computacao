#ifndef EX13_H
#define EX13_H

typedef struct No {
    int dado;
    No *prox;
}No;

typedef struct Lista{
    No *inicio;
}Lista;

void criarLista(Lista *l);
int destruirLista(Lista *l);
int inserirInicio (Lista *l, int valor);
int inserirFim(Lista *l, int valor);
int inserirPosicao(Lista *l, int valor, int pos);

#endif
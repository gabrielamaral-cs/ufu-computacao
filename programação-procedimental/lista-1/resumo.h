#ifndef RESUMO_H
#define RESUMO_H

typedef struct No{
    int valor;
    No *prox;
}No;

typedef struct Lista{
    No *inicio;
}Lista;

typedef struct Fila {
    No *inicio;
    No *fim;
}Fila;

Lista *criar();
int inserirInicio(Lista *l, int valor);
int inserirFim(Lista *l, int valor);
int removerInicio(Lista *l);
int removerFim(Lista *l);
#endif
#ifndef FILA_H
#define FILA_H

typedef struct No{
    int valor;
    No *prox;
}No;
typedef struct Fila{
    No *inicio;
    No *fim;
}Fila;

void criarFila(Fila *f);
int enqueue(Fila *f, int elem);
int dequeue(Fila *f, int *elem);
int peek(Fila *f, int *elem);
void destruir(Fila *f);

#endif
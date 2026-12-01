#ifndef FILAESTATICA_
#define FILAESTATICA_

#define MAX 100

typedef struct Fila{
    int capacidade[MAX];
    int inicio;
    int fim;
    int tamanho;

}Fila;

void criarFila(Fila *f);
int enqueue(Fila *f, int elem);
int dequeue(Fila *f, int *elem);

#endif
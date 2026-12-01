#include <stdio.h>

#define MAX 100

typedef struct Grafo{
    int vertice;
    int mat[MAX][MAX];
}Grafo;

void inicializarGrafo(Grafo *g, int n){
    g->vertice = n;
    for(int i = 0; i<n; i++){
        for(int j = 0; j<n; j++){
            g->mat[i][j] = 0;
        }
    }

}

void addAresta(Grafo *g, int x, int y){
    g->mat[x][y] = 1;
    g->mat[y][x] = 1;
}


void BFS(Grafo *g, int v){
    int visitados[MAX] = {0};
    int fila[MAX];
    int inicio = 0;
    int fim = 0;

    visitados[v] = 1;
    fila[fim] = v;
    fim++;

    while(inicio<fim){
        int atual = fila[inicio];
        inicio++;
        printf("%d ", atual);

        for(int i = 0; i<g->vertice; i++){
            if(g->mat[atual][i] == 1 && visitados[i] == 0){
                visitados[i] = 1;
                fila[fim] = i;
                fim++;
            }
        }
    }
}

void DFS(Grafo *g, int v, int visitados[]){
    visitados[v] = 1;
    printf("%d ", v);

    for(int i = 0; i <g->vertice; i++){
        if(g->mat[v][i] == 1 && visitados[i] == 0){
            DFS(g, i, visitados);
        }
    }
}

int main(){
    Grafo g;

    inicializarGrafo(&g, 6);

    addAresta(&g, 0, 1);
    addAresta(&g, 0, 2);
    addAresta(&g, 1, 3);
    addAresta(&g, 1, 4);
    addAresta(&g, 2, 5);

    printf("BFS: ");
    BFS(&g, 0);

    int visitados[MAX] = {0};

    printf("\nDFS: ");
    DFS(&g, 0, visitados);

    printf("\n");

    return 0;
}
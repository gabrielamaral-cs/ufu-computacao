package POO.pratica10;
import java.util.ArrayList;

public class PilhaSemGenerics {

    private ArrayList<Object> elementos = new ArrayList<>();

    public void push(Object elemento) {
        elementos.add(elemento);
    }

    public Object pop() {
        if (isEmpty()) {
            return null;
        }

        return elementos.remove(elementos.size() - 1);
    }

    public boolean isEmpty() {
        return elementos.isEmpty();
    }
}
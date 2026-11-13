package POO.calculadoraImperial;

public class Comprimento {
    public static double paraMetros(double valor, String unidade) {
        switch (unidade) {
            case "Metro (m)":
                return valor;

            case "Centímetro (cm)":
                return valor / 100;

            case "Quilômetro (km)":
                return valor * 1000;

            case "Polegada (in)":
                return valor * 0.0254;

            case "Pé (ft)":
                return valor * 0.3048;

            case "Jarda (yd)":
                return valor * 0.9144;

            case "Milha (mi)":
                return valor * 1609.344;

            default:
                throw new IllegalArgumentException("Unidade inválida: " + unidade);
        }
    }
    public static double deMetros(double metros, String unidade) {
        switch (unidade) {
            case "Metro (m)":
                return metros;

            case "Centímetro (cm)":
                return metros * 100;

            case "Quilômetro (km)":
                return metros / 1000;

            case "Polegada (in)":
                return metros / 0.0254;

            case "Pé (ft)":
                return metros / 0.3048;

            case "Jarda (yd)":
                return metros / 0.9144;

            case "Milha (mi)":
                return metros / 1609.344;

            default:
                throw new IllegalArgumentException("Unidade inválida: " + unidade);
        }
    }
    public static double converter(double valor, String origem, String destino) {
        double metros = paraMetros(valor, origem);
        return deMetros(metros, destino);
    }
}


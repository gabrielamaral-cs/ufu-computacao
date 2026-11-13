package POO.calculadoraImperial;

public class Peso {

    public static double paraQuilogramas(double valor, String unidade) {
        switch (unidade) {
            case "Quilograma (kg)":
                return valor;

            case "Grama (g)":
                return valor / 1000;

            case "Libra (lb)":
                return valor * 0.45359237;

            case "Onça (oz)":
                return valor * 0.028349523125;

            default:
                throw new IllegalArgumentException("Unidade inválida: " + unidade);
        }
    }

    public static double deQuilogramas(double quilogramas, String unidade) {
        switch (unidade) {
            case "Quilograma (kg)":
                return quilogramas;

            case "Grama (g)":
                return quilogramas * 1000;

            case "Libra (lb)":
                return quilogramas / 0.45359237;

            case "Onça (oz)":
                return quilogramas / 0.028349523125;

            default:
                throw new IllegalArgumentException("Unidade inválida: " + unidade);
        }
    }

    public static double converter(double valor, String origem, String destino) {
        double quilogramas = paraQuilogramas(valor, origem);
        return deQuilogramas(quilogramas, destino);
    }
}

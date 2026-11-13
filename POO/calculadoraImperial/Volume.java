package POO.calculadoraImperial;

public class Volume {

    public static double paraLitros(double valor, String unidade) {
        switch (unidade) {
            case "Litro (L)":
                return valor;

            case "Mililitro (mL)":
                return valor / 1000;

            case "Galão americano (gal)":
                return valor * 3.785411784;

            case "Onça fluida americana (fl oz)":
                return valor * 0.0295735295625;

            default:
                throw new IllegalArgumentException("Unidade inválida: " + unidade);
        }
    }

    public static double deLitros(double litros, String unidade) {
        switch (unidade) {
            case "Litro (L)":
                return litros;

            case "Mililitro (mL)":
                return litros * 1000;

            case "Galão americano (gal)":
                return litros / 3.785411784;

            case "Onça fluida americana (fl oz)":
                return litros / 0.0295735295625;

            default:
                throw new IllegalArgumentException("Unidade inválida: " + unidade);
        }
    }

    public static double converter(double valor, String origem, String destino) {
        double litros = paraLitros(valor, origem);
        return deLitros(litros, destino);
    }
}

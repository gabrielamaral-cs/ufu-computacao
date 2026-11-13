package POO.calculadoraImperial;

public class Temperatura {

    public static double paraCelsius(double valor, String unidade) {
        switch (unidade) {
            case "Celsius (°C)":
                return valor;

            case "Fahrenheit (°F)":
                return (valor - 32) * 5.0 / 9.0;

            case "Kelvin (K)":
                return valor - 273.15;

            default:
                throw new IllegalArgumentException("Unidade inválida: " + unidade);
        }
    }

    public static double deCelsius(double celsius, String unidade) {
        switch (unidade) {
            case "Celsius (°C)":
                return celsius;

            case "Fahrenheit (°F)":
                return (celsius * 9.0 / 5.0) + 32;

            case "Kelvin (K)":
                return celsius + 273.15;

            default:
                throw new IllegalArgumentException("Unidade inválida: " + unidade);
        }
    }

    public static double converter(double valor, String origem, String destino) {
        double celsius = paraCelsius(valor, origem);
        return deCelsius(celsius, destino);
    }
}

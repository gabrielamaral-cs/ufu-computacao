package POO.calculadoraImperial;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Calculadora {
    JFrame janela = new JFrame("Calculadora");
    JButton calcular = new JButton("Calcular");
    JTextField entrada = new JTextField(20);
    JTextField saida = new JTextField(20);
    JPanel painelEsquerdo = new JPanel();
    JPanel painelDireito = new JPanel();
    JPanel painel = new JPanel();
    JLabel textoEntrada = new JLabel("Entrada :");
    JLabel textoSaida = new JLabel("Saída :");
    String[] categorias = {
    "Comprimento", "Temperatura", "Volume", "Peso"
    };
    JComboBox<String> tipoConversao = new JComboBox<>(categorias);
    JPanel painelSuperior = new JPanel();
    String[] medidasComprimento = {
    "Metro (m)",
    "Centímetro (cm)",
    "Quilômetro (km)",
    "Polegada (in)",
    "Pé (ft)",
    "Jarda (yd)",
    "Milha (mi)"
    };
    String[] medidasTemperatura = {
    "Celsius (°C)",
    "Fahrenheit (°F)",
    "Kelvin (K)"
    };
    String[] medidasVolume = {
    "Litro (L)",
    "Mililitro (mL)",
    "Galão americano (gal)",
    "Onça fluida americana (fl oz)"
    };
    String[] medidasPeso = {
    "Quilograma (kg)",
    "Grama (g)",
    "Libra (lb)",
    "Onça (oz)"
    };
    JComboBox<String> unidadeEntrada = new JComboBox<>(medidasComprimento);
    JComboBox<String> unidadeSaida = new JComboBox<>(medidasComprimento);

    public Calculadora() {
        janela.setSize(600,300);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        painel.setLayout(new BorderLayout());

        JPanel painelTopo = new JPanel(new BorderLayout());
        painelSuperior.add(tipoConversao);
        painelTopo.add(painelSuperior, BorderLayout.NORTH);
        painelTopo.add(painelEsquerdo, BorderLayout.SOUTH);
        painel.add(painelTopo, BorderLayout.NORTH);
        painel.add(painelDireito, BorderLayout.CENTER);
        painel.add(calcular, BorderLayout.SOUTH);
        painelEsquerdo.add (textoEntrada);
        painelEsquerdo.add(unidadeEntrada);
        painelEsquerdo.add(entrada);
        painelDireito.add (textoSaida);
        painelDireito.add(unidadeSaida);
        painelDireito.add(saida);
        janela.add(painel);
        saida.setEditable(false);
        calcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            try {
                double valor = Double.parseDouble(entrada.getText());

                String categoria = (String) tipoConversao.getSelectedItem();
                String origem = (String) unidadeEntrada.getSelectedItem();
                String destino = (String) unidadeSaida.getSelectedItem();

                double resultado = 0;

                switch (categoria) {
                    case "Comprimento":
                        resultado = Comprimento.converter(valor, origem, destino);
                        break;

                    case "Temperatura":
                        resultado = Temperatura.converter(valor, origem, destino);
                        break;

                    case "Volume":
                        resultado = Volume.converter(valor, origem, destino);
                        break;

                    case "Peso":
                        resultado = Peso.converter(valor, origem, destino);
                        break;
                }

                saida.setText(String.valueOf(resultado));

            } 
            catch (NumberFormatException erro) {
                saida.setText("Valor inválido!");
            }
            }
        });
        tipoConversao.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String categoria = (String) tipoConversao.getSelectedItem();
                String[] unidades;

                switch (categoria) {
                    case "Comprimento":
                        unidades = medidasComprimento;
                        break;

                    case "Temperatura":
                        unidades = medidasTemperatura;
                        break;

                    case "Volume":
                        unidades = medidasVolume;
                        break;

                    case "Peso":
                        unidades = medidasPeso;
                        break;

                    default:
                        unidades = medidasComprimento;
                        break;
                }

                unidadeEntrada.removeAllItems();
                unidadeSaida.removeAllItems();

                for (String unidade : unidades) {
                    unidadeEntrada.addItem(unidade);
                    unidadeSaida.addItem(unidade);
                }
            }
        });
        janela.setVisible(true);
    }

    public static void main(String[] args) {
        new Calculadora();
    }
}

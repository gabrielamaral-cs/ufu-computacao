package POO.prova2.swing;
import javax.swing.*;
import java.awt.event.*;

public class Janela {
    public static void main(String[] args) {
        
        JFrame janela = new JFrame("Janela");
        JPanel painel = new JPanel();
        JButton botao = new JButton("Confirmar");
        JTextField campo1 = new JTextField( 10);
        JTextField campo2 = new JTextField(10);

        painel.add(botao);
        painel.add(campo1);
        painel.add(campo2);
        janela.add(painel);

        janela.setSize(600, 400);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setVisible(true);

        botao.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                String aux;
                aux = campo1.getText();
                campo1.setText(campo2.getText());
                campo2.setText(aux);
            }
        });

    }

    
}

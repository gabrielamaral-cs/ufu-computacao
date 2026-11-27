package POO.pratica8;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Agenda {
    JFrame janela = new JFrame("Agenda");
    JButton cadastrar = new JButton("Cadastrar");
    JButton listar = new JButton("Listar");
    JTextField nome = new JTextField(18);
    JTextField telefone = new JTextField(20);
    JTextField endereco = new JTextField(20);
    JLabel textoNome = new JLabel("Nome: ");
    JLabel textoTelefone = new JLabel("Telefone: ");
    JLabel textoEndereco = new JLabel("Endereço: ");
    JPanel painel = new JPanel();
    Pessoa [] pessoas = new Pessoa[100];
    int quantidade = 0;

    public Agenda(){
        janela.setSize(300,400);
        nome.setText(null);
        painel.add (textoNome);
        painel.add (nome);
        painel.add (textoTelefone);
        painel.add (telefone);
        painel.add (textoEndereco);
        painel.add (endereco);
        painel.add (cadastrar);
        painel.add (listar);
        janela.getContentPane().add(painel);

        
        cadastrar.addActionListener (new ActionListener(){
        public void actionPerformed(ActionEvent e){
            if(quantidade< pessoas.length) {
                pessoas[quantidade] = new Pessoa(nome.getText(), telefone.getText(), endereco.getText());
                quantidade++;
                nome.setText("");
                telefone.setText("");
                endereco.setText("");
            }
           }
        });

        listar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                for(int i = 0; i<quantidade; i++){
                    System.out.println(pessoas[i].nome);
                }
            }
        });

        janela.setVisible(true);

    }
    public static void main(String[] args) {
        new Agenda();
    }
}

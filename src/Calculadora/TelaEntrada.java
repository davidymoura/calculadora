package Calculadora;

import javax.swing.*;

import java.awt.*;

import java.awt.event.ActionEvent;

public class TelaEntrada extends JFrame {

    private final JTextField campoNumero1 = novoCampoNumero();

    private final JTextField campoNumero2 = novoCampoNumero();

    private final JComboBox<String> listaOp = new JComboBox<>(new String[]{
            "+  (soma)",             
            "-  (subtração)",        
            "×  (multiplicação)",    
            "÷  (divisão)"           
    });

    private final JButton botaoCalcular = new JButton("Calcular");

    public TelaEntrada() {

        super("Calculadora — entrada de dados");

        configurarJanela();

        montarLayout();

        registrarEventos();
        
    }

    private void configurarJanela() {

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setSize(600, 380);

        setResizable(false);

        setLocationRelativeTo(null);
        
    }

    private void montarLayout() {

        JPanel painel = new JPanel(new GridBagLayout());

        painel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(12, 12, 12, 12);

        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;

        painel.add(rotulo("Digite o primeiro número:"), gbc);

        gbc.gridx = 1;

        painel.add(campoNumero1, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;

        painel.add(rotulo("Digite o segundo número:"), gbc);

        gbc.gridx = 1;

        painel.add(campoNumero2, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;

        painel.add(rotulo("Escolha a operação:"), gbc);

        gbc.gridx = 1;

        listaOp.setFont(fontePadrao());

        painel.add(listaOp, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;

        gbc.gridwidth = 2;

        botaoCalcular.setFont(fonteNegrito());

        painel.add(botaoCalcular, gbc);

        add(painel);

    }

    private void registrarEventos() {

        botaoCalcular.addActionListener(this::calcular);
        
    }

    private void calcular(ActionEvent e) {
    	
        try {

            double n1 = Double.parseDouble(campoNumero1.getText().trim());

            double n2 = Double.parseDouble(campoNumero2.getText().trim());

            String op = (String) listaOp.getSelectedItem();

            double resultado = switch (op.charAt(0)) {

                case '+' -> n1 + n2;

                case '-' -> n1 - n2;

                case '×' -> n1 * n2;

                case '÷' -> {
                	
                    if (n2 == 0)
                        throw new ArithmeticException("Divisão por zero");

                    
                    yield n1 / n2;
                    
                }

                default -> 0;
                
            };

            new TelaResultado(this, resultado).setVisible(true);

            setVisible(false);

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Por favor, digite números válidos.", 
                    "Entrada inválida",                  
                    JOptionPane.ERROR_MESSAGE);           

        } catch (ArithmeticException ex) {

            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),                      
                    "Erro de cálculo",                    
                    JOptionPane.ERROR_MESSAGE);          
            
        }

    }

    private static JTextField novoCampoNumero() {

        JTextField campo = new JTextField(10);

        campo.setFont(fontePadrao());

        return campo;
        
    }

    private static JLabel rotulo(String texto) {

        JLabel lbl = new JLabel(texto);

        lbl.setFont(fonteNegrito());

        return lbl;
        
    }

    private static Font fontePadrao() {
        return new Font("Arial", Font.PLAIN, 22);
    }

    private static Font fonteNegrito() {
        return new Font("Arial", Font.BOLD, 22);
    }

}
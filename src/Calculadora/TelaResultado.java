package Calculadora;

import javax.swing.*;
import java.awt.*;

public class TelaResultado extends JFrame {
	
	private final JLabel lblNumero = new JLabel ("",SwingConstants.CENTER);
	
	private final JLabel lblExtenso = new JLabel ("",SwingConstants.CENTER);
	
	private final JButton btnNovo = new JButton ("Novo cálculo");
	
	public TelaResultado(JFrame telaAnterior, double resultado) {
		
		super ("Resultado do cálculo");
		
		configurarTela();
		
		montarlayout();
		
		preencherCampos(resultado);
		
		btnNovo.addActionListener(e ->{
			
			dispose();
			
			telaAnterior.setVisible(true);
			
		});
		
	}
	
	private void configurarTela() {
		
		setSize(500, 300);
		
		setResizable(false);
		
		setLocationRelativeTo(null);
		
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		
		
	}
	
	private void montarlayout() { 
		
		JPanel painel = new JPanel();
		
		painel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
		
		painel.setLayout(new BoxLayout(painel,BoxLayout.Y_AXIS));
		
		lblNumero.setFont(new  Font ("Arial" , Font.BOLD, 26));
		
		lblExtenso.setFont(new Font ("Arial" , Font.PLAIN, 24));
		
		lblExtenso.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		lblNumero.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		btnNovo.setFont(new Font("Arial", Font.BOLD, 22));
		
		btnNovo.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		painel.add(lblNumero);
		
		painel.add(Box.createVerticalStrut(15));
		
		painel.add(lblExtenso);
		
		painel.add(Box.createVerticalStrut(25));
		
		painel.add(btnNovo);
		
		add(painel);
		
		
		
	}
	
	private void preencherCampos(double resultado) {
		
		lblNumero.setText("Resultado: " + resultado);
		
		String extenso = ConversorExtenso.numeroPorExtenso(resultado);
		
		lblExtenso.setText("(" + extenso + ")");
		
	}
	
}

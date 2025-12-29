package Calculadora;

public class CalculadoraPrincipal {

	public static void main(String[] args) {
		
		javax.swing.SwingUtilities.invokeLater(() -> {
			
			new TelaEntrada().setVisible(true);
			
		});
		
	}

}

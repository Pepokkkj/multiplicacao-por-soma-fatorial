import javax.swing.JOptionPane;
public class ex1reclist2 {
	
	public static int multiplicar(int A, int B) {
		if (B == 0) {
			return 0;
		}

	if (B < 0) {
		return -multiplicar(A, -B);
	}
	return A+ multiplicar(A, B -1);
	}
	public static void main(String[] args) {
		int A = Integer.parseInt(JOptionPane.showInputDialog("me fale o valor"));
		int B = Integer.parseInt(JOptionPane.showInputDialog("me fale o valor"));
		
		int resultado = multiplicar(A, B);
		System.out.println("resultado: " + resultado);
	}

}

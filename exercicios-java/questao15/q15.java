import javax.swing.JOptionPane;

public class q15 {
    public static void main(String[] args) {
        double n1 = Double.parseDouble(JOptionPane.showInputDialog("Digite o primeiro número:"));
        double n2 = Double.parseDouble(JOptionPane.showInputDialog("Digite o segundo número:"));

        if (n1 > n2) {
            JOptionPane.showMessageDialog(null, "Ordem decrescente: " + n1 + " , " + n2);
        } else {
            JOptionPane.showMessageDialog(null, "Ordem decrescente: " + n2 + " , " + n1);
        }
    }
}
import javax.swing.JOptionPane;

public class q1 {
    public static void main(String[] args) {
        double n1 = Double.parseDouble(JOptionPane.showInputDialog("Digite o primeiro numero:"));
        double n2 = Double.parseDouble(JOptionPane.showInputDialog("Digite o segundo numero:"));
        JOptionPane.showMessageDialog(null, "Resultado da soma: " + (n1 + n2));
    }
}
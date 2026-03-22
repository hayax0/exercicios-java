import javax.swing.JOptionPane;

public class q13 {
    public static void main(String[] args) {
        double num = Double.parseDouble(JOptionPane.showInputDialog("Digite um número:"));
        if (num > 20) {
            JOptionPane.showMessageDialog(null, "O número " + num + " é maior que 20.");
        }
    }
}